INSERT INTO patient (name, email, blood_group_type, gender, age, created_at)
VALUES ('John Doe', 'john@example.com', 'A_POSITIVE', 'MALE', 30, CURRENT_DATE);

INSERT INTO patient (  name, email, blood_group_type, gender, age, created_at)
VALUES ('Alice Smith', 'alice@example.com', 'B_POSITIVE', 'FEMALE', 25, CURRENT_DATE);

INSERT INTO patient (  name, email, blood_group_type, gender, age, created_at)
VALUES ('Bob Johnson', 'bob@example.com', 'O_NEGATIVE', 'MALE', 40, CURRENT_DATE);
INSERT INTO patient (name, email, blood_group_type, gender, age, created_at)
VALUES ('Emma Wilson','emma@example.com', 'AB_POSITIVE', 'FEMALE', 28, CURRENT_DATE);

INSERT INTO patient (name, email, blood_group_type, gender, age, created_at)
VALUES ('Liam Brown', 'liam@example.com', 'O_POSITIVE', 'MALE', 35, CURRENT_DATE);

INSERT INTO patient (name, email, blood_group_type, gender, age, created_at)
VALUES ('Olivia Davis', 'olivia@example.com', 'A_NEGATIVE', 'FEMALE', 22, CURRENT_DATE);

INSERT INTO patient (name, email, blood_group_type, gender, age, created_at)
VALUES ('Noah Miller', 'noah@example.com', 'B_NEGATIVE', 'MALE', 45, CURRENT_DATE);

INSERT INTO patient (name, email, blood_group_type, gender, age, created_at)
VALUES ('Ava Taylor', 'ava@example.com', 'AB_NEGATIVE', 'FEMALE', 31, CURRENT_DATE);

INSERT INTO patient (name, email, blood_group_type, gender, age, created_at)
VALUES ('William Anderson', 'william@example.com', 'O_POSITIVE', 'MALE', 50, CURRENT_DATE);

INSERT INTO patient (name, email, blood_group_type, gender, age, created_at)
VALUES ('Sophia Thomas', 'sophia@example.com', 'A_POSITIVE', 'FEMALE', 27, CURRENT_DATE);

INSERT INTO patient (name, email, blood_group_type, gender, age, created_at)
VALUES ('James Jackson', 'james@example.com', 'B_POSITIVE', 'MALE', 38, CURRENT_DATE);

INSERT INTO patient (name, email, blood_group_type, gender, age, created_at)
VALUES ('Isabella White', 'isabella@example.com', 'O_NEGATIVE', 'FEMALE', 29, CURRENT_DATE);

-- ========================
-- INSERT APPOINTMENTS (ID removed)
-- ========================



INSERT INTO doctor (name, specialization, email, created_at) VALUES
                                                                 ('Dr. John Smith', 'Cardiology', 'john.smith@gmail.com', CURRENT_TIMESTAMP),
                                                                 ('Dr. Alice Brown', 'Neurology', 'alice.brown@gmail.com', CURRENT_TIMESTAMP),
                                                                 ('Dr. Robert Wilson', 'Orthopedics', 'robert.wilson@gmail.com', CURRENT_TIMESTAMP);


INSERT INTO appointments (patient_id, doctor_id, appointment_time) VALUES
                                                                       (1, 3, CURRENT_TIMESTAMP),
                                                                       (2, 2, CURRENT_TIMESTAMP);
