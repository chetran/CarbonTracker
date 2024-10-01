CREATE VIEW monthlyEmissions AS
SELECT username, EXTRACT (YEAR FROM date) AS year, EXTRACT(MONTH FROM date) AS month, estimation
FROM EstimationHistory
GROUP BY (username, month, year);