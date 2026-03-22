create database Hospital_DB;
use Hospital_DB;

create table patient (
    id int primary key auto_increment,
    name varchar(100),
    age int,
    gender varchar(10),
    diagnosis varchar(255)
);

insert into patient (name, age, gender, diagnosis) values
('Nguyen Van A', 30, 'Nam', 'Sot xuat huyet'),
('Tran Thi B', 25, 'Nu', 'Cam cum'),
('Le Van C', 40, 'Nam', 'Tieu duong');

create table pharmacy (
    id int auto_increment primary key,
    medicine_name varchar(100),
    stock int
);

insert into pharmacy (medicine_name, stock) values
('Paracetamol', 100),
('Aspirin', 50),
('Vitamin C', 200);

create table beds (
    bed_id int primary key,
    bed_status varchar(50)
);

insert into beds (bed_id, bed_status) values
(1, 'Empty'),
(2, 'Empty'),
(3, 'Occupied');

create table doctors (
    doctor_id int primary key,
    name varchar(100),
    specialty varchar(100)
);

insert into doctors values
(1, 'Nguyen Van A', 'Noi khoa'),
(2, 'Tran Thi B', 'Ngoai khoa');