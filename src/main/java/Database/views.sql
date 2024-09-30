
CREATE VIEW TotalEmissionsPerUser AS
SELECT username,SUM(emission)AS totalEmissions
FROM RegisteredEmissions
GROUP BY (username);

CREATE VIEW GetEmissionPerYear AS
SELECT username, EXTRACT (YEAR FROM dateOfRegistration) AS RegYear,SUM(emission) AS emissions
FROM RegisteredEmissions
GROUP BY (username,RegYear);

CREATE VIEW GetEmissionPerMonth AS
SELECT username, EXTRACT (YEAR FROM dateOfRegistration) AS RegYear, EXTRACT(MONTH FROM dateOfRegistration) AS RegMonth, SUM(emission) as emissions
FROM RegisteredEmissions
GROUP BY (username, RegMonth, RegYear);

CREATE VIEW GetEmissionPerDay AS
SELECT username, EXTRACT (YEAR FROM dateOfRegistration) AS RegYear, EXTRACT(MONTH FROM dateOfRegistration) AS RegMonth, EXTRACT(DAY FROM dateOfRegistration) AS RegDay,SUM(emission) AS emissions
FROM RegisteredEmissions
GROUP BY (username, RegDay,RegMonth, RegYear);

CREATE VIEW GetEmissionPerCar AS
SELECT username, make,model,year,SUM(emission) AS emissions
FROM RegisteredEmissions
GROUP BY (username,make,model,year);