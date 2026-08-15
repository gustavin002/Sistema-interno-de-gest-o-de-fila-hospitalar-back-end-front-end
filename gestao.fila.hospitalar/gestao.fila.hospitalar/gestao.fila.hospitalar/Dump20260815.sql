CREATE DATABASE  IF NOT EXISTS `sistema_gestao_fila_hospitalar` /*!40100 DEFAULT CHARACTER SET utf8mb4 */;
USE `sistema_gestao_fila_hospitalar`;
-- MySQL dump 10.13  Distrib 5.6.23, for Win64 (x86_64)
--
-- Host: 127.0.0.1    Database: sistema_gestao_fila_hospitalar
-- ------------------------------------------------------
-- Server version	5.5.5-10.4.24-MariaDB

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;

--
-- Table structure for table `atendimento`
--

DROP TABLE IF EXISTS `atendimento`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `atendimento` (
  `id_atendimento` int(11) NOT NULL AUTO_INCREMENT,
  `horario_chegada_atendimento` datetime NOT NULL,
  `horario_atendimento` datetime DEFAULT NULL,
  `sintomas_atendimento` varchar(255) DEFAULT NULL,
  `etapas_atendimento` varchar(255) NOT NULL,
  `gravidade_atendimento` varchar(255) DEFAULT NULL,
  `id_paciente` int(11) NOT NULL,
  `id_medico` int(11) DEFAULT NULL,
  PRIMARY KEY (`id_atendimento`),
  KEY `id_paciente` (`id_paciente`),
  KEY `id_medico` (`id_medico`),
  CONSTRAINT `atendimento_ibfk_1` FOREIGN KEY (`id_paciente`) REFERENCES `paciente` (`id_paciente`),
  CONSTRAINT `atendimento_ibfk_2` FOREIGN KEY (`id_medico`) REFERENCES `medico` (`id_medico`)
) ENGINE=InnoDB AUTO_INCREMENT=7 DEFAULT CHARSET=utf8mb4;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `atendimento`
--

LOCK TABLES `atendimento` WRITE;
/*!40000 ALTER TABLE `atendimento` DISABLE KEYS */;
INSERT INTO `atendimento` VALUES (1,'2026-08-15 14:00:00','2026-08-15 16:51:24','grehg','Finalizado','Amarelo',1,NULL),(2,'2026-08-15 14:15:00','2026-08-15 14:35:00','Dor lombar moderada','Finalizado','verde',2,NULL),(3,'2026-08-15 14:50:00',NULL,NULL,'Aguardando triagem',NULL,3,NULL),(4,'2026-08-15 10:00:00','2026-08-15 10:20:00','Renovação de receita médica','finalizado','azul',4,2),(5,'2026-08-15 15:00:00','2026-08-15 15:05:00','Corte profundo no braço com sangramento','Finalizado','laranja',5,NULL),(6,'2026-08-15 16:28:40','2026-08-15 16:51:08','hret4352','Finalizado','Vermelho',3,NULL);
/*!40000 ALTER TABLE `atendimento` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `medico`
--

DROP TABLE IF EXISTS `medico`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `medico` (
  `id_medico` int(11) NOT NULL AUTO_INCREMENT,
  `nome_medico` varchar(255) NOT NULL,
  `tipo_medico` varchar(255) NOT NULL,
  PRIMARY KEY (`id_medico`)
) ENGINE=InnoDB AUTO_INCREMENT=6 DEFAULT CHARSET=utf8mb4;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `medico`
--

LOCK TABLES `medico` WRITE;
/*!40000 ALTER TABLE `medico` DISABLE KEYS */;
INSERT INTO `medico` VALUES (1,'Dr. Paulo Mendes','Pediatra'),(2,'Dra. Juliana Castro','Ortopedista'),(3,'Dr. Fernando Rocha','Cardiologista'),(4,'Dra. Camila Alves','Ginecologista'),(5,'Dr. Rodrigo Peixoto','Clínico Geral');
/*!40000 ALTER TABLE `medico` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `paciente`
--

DROP TABLE IF EXISTS `paciente`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `paciente` (
  `id_paciente` int(11) NOT NULL AUTO_INCREMENT,
  `nome_paciente` varchar(255) NOT NULL,
  `cpf_paciente` varchar(255) NOT NULL,
  `data_nascimento_paciente` date NOT NULL,
  `disponibilidade_paciente` varchar(255) NOT NULL,
  PRIMARY KEY (`id_paciente`),
  UNIQUE KEY `cpf_paciente` (`cpf_paciente`)
) ENGINE=InnoDB AUTO_INCREMENT=7 DEFAULT CHARSET=utf8mb4;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `paciente`
--

LOCK TABLES `paciente` WRITE;
/*!40000 ALTER TABLE `paciente` DISABLE KEYS */;
INSERT INTO `paciente` VALUES (1,'Carlos Silva','123.456.789-00','1985-05-20','disponível para triagem'),(2,'Maria Oliveira','222.333.444-55','1990-08-10','disponível para triagem'),(3,'João Santos','333.444.555-66','1975-11-25','disponível para triagem'),(4,'Fernanda Lima','444.555.666-77','2000-02-14','indisponível para triagem'),(5,'Paula Souza','666.777.888-99','1995-12-30','disponível para triagem'),(6,'gu','121','2026-08-15','disponível para triagem');
/*!40000 ALTER TABLE `paciente` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2026-08-15 16:52:16
