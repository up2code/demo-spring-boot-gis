-- locationdb.tambon definition

CREATE TABLE `tambon` (
  `AD_LEVEL` int DEFAULT NULL,
  `TA_ID` int DEFAULT NULL,
  `TAMBON_T` varchar(255) DEFAULT NULL,
  `TAMBON_E` varchar(255) DEFAULT NULL,
  `AM_ID` int DEFAULT NULL,
  `AMPHOE_T` varchar(255) DEFAULT NULL,
  `AMPHOE_E` varchar(255) DEFAULT NULL,
  `CH_ID` int DEFAULT NULL,
  `CHANGWAT_T` varchar(255) DEFAULT NULL,
  `CHANGWAT_E` varchar(255) DEFAULT NULL,
  `LAT` double DEFAULT NULL,
  `LONG` double DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;