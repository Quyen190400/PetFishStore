{
"productName": "Cá Koi Nhật",
"quantity": 2,
"price": 150.50
}

## 2. Start Zookeeper
Kafka cần Zookeeper (trừ khi bạn dùng mode mới Kraft).
Trong thư mục Kafka:
```agsl
bin/zookeeper-server-start.sh config/zookeeper.properties
```
👉 Nếu Windows thì dùng:
```agsl
D:\working\kafka_2.13-3.7.2>bin\windows\zookeeper-server-start.bat config\zookeeper.properties
```

## 3. Start Kafka broker

Mở một terminal khác:
```agsl
bin/kafka-server-start.sh config/server.properties
```
👉 Windows:
```agsl
bin\windows\kafka-server-start.bat config\server.properties
```

## 4. Kiểm tra

Tạo 1 topic thử:
```agsl
D:\working\kafka_2.13-3.7.2>bin\kafka-topics.sh --create --topic orders --bootstrap-server localhost:9092 --partitions 1 --replication-factor 1
```

## 5. Kết nối Spring Boot

Trong application.yml của bạn:
```agsl
spring:
  kafka:
    bootstrap-servers: localhost:9092

```

![img.png](img.png)