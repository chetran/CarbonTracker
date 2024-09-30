-- Inserting data into the Cars table
INSERT INTO Cars (make, model, year, id)
VALUES ('Toyota', 'Camry', '2020', 'CAR001'),
       ('Tesla', 'Model 3', '2021', 'CAR002'),
       ('Ford', 'Mustang', '2019', 'CAR003');

-- Inserting data into the Users table
INSERT INTO Users (username, password)
VALUES ('john_doe', 'password123'),
       ('jane_smith', 'securePass456'),
       ('alice_jones', 'myStrongPassword789');

-- Inserting data into the EstimationHistory table (automatically sets current date)
INSERT INTO EstimationHistory (username, type, estimation)
VALUES ('john_doe', 'vehicle', '350.45'),
       ('jane_smith', 'electricity', '120.30'),
       ('alice_jones', 'vehicle', '450.00'),
       ('john_doe', 'electricity', '89.75');
