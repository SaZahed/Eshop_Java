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

| Verzeichnisse/Datei | Aufgabe und Inhalt                                                                                                                                                                                                                                                                               |
|---------------------|--------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| `valueobjects`      | Enthält Objekte, die innerhlab des EShops verwendet werden. Insgesamt sind es 10 Klassen, wobei jedes Objekt unterschiedliche Attributen und Eigenschaften besitzen. Zudem gibt es Veerbungsbeziehungen zwischen Items und BulkItems sowie bei User und den Unterklassen Customers und Employees |
| `exceptions`        | Enthält 6 selbstdefinierte Exceptions, die innerhalb der Anwendung verwendet werden, um bestimmte Fehler gezielt auszuläsen und zu behandeln.                                                                                                                                                    |
| `cui`               | Enthält die Klasse für die kommandozeilenbasierte Benutzeroberfläche -->  der Startpunkt der kommandozeilenbasierten E-Shop Anwendung.                                                                                                                                                           |
| `gui`               | Enthält die Klassen für die grafische Benutzeroberfläche (Graphical User Interface). Die grafischen Oberflächen für Kunden und Mitarbeiter sind in getrennten Bereichen (CustomerWindowActions & EmployeeWindowActions) organisiert.                                                             |
| `net`               | Enthält einen noch unvollständigen Ansatz zur Umsetzung der Netzwerkkommunikation und des Threadings.                                                                                                                                                                                                                                                             |
| `ModuleServer`      | Enthält die serverseitigen Bestandteile der Anwendung. Dazu gehören der Ordner Domain mit den Klassen der Geschäftslogik, der Ordner net mit dem Server-Einstiegspunkt sowie der Ordner Persistence mit den Klassen zur Speicherung und zum Laden der Daten.                                                                               |
| `e_.txt`            | 	Enthält die Textdateien, in denen die persistenten Daten der Anwendung gespeichert werden, beispielsweise Artikel, Kunden, Mitarbeiter und Logs.                                                                                                                                                                                                                                        |