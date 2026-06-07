# Banking Microservices

Aplikasi banking sederhana berbasis microservice menggunakan Spring Boot 3 + MySQL.

## Struktur Proyek

```
banking-microservices/
├── database/
│   └── schema.sql              ← Schema + seed data MySQL
├── inquiry-service/            ← Port 8081 (cek saldo & info rekening)
│   ├── pom.xml
│   └── src/main/java/com/bank/inquiry/
│       ├── InquiryServiceApplication.java
│       ├── controller/InquiryController.java
│       ├── entity/Account.java
│       ├── repository/AccountRepository.java
│       └── service/InquiryService.java
└── transfer-service/           ← Port 8082 (transfer antar rekening)
    ├── pom.xml
    └── src/main/java/com/bank/transfer/
        ├── TransferServiceApplication.java
        ├── controller/TransferController.java
        ├── dto/TransferRequest.java
        ├── dto/TransferResponse.java
        ├── entity/Account.java
        ├── entity/Transfer.java
        ├── repository/AccountRepository.java
        ├── repository/TransferRepository.java
        └── service/TransferService.java
```

## Prasyarat

- Java 17+
- Maven 3.8+
- MySQL 8.0+

## Langkah Setup

### 1. Setup Database

Buka MySQL client dan jalankan:
```sql
source database/schema.sql
```
Atau import file tersebut lewat MySQL Workbench / DBeaver.

### 2. Sesuaikan Konfigurasi Database

Edit file `application.properties` di masing-masing service:
```
inquiry-service/src/main/resources/application.properties
transfer-service/src/main/resources/application.properties
```

Ganti bagian ini sesuai MySQL kamu:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/banking_db?...
spring.datasource.username=root
spring.datasource.password=yourpassword
```

### 3. Jalankan Setiap Service

**Terminal 1 — Inquiry Service:**
```bash
cd inquiry-service
mvn spring-boot:run
```

**Terminal 2 — Transfer Service:**
```bash
cd transfer-service
mvn spring-boot:run
```

---

## API Endpoints

### Inquiry Service (localhost:8081)

| Method | Endpoint | Deskripsi |
|--------|----------|-----------|
| GET | `/inquiry/all` | Ambil semua rekening |
| GET | `/inquiry/{accountNo}` | Cek info & saldo rekening |

### Transfer Service (localhost:8082)

| Method | Endpoint | Deskripsi |
|--------|----------|-----------|
| POST | `/transfer` | Lakukan transfer |
| GET | `/transfer/history/{accountNo}` | Riwayat transfer rekening |

---

## Contoh Request Postman

### Cek semua rekening
```
GET http://localhost:8081/inquiry/all
```

### Cek saldo satu rekening
```
GET http://localhost:8081/inquiry/1234567890
```

### Transfer
```
POST http://localhost:8082/transfer
Content-Type: application/json

{
  "sourceAccount": "1234567890",
  "destinationAccount": "0987654321",
  "amount": 500000,
  "note": "Bayar makan siang"
}
```

### Riwayat transfer
```
GET http://localhost:8082/transfer/history/1234567890
```

---

## Data Dummy (sudah ada setelah jalankan schema.sql)

| No. Rekening | Nama | Saldo |
|---|---|---|
| 1234567890 | Budi Santoso | Rp 5.000.000 |
| 0987654321 | Siti Rahayu | Rp 3.000.000 |
| 1111222233 | Ahmad Fauzi | Rp 7.500.000 |
| 4444555566 | Dewi Lestari | Rp 1.200.000 |
| 7777888899 | Rudi Hermawan | Rp 15.000.000 |
