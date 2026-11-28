# E-Shop Anwenundung in Java

## Projektziel 
Im Rahmen des Moduls *Programmieren 2* haben wir innerhalb einer Gruppe bestehend aus 3 Mitgliedern die Aufgabe bekommen eine "Einkaufsanwendung" in Java zu entwickeln.
Die Anwendung besteht aus einer kommandozeilenbasierten Benutzeroberfläche (CUI) und einer grafischen Benutzeroberfläche (GUI).
Während der Entwicklung wurden unterschiedliche Programmierkonzepte angewandt; im Fokus stand die objektorientierte Programmierung.

# Verwendete Technologien 
## Java 
Java wurde als Programmiersprache vorgegeben, da wir bereits im ersten Semester Java als Einstiegssprache kennengelernt haben.
## Java Swing 
Für die Umsetzung der grafischen Benutzeroberfläche wurde Java Swing verwendet.
# Was macht das Projekt?
Die Anwendung ermöglicht es Nutzern, als Kunde oder Mitarbeiter mit dem E-Shop zu interagieren. Dabei wird zwischen zwei Benutzertypen unterschieden, die jeweils über eigene Login- und Funktionsbereiche verfügen.

Kunden können sich über das Startmenü registrieren und anschließend anmelden. Die Registrierung neuer Mitarbeiter ist hingegen nur möglich, wenn bereits ein Mitarbeiter angemeldet ist. Dadurch wird verhindert, dass sich beliebige Nutzer eigenständig als Mitarbeiter registrieren können.

Nach erfolgreichem Login wird der Benutzer abhängig von seinem Benutzertyp zum entsprechenden Menü weitergeleitet. Dort stehen ihm unterschiedliche Funktionen zur Verfügung.

# Menüoptionen
## Startmenü
Das Startmenü bietet die Möglichkeit sich, als Kunde zu registrieren, sich einzuloggen oder sich die Artikel aus dem E-Shop anzeigen zu lassen.

## Kundenmenü
Der Kunde hat folgende Möglichkeiten in dem Kundenmenü:
* Logout
* Warenkorb ansehen
* Artikel zum Warenkorb hinzufügen
* Artikel aus dem Warenkorb entnehmen 
* Warenkorb leeren
* Checkout
* Artikel ausgeben (Einsicht zu den Artikeln im E-Shop)

## Mitarbeitermenü
Mitarbeiter haben folgende Möglichkeiten in dem Mitarbeitermenü:
* Logout
* Mitarbeiter registrieren (nur nach Login eines Mitarbeiters möglich)
* Artikel ausgeben (Einsicht zu den Artikeln im E-Shop)
* Neue Artikel anlegen
* Artikelbestand erhöhen/verringern
* Log für Artikel einsehen


# Wie man das Projekt aufsetzt 
Entweder über die CUI Klasse starten oder der GUI Klasse.
* CUI: hierfür wie folgt bis zur CUI Klasse navigieren ModuleClient > cui > CUI Klasse
Rechtsklick auf die CUI Klasse und run:
![img.png](img.png)

Es sollte sich dann das Terminal öffnen:

![img_3.png](img_3.png)

* GUI: hierfür wie folgt bis zur GUI Klasse navigieren ModuleClient > gui > GUI Klasse
Rechtsklick auf die GUI Klasse und run:
![img_1.png](img_1.png)

Es sollte ich dann das GUI Fenster öffnen:
![img_2.png](img_2.png)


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
| `net`               | Enthält einen noch unvollständigen Ansatz zur Umsetzung der Netzwerkkommunikation und des Threadings.                                                                                                                                                                                            |
| `ModuleServer`      | Enthält die serverseitigen Bestandteile der Anwendung. Dazu gehören der Ordner Domain mit den Klassen der Geschäftslogik, der Ordner net mit dem Server-Einstiegspunkt sowie der Ordner Persistence mit den Klassen zur Speicherung und zum Laden der Daten.                                     |
| `e_*.txt`           | 	Enthält die Textdateien, in denen die persistenten Daten der Anwendung gespeichert werden, beispielsweise Artikel, Kunden, Mitarbeiter und Logs.                                                                                                                                                |

# Hinweis zur Netzwerkkommunikation und zum Threading
Im Rahmen der Entwicklung wurde ein erster Ansatz zur Umsetzung der Netzwerkkommunikation und des Threadings erarbeitet.
Dieser Ansatz wurde jedoch nicht vollständig implementiert und im weiteren Projektverlauf nicht weiterverfolgt. 
Die Anwendung funktioniert daher unabhängig von dieser Netzwerkkomponente.