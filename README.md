# MYDB — Spring Boot Katmanlı Mimari & Web Arayüzü

Spring Boot ve Spring Data JPA kullanılarak geliştirilmiş, **Lombok kullanılmadan** (standart getter/setter ve yapıcı metotlarla) kurgulanmış 5 tablolu katmanlı mimari (`Entity`, `Repository`, `Service`, `Controller`) ve basit bir web paneli (`index.html`) örneğidir.

## Kapsanan Tablolar ve Uç Noktalar

* **Customers:** `/api/customers`
* **Employees:** `/api/employees`
* **Products:** `/api/products`
* **Expenses:** `/api/expenses`
* **Transactions:** `/api/transactions`

## Mimari Yapı

* **Entity:** Veritabanı tablolarına karşılık gelen Java sınıfları.
* **Repository:** Spring Data JPA üzerinden veritabanı sorgularını yöneten arayüzler.
* **Service:** İş kurallarını ve null/veri doğrulamalarını (`BigDecimal` kontrolleri dâhil) barındıran katman.
* **Controller:** HTTP isteklerini (`GET`, `POST` vb.) karşılayıp JSON yanıtları üreten REST uç noktaları.
* **Static UI (`src/main/resources/static/index.html`):** Tablolar arası geçiş, kayıt listeleme ve yeni kayıt ekleme (`POST`) arayüzü.

## Yapılandırma (`application.properties`)

`src/main/resources/application.properties` dosyasında kendi yerel MySQL ayarlarını tanımlaman gerekir:

```properties
spring.application.name=mydb

spring.datasource.url=jdbc:mysql://localhost:3306/mydb
spring.datasource.username=root
spring.datasource.password=YOUR_PASSWORD

spring.jpa.hibernate.ddl-auto=validate
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
