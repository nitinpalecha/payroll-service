INSERT INTO employees (id, emp_code, first_name, last_name, email, phone, department, designation, date_of_joining, base_salary, bank_account_no, bank_name, ifsc_code, pan_number, status, created_at, updated_at) VALUES
(1,'EMP2024001','Aarav','Sharma','aarav.sharma@example.com','9000000001','Engineering','Senior Developer','2022-04-01',90000,'111122223333','HDFC Bank','HDFC0001234','ABCDE1234F','ACTIVE',CURRENT_TIMESTAMP,CURRENT_TIMESTAMP),
(2,'EMP2024002','Isha','Mehta','isha.mehta@example.com','9000000002','HR','HR Manager','2021-08-15',75000,'111122223334','ICICI Bank','ICIC0001234','BCDEF1234G','ACTIVE',CURRENT_TIMESTAMP,CURRENT_TIMESTAMP),
(3,'EMP2024003','Rohan','Verma','rohan.verma@example.com','9000000003','Finance','Accountant','2023-01-10',60000,'111122223335','SBI','SBIN0001234','CDEFG1234H','ACTIVE',CURRENT_TIMESTAMP,CURRENT_TIMESTAMP),
(4,'EMP2024004','Meera','Nair','meera.nair@example.com','9000000004','Sales','Sales Executive','2023-06-05',50000,'111122223336','Axis Bank','UTIB0001234','DEFGH1234I','ACTIVE',CURRENT_TIMESTAMP,CURRENT_TIMESTAMP),
(5,'EMP2024005','Kabir','Khan','kabir.khan@example.com','9000000005','Engineering','QA Engineer','2022-11-20',65000,'111122223337','Kotak Bank','KKBK0001234','EFGHI1234J','ACTIVE',CURRENT_TIMESTAMP,CURRENT_TIMESTAMP)
ON CONFLICT DO NOTHING;
INSERT INTO users (id, emp_id, username, password, role) VALUES
(1,1,'admin','$2a$10$Dow1BMk6kzsmPCl/y3q/hu3jFQMRYUHLBBG7xJ1eADhuhIBAZv/RO','ADMIN'),
(2,2,'hr','$2a$10$Dow1BMk6kzsmPCl/y3q/hu3jFQMRYUHLBBG7xJ1eADhuhIBAZv/RO','HR'),
(3,5,'employee','$2a$10$Dow1BMk6kzsmPCl/y3q/hu3jFQMRYUHLBBG7xJ1eADhuhIBAZv/RO','EMPLOYEE')
ON CONFLICT DO NOTHING;
