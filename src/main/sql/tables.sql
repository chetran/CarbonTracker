CREATE TABLE Cars (
    make TEXT NOT NULL,
    model TEXT NOT NULL,
    year TEXT NOT NULL,
    id TEXT PRIMARY KEY
);

CREATE TABLE Users (
    username TEXT PRIMARY KEY,
    password TEXT NOT NULL
);

CREATE TABLE EstimationHistory (
    username TEXT NOT NULL,
    type TEXT NOT NULL,
    estimation DOUBLE PRECISION NOT NULL,
    date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CHECK (type IN ('vehicle', 'electricity')),
    FOREIGN KEY (username) REFERENCES Users (username) ON DELETE CASCADE
);

CREATE TABLE ProfilePictures (
    username TEXT,
    path TEXT,
    FOREIGN KEY (username) REFERENCES Users (username) ON DELETE CASCADE
)
