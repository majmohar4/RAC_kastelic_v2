-- MariaDB dump 10.19  Distrib 10.4.28-MariaDB, for osx10.10 (x86_64)
--
-- Host: localhost    Database: bookcollection
-- ------------------------------------------------------
-- Server version	10.4.28-MariaDB

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;

--
-- Table structure for table `authors`
--

DROP TABLE IF EXISTS `authors`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `authors` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `name` varchar(100) DEFAULT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `name` (`name`)
) ENGINE=InnoDB AUTO_INCREMENT=64 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `authors`
--

LOCK TABLES `authors` WRITE;
/*!40000 ALTER TABLE `authors` DISABLE KEYS */;
INSERT INTO `authors` VALUES (32,'Albert Camus'),(30,'Andrej Blatnik'),(16,'Berta Bojetu'),(15,'Boris Cavazza'),(3,'Boris Pahor'),(20,'Brina Svit'),(19,'Bronja Žakelj'),(25,'Ciril Kosmač'),(11,'Drago Jančar'),(1,'Feri Lainšček'),(10,'Fran Levstik'),(8,'Fran Milčinski'),(23,'Fran Saleški Finžgar'),(14,'Goran Vojnović'),(21,'Igor Karlovšek'),(7,'Ivan Cankar'),(34,'Ivan Sivec'),(9,'Ivan Tavčar'),(31,'Jean-Paul Sartre'),(22,'Josip Jurčič'),(5,'Lojze Kovačič'),(17,'Maja Haderlap'),(29,'Milan Kundera'),(4,'Miško Kranjec'),(27,'Mitja Čander'),(18,'Mojca Kumerdej'),(2,'Natalija Pavlič'),(24,'Prežihov Voranc'),(33,'Prizori v mestu'),(13,'Svetlana Makarovič'),(12,'Tone Seliškar'),(28,'Vinko Möderndorfer'),(6,'Vladimir Bartol'),(26,'Vlado Žabot');
/*!40000 ALTER TABLE `authors` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `book`
--

DROP TABLE IF EXISTS `book`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `book` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `title` varchar(50) DEFAULT NULL,
  `author_id` int(11) DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `book_author_fk` (`author_id`),
  CONSTRAINT `book_author_fk` FOREIGN KEY (`author_id`) REFERENCES `authors` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=2056 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `book`
--

LOCK TABLES `book` WRITE;
/*!40000 ALTER TABLE `book` DISABLE KEYS */;
INSERT INTO `book` VALUES (2001,'Kurji pastir',1),(2002,'Kava s smetano',2),(2003,'Pevci pozabljenih let',3),(2004,'Galjot',4),(2005,'Prišleki',5),(2006,'Alamut',6),(2007,'Na klancu',7),(2008,'Hlapec Jernej in njegova pravica',7),(2009,'Butalci',8),(2010,'Visoška kronika',9),(2011,'Cvetje v jeseni',9),(2012,'Martin Krpan',10),(2013,'Dvojnik',11),(2014,'Katarina, pav in jezuit',11),(2015,'Zlati poročnik',12),(2016,'Bratovščina Sinjega galeba',12),(2017,'Mrtvec pride po ljubico',13),(2018,'Sapramiška',13),(2019,'Čefurji raus!',14),(2020,'Jugoslavija, moja dežela',14),(2021,'Iqball hotel',15),(2022,'Filio ni doma',16),(2023,'Ptičja hiša',16),(2024,'Angel pozabe',17),(2025,'Kronosova žetev',18),(2026,'Belo se pere na devetdeset',19),(2027,'Opoldne v senci',20),(2028,'Cona 0',21),(2029,'Gimnazijec',21),(2030,'Pasja procesija',13),(2031,'Deseti brat',22),(2032,'Sosedov sin',22),(2033,'Kozlovska sodba v Višnji Gori',22),(2034,'Pod svobodnim soncem',23),(2035,'Strici so mi povedali',4),(2036,'Povest o dobrih ljudeh',4),(2037,'Samorastniki',24),(2038,'Doberdob',24),(2039,'Požganica',24),(2040,'Solzice',24),(2041,'Balada o trobenti in oblaku',25),(2042,'Tantadruj',25),(2043,'Pomladni dan',25),(2044,'Ugasli zmaj',26),(2045,'Pastorala',26),(2046,'Slepec',27),(2047,'Vaje iz tesnobe',28),(2048,'Neznosna lahkost bivanja',29),(2049,'Zabava za vse',30),(2050,'Še ena zgodba',30),(2051,'Gnus',31),(2052,'Tujec',32),(2053,'Hiša Marije Pomočnice',7),(2054,'Milan Kleč',33),(2055,'Zrelo sadje',34);
/*!40000 ALTER TABLE `book` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `book_zaloga`
--

DROP TABLE IF EXISTS `book_zaloga`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `book_zaloga` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `book_id` int(11) DEFAULT NULL,
  `cena_nakupa` decimal(10,2) DEFAULT NULL,
  `cena_prodaja` decimal(10,2) DEFAULT NULL,
  `qty` int(11) DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `book_id` (`book_id`),
  CONSTRAINT `book_zaloga_ibfk_1` FOREIGN KEY (`book_id`) REFERENCES `book` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=64 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `book_zaloga`
--

LOCK TABLES `book_zaloga` WRITE;
/*!40000 ALTER TABLE `book_zaloga` DISABLE KEYS */;
INSERT INTO `book_zaloga` VALUES (1,2001,NULL,11.11,11),(2,2002,NULL,22.22,22),(3,2003,NULL,33.33,33),(4,2004,NULL,44.44,44),(5,2005,NULL,55.55,55),(6,2006,NULL,9.99,100),(7,2007,NULL,9.99,100),(8,2008,NULL,9.99,100),(9,2009,NULL,9.99,100),(10,2010,NULL,9.99,100),(11,2011,NULL,9.99,100),(12,2012,NULL,9.99,100),(13,2013,NULL,9.99,100),(14,2014,NULL,9.99,100),(15,2015,NULL,9.99,100),(16,2016,NULL,9.99,100),(17,2017,NULL,9.99,100),(18,2018,NULL,9.99,100),(19,2019,NULL,9.99,100),(20,2020,NULL,9.99,100),(21,2021,NULL,9.99,100),(22,2022,NULL,9.99,100),(23,2023,NULL,9.99,100),(24,2024,NULL,9.99,100),(25,2025,NULL,9.99,100),(26,2026,NULL,9.99,100),(27,2027,NULL,9.99,100),(28,2028,NULL,9.99,100),(29,2029,NULL,9.99,100),(30,2030,NULL,9.99,100),(31,2031,NULL,10.99,100),(32,2032,NULL,9.99,100),(33,2033,NULL,9.99,100),(34,2034,NULL,9.99,100),(35,2035,NULL,9.99,100),(36,2036,NULL,9.99,100),(37,2037,NULL,9.99,100),(38,2038,NULL,9.99,100),(39,2039,NULL,9.99,100),(40,2040,NULL,9.99,100),(41,2041,NULL,9.99,100),(42,2042,NULL,9.99,100),(43,2043,NULL,9.99,100),(44,2044,NULL,9.99,100),(45,2045,NULL,9.99,100),(46,2046,NULL,9.99,100),(47,2047,NULL,9.99,100),(48,2048,NULL,9.99,100),(49,2049,NULL,9.99,100),(50,2050,NULL,9.99,100),(51,2051,NULL,9.99,100),(52,2052,NULL,9.99,100),(53,2053,NULL,9.99,100),(54,2054,NULL,9.99,100),(55,2055,NULL,9.99,100);
/*!40000 ALTER TABLE `book_zaloga` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2026-02-18 18:57:13
