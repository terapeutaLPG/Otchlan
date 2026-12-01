# Changelog - Historia zmian

## Wersja 1.0.0 (2025-07-08)

### Nowe funkcje

- ✅ Automatyczne zbieranie przedmiotów z całego świata co określony czas
- ✅ System ostrzeżeń przed zebraniem przedmiotów
- ✅ Wspólny magazyn (otchłań) dostępny dla wszystkich graczy
- ✅ Komenda `/otchlan` do otwierania interfejsu
- ✅ Komenda `/otchlan reload` do przeładowania konfiguracji
- ✅ Aliasy komend: `/abyss`, `/otch`
- ✅ Konfigurowalny interval zbierania przedmiotów
- ✅ Konfigurowalny czas ostrzeżenia
- ✅ Automatyczne czyszczenie pustej otchłani
- ✅ Wykluczanie określonych typów przedmiotów
- ✅ Ograniczanie działania do określonych światów
- ✅ Ustawianie minimalnego wieku przedmiotów przed zebraniem
- ✅ Konfigurowalny rozmiar otchłani (9-54 sloty)
- ✅ System uprawnień z poziomami dostępu
- ✅ Wsparcie dla kolorów w komunikatach
- ✅ Obsługa pełnej otchłani (przedmioty zostają na ziemi)

### Komunikaty

- ✅ Ostrzeżenie przed zebraniem przedmiotów
- ✅ Informacja o liczbie zebranych przedmiotów
- ✅ Potwierdzenie otwarcia otchłani
- ✅ Informacja o automatycznym czyszczeniu
- ✅ Ostrzeżenie o pełnej otchłani
- ✅ Komunikaty o braku uprawnień
- ✅ Potwierdzenie przeładowania konfiguracji

### Konfiguracja

- ✅ `config.yml` - główne ustawienia pluginu
- ✅ `messages.yml` - wszystkie komunikaty do edycji
- ✅ Wsparcie dla zmiennych w komunikatach ({time}, {count})
- ✅ Komentarze w plikach konfiguracyjnych

### Techniczne

- ✅ Wsparcie dla Minecraft 1.16.5+
- ✅ Kompatybilność z Spigot/Paper
- ✅ Wydajne zbieranie przedmiotów
- ✅ Obsługa błędów i walidacja konfiguracji
- ✅ Logowanie ostrzeżeń o nieprawidłowych materiałach

### Uprawnienia

- `otchlan.use` - podstawowe korzystanie z pluginu
- `otchlan.admin` - przeładowanie konfiguracji
- `otchlan.*` - wszystkie uprawnienia

## Planowane funkcje (przyszłe wersje)

### Wersja 1.1.0 (planowana)

- 🔄 Interfejs GUI z filtrami przedmiotów
- 🔄 Historia zbierania przedmiotów
- 🔄 Statystyki dla administratorów
- 🔄 Integracja z systemem ekonomii
- 🔄 Opcja sprzedawania przedmiotów z otchłani

### Wersja 1.2.0 (planowana)

- 🔄 Osobne otchłanie dla różnych grup graczy
- 🔄 System rezerwacji przedmiotów
- 🔄 Zaawansowane filtrowanie przedmiotów
- 🔄 Hook z pluginami ochrony terenu
- 🔄 API dla innych pluginów

### Wersja 1.3.0 (planowana)

- 🔄 Automatyczny backup przedmiotów
- 🔄 System powiadomień Discord/Webhook
- 🔄 Zaawansowane metryki i monitoring
- 🔄 Wsparcie dla baz danych (MySQL/SQLite)

## Legenda

- ✅ Zaimplementowane
- 🔄 W planach
- ❌ Anulowane
- 🐛 Błąd do naprawienia
