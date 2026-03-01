API Automation - Reqres

Project ini merupakan automation testing untuk REST API menggunakan Rest Assured dan TestNG.
Pengujian dilakukan pada endpoint API Reqres dengan pendekatan clean structure, environment configuration, response validation, dan CI integration.





---

## Tech Stack

- Java 17
- Rest Assured
- TestNG
- JSON Schema Validator
- Gradle
- Dotenv (Environment configuration)
- GitHub Actions (CI)

---

## Struktur Project
![Extent Struktur](assets/struktur-1.png)


---

## Konfigurasi Environment

Base URL dan API Key dikonfigurasi melalui file:
.env


---

## Cakupan Pengujian

### Endpoint Users

- Get user berdasarkan ID valid
- Get user dengan ID tidak ditemukan (404)
- Get users berdasarkan page
- Get users dengan page tidak valid
- Validasi status code
- Validasi response body
- Validasi JSON schema
- Negative test case

---

## Validasi yang Dilakukan

- Status Code Assertion
- Field Validation
- JSON Schema Validation
- Empty Response Validation
- Negative Testing

---

## ▶Cara Menjalankan

### Jalankan Semua Test
./gradlew clean test


---

## CI Pipeline

Project ini sudah terintegrasi dengan GitHub Actions.

Pipeline akan berjalan otomatis saat:
- Push ke branch main
- Pull request

CI akan melakukan:
- Setup Java
- Install dependency
- Menjalankan automation test

---

## Catatan

- Request specification dipusatkan di BaseApiTest
- Struktur test dipisahkan per endpoint
- Siap dikembangkan untuk endpoint lain
- Mendukung response validation berbasis schema

---

## 👤 Author

Dafit Saputra Utama
Automation QA Engineer
