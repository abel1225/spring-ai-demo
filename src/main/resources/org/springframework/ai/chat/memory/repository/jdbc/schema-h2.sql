DROP TABLE IF EXISTS `books`;
CREATE TABLE `books`
(
    `id`   bigint NOT NULL AUTO_INCREMENT,
    `title` varchar(225) ,
    `category` varchar(225) ,
    `author` varchar(225) ,
    `publicationDate` Timestamp,
    `isbn`  varchar(225),
    primary key(`id`)
);