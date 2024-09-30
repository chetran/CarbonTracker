CREATE TABLE Cars (
    make TEXT,
    model TEXT,
    year TEXT,
    id TEXT PRIMARY KEY
);

CREATE TABLE Users (
    username TEXT PRIMARY KEY,
    password TEXT
);

CREATE TABLE EstimationHistory (
    username TEXT,
    type TEXT,
    estimation TEXT,
    date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CHECK (type IN ('vehicle', 'electricity')),
    FOREIGN KEY (username) REFERENCES Users (username)
);
