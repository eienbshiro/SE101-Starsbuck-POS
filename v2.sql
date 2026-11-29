-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1:3306
-- Generation Time: May 18, 2025 at 11:29 AM
-- Server version: 8.3.0
-- PHP Version: 8.2.18

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `biss`
--

-- --------------------------------------------------------

--
-- Table structure for table `order_trans`
--

DROP TABLE IF EXISTS `order_trans`;
CREATE TABLE IF NOT EXISTS `order_trans` (
  `order_id` int NOT NULL AUTO_INCREMENT,
  `order_datetime` timestamp NOT NULL,
  `order_items` json NOT NULL,
  `order_total` int NOT NULL,
  `cs_id` int NOT NULL,
  PRIMARY KEY (`order_id`),
  KEY `cs_id` (`cs_id`)
) ENGINE=InnoDB AUTO_INCREMENT=7 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

-- --------------------------------------------------------

--
-- Table structure for table `products`
--

DROP TABLE IF EXISTS `products`;
CREATE TABLE IF NOT EXISTS `products` (
  `prod_id` int NOT NULL AUTO_INCREMENT,
  `prod_name` varchar(225) NOT NULL,
  `prod_price` varchar(225) NOT NULL,
  `prod_type` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `prod_qty` int NOT NULL,
  `isactive` int NOT NULL,
  PRIMARY KEY (`prod_id`)
) ENGINE=InnoDB AUTO_INCREMENT=24 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

--
-- Dumping data for table `products`
--

INSERT INTO `products` (`prod_id`, `prod_name`, `prod_price`, `prod_type`, `prod_qty`, `isactive`) VALUES
(1, 'Chai Tea Cream Frappuccino', '190', 'Cream-based Frappuccino', 999, 1),
(2, 'Strawberries and Cream Frappuccino', '200', 'Cream-based Frappuccino', 999, 1),
(3, 'Full Matcha Cream Frappuccino', '220', 'Cream-based Frappuccino', 999, 1),
(4, 'Chocolate Chip Cream Frappuccino', '180', 'Cream-based Frappuccino', 999, 1),
(5, 'Espresso Frappuccino', '210', 'Coffee-based Frappuccino', 999, 1),
(6, 'White Mocha Frappuccino', '200', 'Coffee-based Frappuccino', 999, 1),
(7, 'Dark Caramel Coffee Frappuccino', '220', 'Coffee-based Frappuccino', 999, 1),
(8, 'Dark Mocha Frappuccino', '200', 'Coffee-based Frappuccino', 999, 1),
(9, 'Iced Black Tea Latte', '200', 'Iced Tea', 999, 1),
(10, 'Iced Matcha and Espresso Fusion', '220', 'Iced Tea', 999, 1),
(11, 'Iced Chai Tea Latte', '190', 'Iced Tea', 999, 1),
(12, 'Iced Green Tea Latte', '205', 'Iced Tea', 999, 1),
(13, 'Salmon Dill with Egg', '150', 'Sandwiches', 999, 1),
(14, 'Roasted Chicken Pesto', '160', 'Sandwiches', 999, 1),
(15, 'Ham and Cheese Toastie', '120', 'Sandwiches', 999, 1),
(16, 'Meatball Pasta', '170', 'Pasta', 999, 1),
(17, 'Penne Pesto with Mushroom', '200', 'Pasta', 999, 1),
(18, 'Plant-Based Classic Lasagna', '185', 'Pasta', 999, 1),
(19, 'Banana Bread', '80', 'Pastries', 999, 1),
(20, 'Glazed Doughnut', '65', 'Pastries', 999, 1),
(21, 'Chocolate Dipped Doughnut', '75', 'Pastries', 999, 1),
(22, 'Cinnamon Danish', '120', 'Pastries', 999, 1);

-- --------------------------------------------------------

--
-- Table structure for table `tbl_customer`
--

DROP TABLE IF EXISTS `tbl_customer`;
CREATE TABLE IF NOT EXISTS `tbl_customer` (
  `cs_id` int NOT NULL AUTO_INCREMENT,
  `cs_name` varchar(225) NOT NULL,
  `cs_contact` varchar(225) NOT NULL,
  `cs_address` varchar(225) NOT NULL,
  `cs_email` varchar(225) NOT NULL,
  PRIMARY KEY (`cs_id`),
  UNIQUE KEY `unique_customer_info` (`cs_name`(100),`cs_contact`(50),`cs_address`(100),`cs_email`(100))
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

--
-- Dumping data for table `tbl_customer`
--

INSERT INTO `tbl_customer` (`cs_id`, `cs_name`, `cs_contact`, `cs_address`, `cs_email`) VALUES
(1, 'test', '0937xxxxxxx', 'Earth', 'Sample@sample.com'),
(2, 'Maxx Ulritch', '09xx405xxxx', 'Pasig', '@sample.com');

-- --------------------------------------------------------

--
-- Table structure for table `tbl_employee`
--

DROP TABLE IF EXISTS `tbl_employee`;
CREATE TABLE IF NOT EXISTS `tbl_employee` (
  `ep_id` int NOT NULL AUTO_INCREMENT,
  `ep_name` varchar(225) NOT NULL,
  `ep_age` varchar(225) NOT NULL,
  `ep_salary` varchar(225) NOT NULL,
  `ep_isactive` varchar(225) NOT NULL,
  `username` varchar(255) DEFAULT NULL,
  `password` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`ep_id`)
) ENGINE=InnoDB AUTO_INCREMENT=12 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

--
-- Dumping data for table `tbl_employee`
--

INSERT INTO `tbl_employee` (`ep_id`, `ep_name`, `ep_age`, `ep_salary`, `ep_isactive`, `username`, `password`) VALUES
(1, 'Mikko Erron Briones', '20', '10000', '1', 'Apocrypha', ''),
(2, 'Ralph Joaquin Icaro', '19', '10000', '1', 'Apocrypha', '1234'),
(3, 'Donn Ronniel Salapong', '19', '10000', '1', '', '1234'),
(4, 'Ram Luis Seguin', '20', '10000', '1', '', ''),
(5, 'John Doe', '22', '19000', '1', NULL, NULL),
(6, 'Dan Heng - Imbibitor Lunae', '500', '20000', '1', NULL, NULL),
(7, 'Fu Xuan', '20', '50000', '1', 'fx_masterdiviner', 'qingquegotowork1000'),
(8, 'Fei Xiao', '1000', '100000', '1', 'merlinsclaw', 'xianzhougeneral'),
(9, 'Tingyun', '100', '0', '1', 'fuguefromanotherworld', 'foxladyrevived'),
(10, 'Raiden Bosenmori Mei', '500', '20000', '1', 'acheron_emanatorofnihility', 'sumabognaplanet'),
(11, 'ralph', '20', '2000', '1', 'rjoaquin', 'icaro');

--
-- Constraints for dumped tables
--

--
-- Constraints for table `order_trans`
--
ALTER TABLE `order_trans`
  ADD CONSTRAINT `order_trans_ibfk_1` FOREIGN KEY (`cs_id`) REFERENCES `tbl_customer` (`cs_id`),
  ADD CONSTRAINT `order_trans_ibfk_2` FOREIGN KEY (`order_id`) REFERENCES `tbl_employee` (`ep_id`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
