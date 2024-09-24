CREATE TABLE Users(
    name TEXT NOT NULL,
    password TEXT NOT NULL,
    PRIMARY KEY (name)
);
CREATE TABLE CarMakes(
    make TEXT NOT NULL,
    id  TEXT NOT NULL,
    nrOfModels INT,
    PRIMARY KEY (make)
);

CREATE TABLE CarModels(
    id TEXT NOT NULL,
    make TEXT NOT NULL,
    model TEXT NOT NULL,
    year INT NOT NULL,
    FOREIGN KEY (make) REFERENCES CarMakes (make),
    PRIMARY KEY (make, model, year)
);

CREATE TABLE RegisteredEmissions(
    username TEXT NOT NULL,
    emission INT NOT NULL,
    make TEXT NOT NULL,
    model TEXT NOT NULL,
    year INT NOT NULL,
    dateOfRegistration TIMESTAMP NOT NULL,
    distance INT NOT NULL,

    PRIMARY KEY(username,dateOfRegistration), -- can only have one trip registered for the same time and user
    FOREIGN KEY (username) REFERENCES Users (name),
    FOREIGN KEY (make, model, year) REFERENCES CarModels

);


