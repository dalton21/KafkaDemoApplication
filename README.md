# Spring Boot Kafka Demo (Java 21)


Proyecto de ejemplo que muestra la integración básica de **Apache Kafka** con **Spring Boot 3** y **Java 21**, incluyendo:


- Productor y consumidor de mensajes.
- Configuración con `application.yml`.
- Pruebas unitarias con **Kafka embebido**.
- Ejecución local con **Docker Compose**.


---


## 🚀 Requisitos
- Java 21+
- Maven 3.9+
- Docker y Docker Compose


---


## 🧩 Cómo ejecutar Kafka localmente
```bash
docker-compose up -d
```
Esto levantará **Zookeeper** y **Kafka** en `localhost:9092`.


---


## ▶️ Ejecutar la aplicación
```bash
mvn spring-boot:run
```


Luego puedes enviar mensajes con:
```bash
curl -X POST "http://localhost:8080/api/messages?message=HolaKafka"
```


El consumidor imprimirá:
```
Mensaje recibido desde Kafka: HolaKafka
```


---


## 🧪 Ejecutar tests
```bash
mvn test
```
Esto usa un **Kafka embebido** para validar que el envío y recepción de mensajes funciona correctamente.


---


## 📂 Estructura
```
kafka-demo/
├── src/main/java/org/example/kafkademo/KafkaDemoApplication.java
├── src/test/java/org/example/kafkademo/KafkaDemoApplicationTests.java
├── src/main/resources/application.yml
├── docker-compose.yml
└── pom.xml
```