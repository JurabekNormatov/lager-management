# Lagerverwaltung

A desktop-based warehouse management system built with Java Swing and MySQL.

![Main Menu](screenshots/01_hauptmenu.png)

## Features

- Kategorien — Produktkategorien verwalten (CRUD)
- Lieferanten — Lieferantendaten verwalten (CRUD)
- Produkte — Lagerprodukte mit Kategorie und Lieferant verwalten (CRUD)
- Lagerbewegungen — Ein- und Auslagerungen verfolgen
- Warnungen — Automatische Benachrichtigung bei Unterschreitung des Mindestbestands

## Tech Stack

| Technologie | Version |
|---|---|
| Java | 23 |
| Java Swing | built-in |
| MySQL | 9.2 |
| JDBC | built-in |
| Maven | 3.x |

## Screenshots

### Hauptmenu
![Hauptmenu](screenshots/01_hauptmenu.png)

### Kategorien
![Kategorien](screenshots/02_kategorien.png)

### Lieferanten
![Lieferanten](screenshots/03_lieferanten.png)

### Produkte
![Produkte](screenshots/04_produkte.png)

### Lagerbewegungen
![Lagerbewegungen](screenshots/05_lagerbewegungen.png)

### Warnungen
![Warnungen](screenshots/06_warnungen.png)

## Setup and Installation

### Prerequisites
- Java 23+
- MySQL 8+
- Maven 3+

### 1. Create the database
```sql
CREATE DATABASE lager_management;
```

### 2. Set environment variables
```bash
export DB_URL=jdbc:mysql://127.0.0.1:3306/lager_management
export DB_USERNAME=root
export DB_PASSWORD=your_password
```

### 3. Run the application
```bash
mvn exec:java -Dexec.mainClass="com.lager.ui.MainFrame"
```

## Author

Jurabek Normatov
Junior Java Backend Developer
Berlin, Deutschland
GitHub: https://github.com/JurabekNormatov
