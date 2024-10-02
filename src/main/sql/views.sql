
CREATE VIEW monthlyEmissions AS
SELECT username, EXTRACT (YEAR FROM date) AS year, EXTRACT(MONTH FROM date) AS month,type, SUM(estimation) AS emissions
FROM EstimationHistory
GROUP BY (username,type, month, year);

CREATE VIEW yearlyEmission AS
SELECT username, EXTRACT (YEAR FROM date) AS year, type, SUM(estimation) AS emissions
FROM EstimationHistory
GROUP BY (username, year, type);

CREATE VIEW dailyEmissions AS
SELECT username, EXTRACT (YEAR FROM date) AS year, EXTRACT(MONTH FROM date) AS month, EXTRACT(DAY FROM date) AS day, type, SUM(estimation) AS emissions
FROM EstimationHistory
GROUP BY (username, year, month, day, type);