-- Database Creation
CREATE DATABASE IF NOT EXISTS parking_lot_db;
USE parking_lot_db;

-- Floors Table
CREATE TABLE IF NOT EXISTS floors (
    floor_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    floor_number INT NOT NULL UNIQUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Vehicles Table
CREATE TABLE IF NOT EXISTS vehicles (
    vehicle_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    vehicle_number VARCHAR(50) NOT NULL UNIQUE,
    vehicle_type ENUM('CAR', 'BIKE', 'TRUCK') NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Parking Spots Table
CREATE TABLE IF NOT EXISTS parking_spots (
    spot_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    floor_id BIGINT NOT NULL,
    spot_number INT NOT NULL,
    spot_type ENUM('CAR', 'BIKE', 'TRUCK') NOT NULL,
    is_available BOOLEAN NOT NULL DEFAULT TRUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (floor_id) REFERENCES floors(floor_id),
    UNIQUE KEY unique_floor_spot (floor_id, spot_number)
);

-- Parking Tickets Table
CREATE TABLE IF NOT EXISTS parking_tickets (
    ticket_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    vehicle_id BIGINT NOT NULL,
    spot_id BIGINT NOT NULL,
    entry_time DATETIME NOT NULL,
    exit_time DATETIME,
    fee DECIMAL(10, 2),
    is_active BOOLEAN NOT NULL DEFAULT TRUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (vehicle_id) REFERENCES vehicles(vehicle_id),
    FOREIGN KEY (spot_id) REFERENCES parking_spots(spot_id)
);

-- Create Indexes for better query performance
CREATE INDEX idx_vehicle_number ON vehicles(vehicle_number);
CREATE INDEX idx_ticket_active ON parking_tickets(is_active);
CREATE INDEX idx_ticket_exit_time ON parking_tickets(exit_time);
CREATE INDEX idx_spot_available ON parking_spots(is_available, spot_type);
CREATE INDEX idx_floor_id ON parking_spots(floor_id);

-- Insert sample data
-- Insert Floors
INSERT INTO floors (floor_number) VALUES (1), (2), (3);

-- Insert Parking Spots
-- Floor 1: 20 Car spots, 15 Bike spots, 5 Truck spots
INSERT INTO parking_spots (floor_id, spot_number, spot_type, is_available) 
VALUES 
(1, 1, 'CAR', TRUE), (1, 2, 'CAR', TRUE), (1, 3, 'CAR', TRUE), (1, 4, 'CAR', TRUE), (1, 5, 'CAR', TRUE),
(1, 6, 'CAR', TRUE), (1, 7, 'CAR', TRUE), (1, 8, 'CAR', TRUE), (1, 9, 'CAR', TRUE), (1, 10, 'CAR', TRUE),
(1, 11, 'CAR', TRUE), (1, 12, 'CAR', TRUE), (1, 13, 'CAR', TRUE), (1, 14, 'CAR', TRUE), (1, 15, 'CAR', TRUE),
(1, 16, 'CAR', TRUE), (1, 17, 'CAR', TRUE), (1, 18, 'CAR', TRUE), (1, 19, 'CAR', TRUE), (1, 20, 'CAR', TRUE),
(1, 21, 'BIKE', TRUE), (1, 22, 'BIKE', TRUE), (1, 23, 'BIKE', TRUE), (1, 24, 'BIKE', TRUE), (1, 25, 'BIKE', TRUE),
(1, 26, 'BIKE', TRUE), (1, 27, 'BIKE', TRUE), (1, 28, 'BIKE', TRUE), (1, 29, 'BIKE', TRUE), (1, 30, 'BIKE', TRUE),
(1, 31, 'BIKE', TRUE), (1, 32, 'BIKE', TRUE), (1, 33, 'BIKE', TRUE), (1, 34, 'BIKE', TRUE), (1, 35, 'BIKE', TRUE),
(1, 36, 'TRUCK', TRUE), (1, 37, 'TRUCK', TRUE), (1, 38, 'TRUCK', TRUE), (1, 39, 'TRUCK', TRUE), (1, 40, 'TRUCK', TRUE);

-- Floor 2: 25 Car spots, 15 Bike spots, 5 Truck spots
INSERT INTO parking_spots (floor_id, spot_number, spot_type, is_available) 
VALUES 
(2, 1, 'CAR', TRUE), (2, 2, 'CAR', TRUE), (2, 3, 'CAR', TRUE), (2, 4, 'CAR', TRUE), (2, 5, 'CAR', TRUE),
(2, 6, 'CAR', TRUE), (2, 7, 'CAR', TRUE), (2, 8, 'CAR', TRUE), (2, 9, 'CAR', TRUE), (2, 10, 'CAR', TRUE),
(2, 11, 'CAR', TRUE), (2, 12, 'CAR', TRUE), (2, 13, 'CAR', TRUE), (2, 14, 'CAR', TRUE), (2, 15, 'CAR', TRUE),
(2, 16, 'CAR', TRUE), (2, 17, 'CAR', TRUE), (2, 18, 'CAR', TRUE), (2, 19, 'CAR', TRUE), (2, 20, 'CAR', TRUE),
(2, 21, 'CAR', TRUE), (2, 22, 'CAR', TRUE), (2, 23, 'CAR', TRUE), (2, 24, 'CAR', TRUE), (2, 25, 'CAR', TRUE),
(2, 26, 'BIKE', TRUE), (2, 27, 'BIKE', TRUE), (2, 28, 'BIKE', TRUE), (2, 29, 'BIKE', TRUE), (2, 30, 'BIKE', TRUE),
(2, 31, 'BIKE', TRUE), (2, 32, 'BIKE', TRUE), (2, 33, 'BIKE', TRUE), (2, 34, 'BIKE', TRUE), (2, 35, 'BIKE', TRUE),
(2, 36, 'BIKE', TRUE), (2, 37, 'BIKE', TRUE), (2, 38, 'BIKE', TRUE), (2, 39, 'BIKE', TRUE), (2, 40, 'BIKE', TRUE),
(2, 41, 'TRUCK', TRUE), (2, 42, 'TRUCK', TRUE), (2, 43, 'TRUCK', TRUE), (2, 44, 'TRUCK', TRUE), (2, 45, 'TRUCK', TRUE);

-- Floor 3: 15 Car spots, 10 Bike spots, 5 Truck spots
INSERT INTO parking_spots (floor_id, spot_number, spot_type, is_available) 
VALUES 
(3, 1, 'CAR', TRUE), (3, 2, 'CAR', TRUE), (3, 3, 'CAR', TRUE), (3, 4, 'CAR', TRUE), (3, 5, 'CAR', TRUE),
(3, 6, 'CAR', TRUE), (3, 7, 'CAR', TRUE), (3, 8, 'CAR', TRUE), (3, 9, 'CAR', TRUE), (3, 10, 'CAR', TRUE),
(3, 11, 'CAR', TRUE), (3, 12, 'CAR', TRUE), (3, 13, 'CAR', TRUE), (3, 14, 'CAR', TRUE), (3, 15, 'CAR', TRUE),
(3, 16, 'BIKE', TRUE), (3, 17, 'BIKE', TRUE), (3, 18, 'BIKE', TRUE), (3, 19, 'BIKE', TRUE), (3, 20, 'BIKE', TRUE),
(3, 21, 'BIKE', TRUE), (3, 22, 'BIKE', TRUE), (3, 23, 'BIKE', TRUE), (3, 24, 'BIKE', TRUE), (3, 25, 'BIKE', TRUE),
(3, 26, 'TRUCK', TRUE), (3, 27, 'TRUCK', TRUE), (3, 28, 'TRUCK', TRUE), (3, 29, 'TRUCK', TRUE), (3, 30, 'TRUCK', TRUE);
