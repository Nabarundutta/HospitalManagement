INSERT INTO patient
 (name, local_date, email, gender, local_date_time, blood_group_type)
 VALUES
 ('John Doe', '2002-10-10', 'john.doe@example.com', 'Male', NOW(), 'A_POSITIVE'),
 ('Alice Smith', '1998-05-15', 'alice.smith@example.com', 'Female', NOW(), 'B_POSITIVE'),
 ('Bob Johnson', '1995-08-21', 'bob.johnson@example.com', 'Male', NOW(), 'O_POSITIVE'),
 ('Emma Wilson', '2001-12-03', 'emma.wilson@example.com', 'Female', NOW(), 'AB_POSITIVE'),
 ('Michael Brown', '1997-03-19', 'michael.brown@example.com', 'Male', NOW(), 'A_NEGATIVE'),
 ('Sophia Davis', '1999-11-28', 'sophia.davis@example.com', 'Female', NOW(), 'B_NEGATIVE'),
 ('David Miller', '1996-07-09', 'david.miller@example.com', 'Male', NOW(), 'O_NEGATIVE'),
 ('Olivia Taylor', '2000-04-17', 'olivia.taylor@example.com', 'Female', NOW(), 'AB_NEGATIVE'),
 ('James Anderson', '1994-09-30', 'james.anderson@example.com', 'Male', NOW(), 'A_POSITIVE'),
 ('Isabella Thomas', '2003-01-25', 'isabella.thomas@example.com', 'Female', NOW(), 'O_POSITIVE');


 INSERT INTO doctor (name, specialization, email)
 VALUES
 ('Dr. Amit Sharma', 'Cardiology', 'amit.sharma@hospital.com'),
 ('Dr. Priya Sen', 'Neurology', 'priya.sen@hospital.com'),
 ('Dr. Rajesh Kumar', 'Orthopedics', 'rajesh.kumar@hospital.com'),
 ('Dr. Ananya Roy', 'Pediatrics', 'ananya.roy@hospital.com'),
 ('Dr. Vivek Gupta', 'Dermatology', 'vivek.gupta@hospital.com'),
 ('Dr. Sneha Das', 'Gynecology', 'sneha.das@hospital.com'),
 ('Dr. Arjun Mehta', 'General Medicine', 'arjun.mehta@hospital.com'),
 ('Dr. Neha Kapoor', 'ENT', 'neha.kapoor@hospital.com'),
 ('Dr. Rohan Bose', 'Psychiatry', 'rohan.bose@hospital.com'),
 ('Dr. Kavita Singh', 'Ophthalmology', 'kavita.singh@hospital.com');