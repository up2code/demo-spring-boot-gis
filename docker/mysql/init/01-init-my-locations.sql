-- locationdb.my_locations definition
CREATE TABLE `my_locations` (
    `id` bigint NOT NULL AUTO_INCREMENT,
    `name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL,
    `latitude` double NOT NULL,
    `longitude` double NOT NULL,
    `coordinate` point NOT NULL,
    PRIMARY KEY (`id`),
    SPATIAL INDEX(coordinate)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;