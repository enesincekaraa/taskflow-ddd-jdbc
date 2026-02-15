📌 TaskFlow – Core Java + JDBC + DDD Mimari

Bu proje, Spring veya ORM kullanmadan, saf Java ve JDBC ile transaction yönetimini, domain model tasarımını ve katmanlı mimariyi anlamak amacıyla geliştirilmiştir.

🎯 Amaç

Framework’lerin arkasındaki mekanizmaları gerçekten öğrenmek:

Transaction (commit / rollback)

Domain-driven design yaklaşımı

DTO – Entity ayrımı

Katmanlı mimari

Atomic operasyonlar

Servis katmanında transaction yönetimi

🧱 Kullanılan Teknolojiler

Java (Core Java)

JDBC

PostgreSQL (Docker)

Manuel transaction yönetimi

Clean Architecture yaklaşımı


🏗 Mimari Yapı
Service Katmanı → Use-case + Transaction sınırı
Repository Katmanı → Veritabanı işlemleri
Domain (Entity) → İş kuralları
DTO Katmanı → Veri taşıma nesneleri
Mapper → Dönüştürme işlemleri


🔥 Öne Çıkan Konular

✔ Static factory method (Task.create)
✔ Rich Domain Model (Anemic model değil)
✔ Entity içinde validation ve business rule
✔ DTO (Create / Update / Response ayrımı)
✔ Mapper pattern
✔ Manuel transaction yönetimi
✔ Aynı connection ile atomic işlem
✔ Audit tablosu ile transaction örneği

🗄 Veritabanı

PostgreSQL Docker üzerinde çalışmaktadır.

Tablolar:

tasks

task_audit

💡 Bu Projede Öğrendiklerim

Transaction sınırı neden Service katmanında olmalı?

Repository neden business logic bilmemeli?

Domain kuralları neden entity içinde olmalı?

Concurrency ve transaction farkı nedir?

Framework kullanmadan transaction nasıl yönetilir?