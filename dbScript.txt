USE fintech_db;

CREATE TABLE agency (
    Id INT AUTO_INCREMENT PRIMARY KEY,
    Name VARCHAR(60) NOT NULL
);

CREATE TABLE account (
    Id INT AUTO_INCREMENT PRIMARY KEY,
    Owner VARCHAR(60) NOT NULL,
    Balance DECIMAL(15,2) NOT NULL,
    AgencyId INT NOT NULL,
    Foreign Key (AgencyId) REFERENCES agency (Id)
);

INSERT INTO agency (Name) VALUES
('Central Agency'),
('MiddleEast Agency');

INSERT INTO account (Owner, Balance, AgencyId) VALUES
('Ada Wong', 12000.00, 1),
('Jill Valentine', 10000.00, 2),
('Leon S. Kennedy', 15000.00, 1);