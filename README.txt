docker exec -it my-mysql-jpa mysql -uuser -ppass123 mydb-jpa chạy truy cập database


sau khi chạy code và tạo bảng xong chạy 2 dòng lệnh database đê tạo user admin và manager

INSERT INTO users (username, email, password, role) 
VALUES ('admin', 'admin@example.com', 'admin123', 'ADMIN');


 

docker compose -f mySQL.yaml up -d --build chạy docker

