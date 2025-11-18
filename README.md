# Sklep internetowy Spring Boot
Sklep internetowy z klockami LEGO stworzony w Java z wykorzystaniem Spring Boot. Aplikacja oferuje kompleksowy system zakupowy sklepu internetowego z panelem administracyjnym, systemem koszyka, zamówieniami oraz bezpiecznym uwierzytelnianiem.

## Główne Funkcjonalności

### Moduł Klienta
- Katalog produktów - przeglądanie asortymentu klocków LEGO
- System koszyka - dynamiczne zarządzanie zawartością koszyka
- Proces zamówienia - kompletny formularz zamówienia z danymi dostawy
- Responsywny interfejs - dostosowany do urządzeń mobilnych

### Panel Administracyjny
- Zarządzanie produktami - dodawanie nowych pozycji do asortymentu
- Przegląd zamówień - lista wszystkich złożonych zamówień
- Secure access - zabezpieczony dostęp z rolą ADMIN

### System Bezpieczeństwa
- Uwierzytelnianie - system logowania z hashowaniem haseł BCrypt
- Autoryzacja oparta o role - ROLE_USER i ROLE_ADMIN
- Ochrona endpointów - zabezpieczone ścieżki zgodnie z uprawnieniami

### REST API
- Kompletne API - gotowe endpointy dla integracji z frontendem
- JSON responses - strukturyzowane odpowiedzi w formacie JSON
- CORS support - skonfigurowane dla współpracy z aplikacjami klienckimi

## Technologie
### Backend 
- Spring Boot 3.2 - framework aplikacyjny
- Spring Security 6 - zaawansowane uwierzytelnianie i autoryzacja
- Spring Data JPA - abstrakcja dostępu do danych
- H2 Database - baza danych w pamięci (development)
- Maven - zarządzanie zależnościami

### Frontend 
- Thymeleaf - silnik szablonów po stronie serwera
- Bootstrap CSS - responsywny framework UI
- RESTful Architecture - przygotowane pod Single Page Applications

### Bezpieczeństwo
- BCrypt Password Encoding - bezpieczne przechowywanie haseł
- Role-Based Access Control - kontrola dostępu na podstawie ról
- CSRF Protection - ochrona przed atakami Cross-Site Request Forgery
- Session Management - prawidłowe zarządzanie sesjami użytkowników

## Aplikacja
### Po uruchomieniu aplikacja dostępna jest pod adresem: `http://localhost:8080`
- Strona główna: `http://localhost:8080`
- Logowanie: `http://localhost:8080/login`
- Panel admina: `http://localhost:8080/admin`
- Konsola H2: `http://localhost:8080/h2-console`
- REST API: `http://localhost:8080/api/items`

## Dane Logowania na (login:hasło)
Administrator\
Kamil : Kamil\
Użytkownik\
user : user

## Testowanie Bazy Danych
- H2 Console: http://localhost:8080/h2-console
- JDBC URL: jdbc:h2:mem:testdb
- Username: Kamil
- Password: admin

## Endpointy
- HTML Endpoints
	- GET / - Strona główna z produktami
	- GET /order/cart - Koszyk zakupowy
	- GET /order/summary - Podsumowanie zamówienia
	- GET /admin - Panel administratora

- REST API Endpoints
	- GET /api/items - Lista wszystkich produktów
	- GET /api/cart - Zawartość koszyka
	- POST /api/cart/items/{id} - Dodanie produktu do koszyka
	- DELETE /api/cart/items/{id} - Usunięcie produktu z koszyka
	- POST /api/orders - Złożenie nowego zamówienia
	- GET /api/orders - Lista wszystkich zamówień

## Możliwości Rozwoju
- Krótkoterminowe
	- Integracja z bazą danych PostgreSQL/MySQL
	- Rozwinięcie kont użytkowników
	- System opinii i ocen produktów

- Długoterminowe
  - System płatności online (Stripe, Przelewy24)
	- Aplikacja mobilna (React Native/Flutter)
	- System rekomendacji produktów
	- Zaawansowane raporty sprzedaży
	- Integracja z systemami
	- Panel klienta z historią zamówień

