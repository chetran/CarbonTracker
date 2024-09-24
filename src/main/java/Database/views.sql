CREATE VIEW TotalEmissionsPerUser AS
SELECT username,SUM(emission)AS totalEmissions
FROM RegisteredEmissions
GROUP BY (username);

CREATE VIEW GetEmissionPerYear AS
SELECT username, EXTRACT (YEAR FROM dateOfRegisterion) AS RegYear,SUM(emission) AS emissions
FROM RegisteredEmissions
GROUP BY (username,RegYear);

CREATE VIEW GetEmissionPerMonth AS
SELECT username, EXTRACT (YEAR FROM dateOfRegisterion) AS RegYear, EXTRACT(MONTH FROM dateOfRegisterion) AS RegMonth, SUM(emission) as emissions
FROM RegisteredEmissions
GROUP BY (username, RegMonth, RegYear);

CREATE VIEW GetEmissionPerDay AS
SELECT username, EXTRACT (YEAR FROM dateOfRegisterion) AS RegYear, EXTRACT(MONTH FROM dateOfRegisterion) AS RegMonth, EXTRACT(DAY FROM dateOfRegisterion) AS RegDay,SUM(emission) AS emissions
FROM RegisteredEmissions
GROUP BY (username, RegDay,RegMonth, RegYear);

CREATE VIEW GetEmissionPerCar AS
SELECT username, make,model,year,SUM(emission) AS emissions
FROM RegisteredEmissions
GROUP BY (username,make,model,year);