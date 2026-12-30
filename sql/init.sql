SET NAMES utf8mb4;
DROP DATABASE IF EXISTS score_db;
CREATE DATABASE score_db DEFAULT CHARSET utf8mb4;
USE score_db;

CREATE TABLE sys_user (
  user_id     BIGINT PRIMARY KEY AUTO_INCREMENT,
  username    VARCHAR(50) NOT NULL UNIQUE,
  password    VARCHAR(100) NOT NULL,
  real_name   VARCHAR(50),
  role        VARCHAR(20),
  gender      VARCHAR(10),
  phone       VARCHAR(20),
  email       VARCHAR(50),
  major_id    BIGINT,
  class_id    BIGINT,
  status      INT DEFAULT 1,
  create_time DATETIME
);

CREATE TABLE major (
  major_id    BIGINT PRIMARY KEY AUTO_INCREMENT,
  major_name  VARCHAR(50),
  college     VARCHAR(50),
  create_time DATETIME
);

CREATE TABLE class (
  class_id     BIGINT PRIMARY KEY AUTO_INCREMENT,
  class_name   VARCHAR(50),
  major_id     BIGINT,
  grade        INT,
  head_teacher VARCHAR(50)
);

CREATE TABLE course (
  course_id  BIGINT PRIMARY KEY AUTO_INCREMENT,
  course_name VARCHAR(50),
  credit     DECIMAL(3,1),
  hours      INT,
  teacher_id BIGINT,
  major_id   BIGINT,
  class_id   BIGINT
);

CREATE TABLE score (
  score_id    BIGINT PRIMARY KEY AUTO_INCREMENT,
  student_id  BIGINT,
  course_id   BIGINT,
  usual_score DECIMAL(5,1),
  exam_score  DECIMAL(5,1),
  total_score DECIMAL(5,1),
  grade       VARCHAR(10),
  remark      VARCHAR(200),
  create_time DATETIME,
  update_time DATETIME,
  UNIQUE KEY uk_stu_course (student_id, course_id)
);

INSERT INTO major VALUES (1,'软件工程','工业软件学院',NOW()),(2,'计算机科学与技术','信息工程学院',NOW());
INSERT INTO class VALUES (1,'软开244班',1,2024,'王建国'),(2,'软开245班',1,2024,'王建国');

INSERT INTO sys_user(username,password,real_name,role,gender,phone,email,major_id,class_id,status,create_time) VALUES
('admin','$2b$10$0UHqgJTg9pAUlBWEApPeMujWQiGNrHb/2tWVOwDnJB7Y6PjJsEWJm','管理员','admin','男','13800000001','admin@example.com',NULL,NULL,1,NOW()),
('teacher','$2b$10$Io2HXN7Ilc6Cu6bAMdAW/.IzlBF7D/sQWopfGJ5OG/zvH4ja4VEUe','王建国','teacher','男','13800000002','teacher@example.com',NULL,NULL,1,NOW()),
('student','$2b$10$DgPndjfOEwjBDwZQOvF9RuvJ4.7QltYTzcXmkKMjUngkkaqgDwcMG','李小明','student','男','13800000010','student@example.com',1,1,1,NOW()),
('zhangsan','$2b$10$KSQXno72WGE6v8Lrruv6QO4RiBxYRDfcxMlMjXeswGJn6N6mEVPvy','张　三','student','男','13800000011','zhangsan@example.com',1,1,1,NOW()),
('lisi','$2b$10$.NIHjee/Zi9QsTuVtPSMkOxWtPsIZ44B1oikcJnY.97eTS3K9fytK','李　四','student','男','13800000012','lisi@example.com',1,1,1,NOW()),
('wangwu','$2b$10$SHwDruCEXKMLef8ShZwDe.4Z4CvZsfi1iYltOxpWikK.ChNStmPkq','王　五','student','男','13800000013','wangwu@example.com',1,1,1,NOW()),
('zhaoliu','$2b$10$Ta8fDApQKsJ6zS8hppqV9uRbukBH9iZ24fKlNRz3D5lV7VoYPOTM6','赵　六','student','男','13800000014','zhaoliu@example.com',2,2,1,NOW()),
('sunqi','$2b$10$ydEvC3EogHdj8ACJDBFBVuoONUspRl21A5Q4L686P88CLtUJ9Py0e','孙　七','student','男','13800000015','sunqi@example.com',2,2,1,NOW());

INSERT INTO course VALUES
(1,'Java Web程序设计',3.0,48,2,1,1),
(2,'数据库原理',2.5,40,2,1,1),
(3,'计算机网络',2.0,32,2,1,2);

INSERT INTO score(student_id,course_id,usual_score,exam_score,total_score,grade,create_time,update_time) VALUES
(3,1,88,85,85.9,'良好',NOW(),NOW()),
(3,2,76,72,73.2,'中等',NOW(),NOW()),
(4,1,65,58,60.1,'及格',NOW(),NOW()),
(4,2,90,88,88.6,'良好',NOW(),NOW()),
(5,1,55,62,59.9,'不及格',NOW(),NOW()),
(5,2,82,78,79.2,'中等',NOW(),NOW()),
(6,1,70,66,67.2,'及格',NOW(),NOW()),
(6,2,60,59,59.3,'不及格',NOW(),NOW()),
(7,3,78,74,75.2,'中等',NOW(),NOW()),
(8,3,88,85,85.9,'良好',NOW(),NOW());