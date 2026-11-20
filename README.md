Repo/Version, die ich unziped habe und für Github vorbereite

# Verwendete Technologien 
## Java 
Im Rahmen des Moduls "Programmieren 2" ist das "Eshop-Projket" entstanden. Unsere Aufgabe war es eine Andwendung für ein E Shop zu erstellen.
Hierfür wurden verschiedene Konzepte angewandt; im Fokus stand die Objekt Orientierte Programmierung. 
## Java Swing 
Das Projekt besteht aus einer CUI und GUI Anwendung. 
Somit wurde mit Java Swing gearbeitet.
# Was macht das Projekt?

# Wie man das Projekt aufsetzt 
Entweder über die CUI Klasse starten oder der GUI Klasse.

## Projektstruktur

```text
SOSe24_Prog2_Gruppe5-main/
│
├── ModuleCommon/
│   ├──src
│        ├──exceptions
│        └──valueobjects
├── ModuleClient/
│   ├──src
│        ├──cui
│        ├──gui     
│        └──net
├── ModuleServer/
│   ├──src
│        ├──domain
│        ├──net     
│        └──persistence
├── e_bulkItems.txt
├── e_customers.txt
├── e_employees.txt
├── e_items.txt
├── e_logs.txt
└── README.md
```
**Beschreibung der Klassen:**

| Verzeichnisse  | Aufgabe                                                                                                                                                                                         |
|----------------|-------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| `valueobjects` | Sind die Objekte, die wir im Eshop haben und verwenden. Jedes Objekt hat unterschiedliche Attributen und es hersscht eine Vererbung Items und BulkItems sowie User und Customers und Employees. |
| `Exceptions`   | Selbstdefinierte Exceptions die innerhalb der Anwendung geworfen und verarbeitet werden.                                                                                                        |
| `CUI`          | Der Startpunkt der kommandozeilenbasierten E-Shop Anwendung                                                                                                                                     |
| `GUI`          | Von hier aus wird die grafische Anwendung gestartet und aufgebaut.                                                                                                                              |
| `Net`          | Nur ein Ansatz für Threading                                                                                                                                                                    |
| `ModuleServer` | Auch für threading hier aber nicht weiter implementiert.                                                                                                                                        |