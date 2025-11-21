/*
SQLyog Community v13.3.1 (64 bit)
MySQL - 8.0.44 : Database - examduty_db
*********************************************************************
*/

/*!40101 SET NAMES utf8 */;

/*!40101 SET SQL_MODE=''*/;

/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;
CREATE DATABASE /*!32312 IF NOT EXISTS*/`examduty_db` /*!40100 DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci */ /*!80016 DEFAULT ENCRYPTION='N' */;

USE `examduty_db`;

/*Table structure for table `admins` */

DROP TABLE IF EXISTS `admins`;

CREATE TABLE `admins` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `password` varchar(255) NOT NULL,
  `username` varchar(255) NOT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `UK_mi8vkhus4xbdbqcac2jm4spvd` (`username`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

/*Data for the table `admins` */

insert  into `admins`(`id`,`password`,`username`) values 
(1,'$2a$10$SyT9SSLUJD/c8V.vax/tUu/HkdhYbOfXzAWSwglyK0KcB0/yn7XnK','admin');

/*Table structure for table `faculties` */

DROP TABLE IF EXISTS `faculties`;

CREATE TABLE `faculties` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `department` varchar(255) NOT NULL,
  `email` varchar(255) NOT NULL,
  `faculty_id` varchar(255) NOT NULL,
  `mobile` varchar(255) NOT NULL,
  `name` varchar(255) NOT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `UK_okvwiun995a8pss0idh99s7yq` (`email`),
  UNIQUE KEY `UK_i8xglou94drfptp4flhfpcqdt` (`faculty_id`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

/*Data for the table `faculties` */

insert  into `faculties`(`id`,`department`,`email`,`faculty_id`,`mobile`,`name`) values 
(1,'CSM','thakurvenkat384@gmail.com','201','9440413910','Yellaiah');

/*Table structure for table `invigilations` */

DROP TABLE IF EXISTS `invigilations`;

CREATE TABLE `invigilations` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `date` date NOT NULL,
  `end_time` time(6) NOT NULL,
  `exam_type` varchar(255) NOT NULL,
  `session` varchar(255) NOT NULL,
  `start_time` time(6) NOT NULL,
  `faculty_id` bigint NOT NULL,
  `room_id` bigint NOT NULL,
  `subject_id` bigint NOT NULL,
  PRIMARY KEY (`id`),
  KEY `FKpif25ha0tpa9heq399ntdsy2` (`faculty_id`),
  KEY `FKsgo2pqmxpi6jmqhv7b7toh3fn` (`room_id`),
  KEY `FK1hhm1adwq7guyakt5f8crax05` (`subject_id`),
  CONSTRAINT `FK1hhm1adwq7guyakt5f8crax05` FOREIGN KEY (`subject_id`) REFERENCES `subjects` (`id`),
  CONSTRAINT `FKpif25ha0tpa9heq399ntdsy2` FOREIGN KEY (`faculty_id`) REFERENCES `faculties` (`id`),
  CONSTRAINT `FKsgo2pqmxpi6jmqhv7b7toh3fn` FOREIGN KEY (`room_id`) REFERENCES `rooms` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

/*Data for the table `invigilations` */

insert  into `invigilations`(`id`,`date`,`end_time`,`exam_type`,`session`,`start_time`,`faculty_id`,`room_id`,`subject_id`) values 
(1,'2025-11-22','12:00:00.000000','Internal','Morning','11:00:00.000000',1,1,2);

/*Table structure for table `rooms` */

DROP TABLE IF EXISTS `rooms`;

CREATE TABLE `rooms` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `block_no` varchar(255) NOT NULL,
  `department` varchar(255) NOT NULL,
  `room_no` varchar(255) NOT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `UK_9w0fs99ecdg053a1ms0es66hu` (`room_no`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

/*Data for the table `rooms` */

insert  into `rooms`(`id`,`block_no`,`department`,`room_no`) values 
(1,'B','CSM','301');

/*Table structure for table `students` */

DROP TABLE IF EXISTS `students`;

CREATE TABLE `students` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `branch` varchar(255) NOT NULL,
  `email` varchar(255) NOT NULL,
  `hallticket` varchar(255) DEFAULT NULL,
  `is_dropout` bit(1) NOT NULL,
  `mobile` varchar(255) NOT NULL,
  `name` varchar(255) NOT NULL,
  `rno` varchar(255) DEFAULT NULL,
  `section` varchar(255) NOT NULL,
  `sem` int NOT NULL,
  `year` int NOT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `UK_e2rndfrsx22acpq2ty1caeuyw` (`email`),
  UNIQUE KEY `UK_s3y6etkvuc9ah3glk8s6op1k6` (`hallticket`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

/*Data for the table `students` */

insert  into `students`(`id`,`branch`,`email`,`hallticket`,`is_dropout`,`mobile`,`name`,`rno`,`section`,`sem`,`year`) values 
(1,'CSM','bhagathsinghthakur7391@gmail.com',NULL,'\0','8686983402','Bhagath singh','20R01A66B1','B',1,1);

/*Table structure for table `subjects` */

DROP TABLE IF EXISTS `subjects`;

CREATE TABLE `subjects` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `branch` varchar(255) NOT NULL,
  `code` varchar(255) NOT NULL,
  `name` varchar(255) NOT NULL,
  `sem` int NOT NULL,
  `year` int NOT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `UK_rg7x1lyii7kdyycw98d45vep5` (`code`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

/*Data for the table `subjects` */

insert  into `subjects`(`id`,`branch`,`code`,`name`,`sem`,`year`) values 
(2,'CSM','5501','DBMS',1,1),
(3,'ECE','5302','IOT',2,2);

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;
