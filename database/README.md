# Database - Smart Parking Lot Management System

MySQL database setup and schema for parking lot management.

## 📊 Database Details

### Database Name
```
parking_lot_db
```

### Tables

#### 1. `floors`
Represents parking lot floors.
```
floor_id (PK) | floor_number | created_at
```

#### 2. `vehicles`
Stores vehicle information.
```
vehicle_id (PK) | vehicle_number (UNIQUE) | vehicle_type | created_at
```

**Vehicle Types**: CAR, BIKE, TRUCK

#### 3. `parking_spots`
Individual parking spaces with availability tracking.
```
spot_id (PK) | floor_id (FK) | spot_number | spot_type | is_available | created_at
```

**Spot Types**: CAR, BIKE, TRUCK

#### 4. `parking_tickets`
Parking transaction records.
```
ticket_id (PK) | vehicle_id (FK) | spot_id (FK) | entry_time | exit_time | fee | is_active | created_at | updated_at
```

## 📈 Current Data

### Floor Distribution
- **Floor 1**: 40 total spots (20 Car, 15 Bike, 5 Truck)
- **Floor 2**: 45 total spots (25 Car, 15 Bike, 5 Truck)
- **Floor 3**: 30 total spots (15 Car, 10 Bike, 5 Truck)

**Total**: 130 parking spots

## 🚀 Setup Instructions

### Step 1: Create Database
```sql
CREATE DATABASE IF NOT EXISTS parking_lot_db;
USE parking_lot_db;
```

### Step 2: Import Schema
```bash
# Using command line
mysql -u root -p parking_lot_db < schema.sql

# OR using MySQL client
mysql> source schema.sql;
```

### Step 3: Verify Installation
```sql
-- Check tables
SHOW TABLES;

-- Check floors
SELECT * FROM floors;

-- Check parking spot count
SELECT spot_type, COUNT(*) as count FROM parking_spots GROUP BY spot_type;

-- Check available spots
SELECT 'Car' as type, COUNT(*) FROM parking_spots 
WHERE is_available = true AND spot_type = 'CAR'
UNION ALL
SELECT 'Bike', COUNT(*) FROM parking_spots 
WHERE is_available = true AND spot_type = 'BIKE'
UNION ALL
SELECT 'Truck', COUNT(*) FROM parking_spots 
WHERE is_available = true AND spot_type = 'TRUCK';
```

## 🔑 Key Queries

### Find Available Parking Spot
```sql
SELECT ps.* FROM parking_spots ps
WHERE ps.is_available = true AND ps.spot_type = 'CAR'
ORDER BY ps.floor_id ASC
LIMIT 1;
```

### Get Floor Availability
```sql
SELECT f.floor_number, COUNT(ps.spot_id) as available_spots
FROM floors f
LEFT JOIN parking_spots ps ON f.floor_id = ps.floor_id 
AND ps.is_available = true
GROUP BY f.floor_id, f.floor_number;
```

### Get Parking History
```sql
SELECT v.vehicle_number, v.vehicle_type, pt.entry_time, 
       pt.exit_time, pt.fee, f.floor_number
FROM parking_tickets pt
JOIN vehicles v ON pt.vehicle_id = v.vehicle_id
JOIN parking_spots ps ON pt.spot_id = ps.spot_id
JOIN floors f ON ps.floor_id = f.floor_id
WHERE pt.is_active = false
ORDER BY pt.exit_time DESC;
```

### Calculate Daily Revenue
```sql
SELECT DATE(pt.exit_time) as date, SUM(pt.fee) as revenue
FROM parking_tickets pt
WHERE pt.exit_time IS NOT NULL
GROUP BY DATE(pt.exit_time)
ORDER BY date DESC;
```

### Get Active Parked Vehicles
```sql
SELECT v.vehicle_number, v.vehicle_type, pt.entry_time, 
       f.floor_number, ps.spot_number
FROM parking_tickets pt
JOIN vehicles v ON pt.vehicle_id = v.vehicle_id
JOIN parking_spots ps ON pt.spot_id = ps.spot_id
JOIN floors f ON ps.floor_id = f.floor_id
WHERE pt.is_active = true;
```

## 🔐 Indexes

The schema includes indexes for optimal query performance:
- `idx_vehicle_number` - Fast vehicle lookup
- `idx_ticket_active` - Active ticket queries
- `idx_ticket_exit_time` - History queries
- `idx_spot_available` - Available spot search
- `idx_floor_id` - Floor-related queries

## 📊 Sample Data

### Initial Setup
The schema.sql file includes sample data:
- 3 Floors pre-configured
- 130 parking spots across all floors
- All spots set to available initially
- Proper vehicle type categorization

### Adding Test Data
```sql
-- Insert test vehicle
INSERT INTO vehicles (vehicle_number, vehicle_type) 
VALUES ('HR-26-AB-1234', 'CAR');

-- Create parking entry (done by application)
INSERT INTO parking_tickets (vehicle_id, spot_id, entry_time, is_active)
VALUES (1, 1, NOW(), true);
```

## 🔄 Common Operations

### Reserve a Parking Spot
```sql
UPDATE parking_spots 
SET is_available = false 
WHERE spot_id = ? AND is_available = true;
```

### Release a Parking Spot
```sql
UPDATE parking_spots 
SET is_available = true 
WHERE spot_id = ?;
```

### Complete a Parking Transaction
```sql
UPDATE parking_tickets 
SET exit_time = NOW(), is_active = false, fee = ?
WHERE ticket_id = ?;
```

## 📈 Database Growth

### Expected Data Growth
- **Daily**: ~50-100 new tickets
- **Monthly**: ~1,500-3,000 transactions
- **Yearly**: ~18,000-36,000 records

### Maintenance
```sql
-- Archive old records (yearly)
INSERT INTO parking_tickets_archive 
SELECT * FROM parking_tickets 
WHERE exit_time < DATE_SUB(NOW(), INTERVAL 1 YEAR);

DELETE FROM parking_tickets 
WHERE exit_time < DATE_SUB(NOW(), INTERVAL 1 YEAR);

-- Optimize table
OPTIMIZE TABLE parking_tickets;
```

## 🚨 Backup & Recovery

### Create Backup
```bash
# Full database backup
mysqldump -u root -p parking_lot_db > backup_$(date +%Y%m%d).sql

# Compressed backup
mysqldump -u root -p parking_lot_db | gzip > backup_$(date +%Y%m%d).sql.gz
```

### Restore Backup
```bash
# From SQL file
mysql -u root -p parking_lot_db < backup_20240613.sql

# From compressed file
gunzip < backup_20240613.sql.gz | mysql -u root -p parking_lot_db
```

## 📋 Database Connection Details

### Development
```
Host: localhost
Port: 3306
Database: parking_lot_db
Username: root
Password: root
```

### Configure in Application
Edit `backend/src/main/resources/application.properties`:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/parking_lot_db
spring.datasource.username=root
spring.datasource.password=root
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver
```

## ✅ Verification Checklist

- [ ] MySQL server is running
- [ ] Database `parking_lot_db` created
- [ ] All 4 tables exist
- [ ] Indexes are created
- [ ] Sample data loaded
- [ ] Foreign keys are working
- [ ] Application can connect to database

---

For full project documentation, see main README.md
