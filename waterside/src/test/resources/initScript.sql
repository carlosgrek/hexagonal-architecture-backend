CREATE DATABASE waterside;
GRANT ALL
ON waterside.* TO 'root'@'%';
GRANT SHOW
DATABASES ON *.* TO 'root'@'%';
FLUSH PRIVILEGES;