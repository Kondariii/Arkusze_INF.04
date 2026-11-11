# Arkusze egzaminacyjne INF.04

Repozytorium z rozwiązaniami arkuszy egzaminacyjnych z kwalifikacji **INF.04 – Projektowanie, programowanie i testowanie aplikacji**. Każdy arkusz zawiera gotową aplikację wykonaną zgodnie z treścią zadania.

## Technologie

| Typ aplikacji | Technologia | Środowisko |
|---------------|-------------|------------|
| Konsolowa     | Java        | IntelliJ IDEA |
| Desktopowa    | Java        | IntelliJ IDEA |
| Mobilna       | Java        | Android Studio |
| Webowa        | React       | Visual Studio Code |

## Struktura repozytorium

```
.
├── desktopowe/    # aplikacje desktopowe (Java, IntelliJ)
├── mobilne/       # aplikacje mobilne (Java, Android Studio)
└── webowe/        # aplikacje webowe (React)
```

Każdy projekt znajduje się w osobnym folderze, nazwanym zgodnie z arkuszem.

## Wymagania

- **Java JDK** (zalecana wersja 17 lub nowsza)
- **IntelliJ IDEA** – aplikacje konsolowe i desktopowe
- **Android Studio** (wraz z emulatorem lub urządzeniem z Androidem) – aplikacje mobilne
- **Node.js** i **npm** – aplikacje webowe

## Uruchamianie

### Aplikacje konsolowe i desktopowe
1. Otwórz wybrany folder projektu w IntelliJ IDEA.
2. Poczekaj na zaindeksowanie projektu i wczytanie zależności.
3. Uruchom klasę `Main`.

### Aplikacje mobilne
1. Otwórz wybrany folder projektu w Android Studio.
2. Poczekaj na synchronizację Gradle.
3. Uruchom aplikację na emulatorze lub podłączonym urządzeniu.

### Aplikacje webowe
```bash
cd webowe/nazwa-projektu
npm install
npm start
```
Aplikacja będzie dostępna pod adresem `http://localhost:3000`.

## Cel repozytorium

Repozytorium służy jako materiał do nauki i powtórki przed egzaminem zawodowym INF.04. Rozwiązania mogą się różnić od oficjalnych kluczy odpowiedzi i nie muszą być jedynymi poprawnymi.

## Autor

Jakub / Kondariii – [GitHub]
