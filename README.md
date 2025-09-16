# Masterarbeit
Dieses Repository enthält Dateien, die im Rahmen der Masterarbeit zum Thema "GraalVM" im Sommersemester 2025 an der Fernuniversität Hagen entstanden sind. Es wurden drei Anwendungen mit gleichem Funktionsumfang entwickelt, die zum Vergleich der Java-Frameworks Quarkus, Spring Boot und Micronaut dienen. Diese können mit GraalVM 24 sowohl zu einer JAR-Datei als auch zu einem nativen Programm mittels `native-image` kompiliert werden.

## Ordner
Die Ordner enthalten folgende Inhalte:
- `applications` enthält den Sourcecode der drei Anwendungen
- `database` enthält die Dockerkonfiguration zum Start einer MariaDB
- `measurement` enthält die k6-Konfigurationen und die Messergebnisse