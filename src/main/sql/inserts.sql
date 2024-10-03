INSERT INTO Users (username, password) VALUES 
('emelie', 'password123'),
('josuf', 'mypassword'),
('sourena', 'securepass');

INSERT INTO EstimationHistory (username, type, estimation, date) VALUES
('emelie', 'vehicle', 135.75, '2024-01-20 12:45:00'),
('emelie', 'electricity', 85.60, '2024-02-10 17:30:00'),
('emelie', 'vehicle', 150.25, '2024-03-01 09:15:00'),
('emelie', 'electricity', 92.10, '2024-04-15 13:40:00');

INSERT INTO EstimationHistory (username, type, estimation, date) VALUES
('josuf', 'electricity', 100.00, '2024-05-01 11:00:00'),
('josuf', 'vehicle', 320.80, '2024-05-01 10:00:00'),
('josuf', 'electricity', 62.55, '2024-06-05 14:20:00'),
('josuf', 'vehicle', 305.45, '2024-07-10 11:10:00'),
('josuf', 'electricity', 68.90, '2024-08-01 16:50:00');


INSERT INTO EstimationHistory (username, type, estimation, date) VALUES
('sourena', 'vehicle', 195.40, '2024-09-05 08:30:00'),
('sourena', 'electricity', 100.20, '2024-08-30 12:10:00'),
('sourena', 'vehicle', 210.75, '2024-03-10 18:00:00'),
('sourena', 'electricity', 110.35, '2024-07-22 19:25:00');
