# Plugin Otchłań

Plugin do Minecraft Spigot/Paper autorstwa **jaruso99**, który automatycznie zbiera wszystkie przedmioty leżące na ziemi w świecie gry i przenosi je do wspólnego magazynu zwanego "otchłanią".

## Funkcje

- **Automatyczne zbieranie przedmiotów**: Plugin co określony czas (domyślnie co 5 minut) zbiera wszystkie porzucone przedmioty z całego świata
- **Ostrzeżenia dla graczy**: Przed zebraniem przedmiotów wysyłane są ostrzeżenia na czacie (domyślnie 10 sekund wcześniej)
- **Ograniczony dostęp do otchłani**: Otchłań jest dostępna tylko przez ograniczony czas (domyślnie 30 sekund) po zebraniu przedmiotów
- **Powiadomienia o dostępności**: Gracze otrzymują powiadomienia gdy otchłań jest dostępna i gdy się zamyka
- **Wspólny magazyn**: Wszyscy gracze mają dostęp do otchłani poprzez komendę `/otchlan` (gdy jest dostępna)
- **Konfigurowalność**: Wszystkie ustawienia można zmieniać w pliku konfiguracyjnym
- **Wykluczanie przedmiotów**: Możliwość wykluczenia określonych typów przedmiotów z automatycznego zbierania
- **Ograniczenia światów**: Możliwość określenia w których światach plugin ma działać
- **Automatyczne czyszczenie**: Opcja automatycznego czyszczenia pustej otchłani

## Instalacja

1. Skopiuj plik `otchlan-1.0.0.jar` do folderu `plugins` na swoim serwerze Minecraft
2. Uruchom/zrestartuj serwer
3. Plugin automatycznie utworzy pliki konfiguracyjne w folderze `plugins/Otchlan/`

## Komendy

- `/otchlan` - Otwiera interfejs otchłani
- `/otchlan reload` - Przeładowuje konfigurację pluginu (wymaga uprawnień administratora)

### Aliasy komend

- `/abyss`
- `/otch`

## Uprawnienia

- `otchlan.use` - Pozwala na korzystanie z otchłani (domyślnie: wszyscy gracze)
- `otchlan.admin` - Pozwala na przeładowanie pluginu (domyślnie: operatorzy)
- `otchlan.*` - Daje wszystkie uprawnienia pluginu

## Konfiguracja

### config.yml

```yaml
# Interval między zbieraniem przedmiotów (w sekundach)
collection-interval: 300

# Czas ostrzeżenia przed zebraniem (w sekundach)
warning-time: 10

# Automatyczne czyszczenie otchłani gdy jest pusta
auto-cleanup: true

settings:
  # Maksymalna liczba slotów w otchłani (9, 18, 27, 36, 45, 54)
  max-items: 54

  # Czas w sekundach przez jaki otchłań pozostaje otwarta po zebraniu przedmiotów
  abyss-open-time: 30

  # Światy w których przedmioty mają być zbierane (puste = wszystkie światy)
  enabled-worlds: []

  # Wyklucz określone typy przedmiotów z zbierania
  excluded-items:
    - BEDROCK
    - BARRIER

  # Minimalny czas przez jaki przedmiot musi leżeć na ziemi przed zebraniem (sekundy)
  min-age: 0
```

### messages.yml

Wszystkie komunikaty można dostosować w pliku `messages.yml`:

```yaml
messages:
  abyss-title: "§8Otchłań"
  collection-warning: "§cUWAGA! Za {time} sekund wszystkie przedmioty zostaną pochłonięte przez otchłań!"
  items-collected: "§aOtchłań pochłonęła {count} przedmiotów!"
  abyss-opened: "§aOtwarto otchłań!"
  abyss-cleaned: "§eOtchłań została automatycznie wyczyszczona."
  abyss-full: "§cOtchłań jest pełna! {count} przedmiotów pozostało na ziemi."
  abyss-available: "§aOtchłań jest teraz dostępna przez {time} sekund! Użyj /otchlan aby ją otworzyć."
  abyss-closed: "§cOtchłań została zamknięta. Spróbuj ponownie po następnym zbieraniu przedmiotów."
  abyss-not-available: "§cOtchłań nie jest obecnie dostępna. Będzie dostępna po następnym zbieraniu przedmiotów."
  players-only: "Ta komenda może być użyta tylko przez graczy!"
  config-reloaded: "Konfiguracja została przeładowana!"
  no-permission: "§cNie masz uprawnień do użycia tej komendy!"
```
  players-only: "Ta komenda może być użyta tylko przez graczy!"
  config-reloaded: "Konfiguracja została przeładowana!"
  no-permission: "§cNie masz uprawnień do użycia tej komendy!"
```

## Zmienne w komunikatach

- `{time}` - Czas ostrzeżenia w sekundach lub czas dostępności otchłani
- `{count}` - Liczba przedmiotów

## Wymagania

- Minecraft Server 1.16.5 lub nowszy
- Spigot lub Paper

## Jak to działa

1. Plugin uruchamia zadanie cykliczne co określony czas (domyślnie 5 minut)
2. Przed zebraniem przedmiotów wysyła ostrzeżenie na czacie
3. Po upływie czasu ostrzeżenia zbiera wszystkie przedmioty leżące na ziemi
4. **Jeśli zostały zebrane przedmioty, otchłań otwiera się automatycznie na ограniczony czas (domyślnie 30 sekund)**
5. **Gracze otrzymują powiadomienie o dostępności otchłani i mogą używać `/otchlan`**
6. **Po upływie czasu otchłań zamyka się automatycznie - gracze nie mogą już jej otworzyć do następnego zbierania**
7. Gracze mogą wyjąć dowolne przedmioty z otchłani, ale tylko gdy jest dostępna
8. Jeśli otchłań jest pełna, pozostałe przedmioty zostają na ziemi

## ⏰ System czasowy otchłani

- **Otchłań jest zamknięta** przez większość czasu
- **Otwiera się automatycznie** tylko po zebraniu przedmiotów ze świata
- **Pozostaje otwarta** przez konfigurowalny czas (domyślnie 30 sekund)
- **Gracze są powiadamiani** o otwarciu i zamknięciu otchłani
- **Po zamknięciu** gracze muszą czekać do następnego zbierania przedmiotów
4. Przedmioty są umieszczane we wspólnym magazynie (otchłani)
5. Gracze mogą otworzyć otchłań komendą `/otchlan` i wyjąć dowolne przedmioty
6. Jeśli otchłań jest pełna, pozostałe przedmioty zostają na ziemi

## Licencja

Ten projekt jest udostępniony na licencji MIT.

## Wsparcie

W przypadku problemów lub pytań, skontaktuj się z autorem lub utwórz issue w repozytorium projektu.
