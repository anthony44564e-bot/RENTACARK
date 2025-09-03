CREATE DATABASE IF NOT EXISTS rentcardb;
USE rentcardb;

CREATE TABLE IF NOT EXISTS customers (
  dni VARCHAR(32) PRIMARY KEY,
  name VARCHAR(100),
  model VARCHAR(50),
  marca VARCHAR(50),
  feNacimiento DATE,
  tiene_tc BOOLEAN
);
