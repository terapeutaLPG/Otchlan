# Przykładowe konfiguracje dla różnych scenariuszy

## Konfiguracja dla małego serwera (szybkie zbieranie)

```yaml
# Krótki interval - przedmioty zbierane co 2 minuty
collection-interval: 120

# Krótkie ostrzeżenie - 5 sekund
warning-time: 5

# Brak ograniczeń wiekowych
min-age: 0

# Wszystkie światy
enabled-worlds: []

# Podstawowe wykluczenia
excluded-items:
  - BEDROCK
  - BARRIER
```

## Konfiguracja dla dużego serwera (wydajność)

```yaml
# Długi interval - przedmioty zbierane co 10 minut
collection-interval: 600

# Dłuższe ostrzeżenie - 30 sekund
warning-time: 30

# Przedmioty muszą leżeć minimum 60 sekund
min-age: 60

# Tylko określone światy
enabled-worlds:
  - world
  - world_nether

# Więcej wykluczeń dla wydajności
excluded-items:
  - BEDROCK
  - BARRIER
  - SPAWNER
  - END_PORTAL_FRAME
```

## Konfiguracja dla serwera survival (zachowawcza)

```yaml
# Standardowy interval - 5 minut
collection-interval: 300

# Długie ostrzeżenie - gracze mają czas zareagować
warning-time: 60

# Przedmioty muszą leżeć minimum 5 minut
min-age: 300

# Wszystkie światy
enabled-worlds: []

# Wykluczenie rzadkich/ważnych przedmiotów
excluded-items:
  - BEDROCK
  - BARRIER
  - DRAGON_EGG
  - BEACON
  - NETHERITE_INGOT
  - NETHERITE_SCRAP
```

## Konfiguracja dla serwera PvP (szybkie czyszczenie)

```yaml
# Bardzo szybki interval - co minutę
collection-interval: 60

# Bardzo krótkie ostrzeżenie
warning-time: 3

# Brak ograniczeń wiekowych
min-age: 0

# Tylko świat główny
enabled-worlds:
  - world

# Minimalne wykluczenia
excluded-items:
  - BEDROCK
  - BARRIER
```

## Konfiguracja z wyłączonym auto-czyszczeniem

```yaml
collection-interval: 300
warning-time: 10

# Wyłączone automatyczne czyszczenie - otchłań nigdy nie zostanie automatycznie wyczyszczona
auto-cleanup: false

settings:
  # Większa otchłań dla przechowywania więcej przedmiotów
  max-items: 54

  enabled-worlds: []
  excluded-items:
    - BEDROCK
    - BARRIER
  min-age: 0
```
