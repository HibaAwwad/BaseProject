CREATE DATABASE IF NOT EXISTS DataBaseProjectPhase3;
USE DataBaseProjectPhase3;

SET foreign_key_checks = 0;
DROP TABLE IF EXISTS Employee;
SET foreign_key_checks = 1;

CREATE TABLE Employee (
    EmployeeIDNumber INT PRIMARY KEY,
    EmployeeName VARCHAR(16),
    EmployeePhoneNumber VARCHAR(16),
    EmployeeWorkingHours INT,
    EmployeeEmail VARCHAR(16)
);
select* FROM Employee; 

DROP TABLE IF EXISTS Drug;
CREATE TABLE Drug (
    Drugname VARCHAR(16) PRIMARY KEY,
    TradeName VARCHAR(16),
    CphoneNumber VARCHAR(16)
);
select* FROM Drug;

CREATE TABLE Doctor (
    DoctorIDNumber INT PRIMARY KEY,
    DoctorName VARCHAR(16),
    DoctorAddress VARCHAR(32),
    DoctorPhoneNumber VARCHAR(16),
    WorkingHoursForDoctor INT,
    yearsOfExperience INT,
    Specialty VARCHAR(20),
    Address VARCHAR(32),
    IDENumber INT,
    FOREIGN KEY (Address) REFERENCES DentalClinic(Address)on delete cascade,
   FOREIGN KEY (IDENumber) REFERENCES Employee(EmployeeIDNumber) on delete cascade
);

select* FROM Doctor;

CREATE TABLE DentalClinic (
    DentalCname VARCHAR(10) ,
    DentalPhoneNumber VARCHAR(16) ,
    Address VARCHAR(32) PRIMARY KEY,
    DentalSocialMediaWebsite VARCHAR(32),
    WorkingHoursForDoctor INT,
    DoctorIDNumber INT,
    FOREIGN KEY (DoctorIDNumber) REFERENCES Doctor(DoctorIDNumber) on delete cascade
);

select* FROM DentalClinic;

CREATE TABLE AssistantAndSecretary (
    AssistantIDNumber INT,
    AssistantName VARCHAR(16),
    AssistantDateOfBirth DATE,
    AssistantGender VARCHAR(1),
    WorkingHours INT,
    Address VARCHAR(32),
    EmployeeIDNumber INT,
    PRIMARY KEY (AssistantIDNumber),
    FOREIGN KEY (Address) REFERENCES DentalClinic(Address) on delete cascade,
    FOREIGN KEY (EmployeeIDNumber) REFERENCES Employee(EmployeeIDNumber) on delete cascade
);
SELECT * FROM AssistantAndSecretary;

CREATE TABLE Patients (
    PatientIDNumber INT,
    PatientNames VARCHAR(16),
    PatientAddress VARCHAR(32),
    PatientDateOfBirth DATE,
    PatientGender CHAR,
    PhoneNumberOREmail VARCHAR(16),
    MedicalHistory VARCHAR(100),
    PatientWeight INT,
    DoctorIDNumber INT,
    PRIMARY KEY (PatientIDNumber),
    FOREIGN KEY (DoctorIDNumber) REFERENCES Doctor(DoctorIDNumber) on delete cascade
);

select *from Patients;

CREATE TABLE patients_Drug_Doctor (
    PatientIDNumber INT,
    Drugname VARCHAR(16),
    DoctorIDNumber INT,
    PRIMARY KEY (PatientIDNumber, Drugname, DoctorIDNumber),
    FOREIGN KEY (PatientIDNumber) REFERENCES Patients(PatientIDNumber),
    FOREIGN KEY (Drugname) REFERENCES Drug(Drugname) on delete cascade,
    FOREIGN KEY (DoctorIDNumber) REFERENCES Doctor(DoctorIDNumber) on delete cascade
);
SELECT * FROM patients_Drug_Doctor;

SHOW TABLES;