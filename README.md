# Spring Boot Kafka Producer and Consumer

This project demonstrates a simple implementation of **Apache Kafka with Spring Boot**.  
It shows how a **Producer service sends messages to a Kafka topic** and a **Consumer service listens and processes those messages**.

## Technologies Used

- Java
- Spring Boot
- Apache Kafka
- Spring Kafka
- Maven
- REST API
- JSON Serialization

## Project Architecture

Producer sends a message to Kafka topic and Consumer receives it.

Producer → Kafka Topic → Consumer

## Modules

## POST Request (Producer)

Send course data to Kafka.

POST  
http://localhost:8081/kafka/add-course

Example JSON

{
  "courseId": "javaBackend1",
  "title": "Java Spring Boot",
  "price": 5000,
  "trainer": "Siddu Bangaru"
}

This API sends the message to Kafka topic **topic1**.

---

## GET Request (Consumer)

Fetch the last consumed message.

GET  
http://localhost:8082/kafka/get-course

Example Response

Course{courseId='javaBackend1', title='Java Spring Boot', price=5000, trainer='Siddu Bangaru'} Got the data from kafka

---

# Running Kafka

Open **three command prompts**.

## Terminal 1 – Start Zookeeper

cd C:\kafka\bin\windows

zookeeper-server-start.bat ..\..\config\zookeeper.properties

---

## Terminal 2 – Start Kafka Server

cd C:\kafka\bin\windows

kafka-server-start.bat ..\..\config\server.properties

---

## Terminal 3 – Create Kafka Topic

cd C:\kafka\bin\windows

kafka-topics.bat --create --topic topic1 --bootstrap-server localhost:9092 --partitions 4 --replication-factor 1

---

# Running Spring Boot Applications

Run both applications:

Producer Service → Port 8081

Consumer Service → Port 8082

---

# Testing the Application

1 Send POST request to Producer

http://localhost:8081/kafka/add-course

2 Consumer receives message from Kafka

3 Call GET API

http://localhost:8082/kafka/get-course

---

# Example Kafka Flow

Producer Service  
        ↓  
     Kafka Topic  
        ↓  
   Consumer Service

---
