# Validierung der HTML-Seiten (Aufgabe 22)

- **Ergebnis:** Alle sechs Seiten sind gültiges HTML. Der Prüfer meldet für jede: „Document checking completed. No errors or warnings to show.“
- **Womit:** Nu Html Checker 26.12.17 (`vnu.jar`, Release vom 17.12.2026 aus [validator/validator](https://github.com/validator/validator)). Das ist die Software, die auch hinter `validator.w3.org/nu` läuft.
- **Warum lokal:** Die Aufgabenfolie nennt `validator.w3.org`. Der Dienst antwortete am 22.12.2026 gegen 05:35 Uhr mit „503 Service Unavailable“, die Ausweichadresse `validator.nu` mit 502. Deshalb wurde derselbe Prüfer mit KI-Unterstützung lokal ausgeführt, einmal auf der Kommandozeile und einmal über seine Weboberfläche für die Screenshots.
- **Geprüfter Stand:** der Server mit den Beispieldaten und einer über das Formular hochgeladenen `data/course.json`, am 22.12.2026.

| Seite | Adresse | Ergebnis | Screenshot |
|---|---|---|---|
| Kursübersicht | `/` | keine Fehler, keine Warnungen | [01-kurse.png](01-kurse.png) |
| Kurs-Detailseite | `/courses/1` | keine Fehler, keine Warnungen | [02-kurs-detail.png](02-kurs-detail.png) |
| Formular *New course* | `/courses/new` | keine Fehler, keine Warnungen | [03-neuer-kurs.png](03-neuer-kurs.png) |
| Programme | `/programs` | keine Fehler, keine Warnungen | [04-programme.png](04-programme.png) |
| Formular *New program* | `/programs/new` | keine Fehler, keine Warnungen | [05-neues-programm.png](05-neues-programm.png) |
| Fehlerseite 404 | `/courses/99` | keine Fehler, keine Warnungen | [06-nicht-gefunden.png](06-nicht-gefunden.png) |

## Nachmachen

Bei laufendem Server (`./mill run`) eine Seite speichern und prüfen:

```bash
curl -s localhost:8080/programs > programs.html
java -jar vnu.jar --verbose programs.html
```

Ohne Ausgabe außer dem Dateinamen ist die Seite fehlerfrei. Sobald `validator.w3.org` wieder erreichbar ist, geht es auch dort: Seitenquelltext kopieren und unter „Validate by Direct Input“ einfügen.

## Screenshots

![Kursübersicht](01-kurse.png)

![Kurs-Detailseite](02-kurs-detail.png)

![Formular New course](03-neuer-kurs.png)

![Programme](04-programme.png)

![Formular New program](05-neues-programm.png)

![Fehlerseite 404](06-nicht-gefunden.png)
