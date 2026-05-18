# Zufallsgenerator_Zahlen
LBS Eibiswald Gmeinbauer ITL2 Zufallsgenerator


#Zufallsgenerator

## Beschreibung

Dieses Java-Programm ist ein einfaches Zahlenratespiel.  
Das Programm erzeugt mithilfe eines Zufallsgenerators eine Zahl zwischen **1 und 100**. Der Spieler muss diese Zahl erraten.

Nach jeder Eingabe gibt das Programm einen Hinweis aus:

- Ist die eingegebene Zahl zu klein, erscheint:  
  `Die gesuchte Zahl ist größer.`

- Ist die eingegebene Zahl zu groß, erscheint:  
  `Die gesuchte Zahl ist kleiner.`

- Wird die richtige Zahl eingegeben, beendet das Programm das Spiel und zeigt die Anzahl der benötigten Versuche an.

## Verwendete Java-Klassen

Das Programm verwendet folgende Java-Klassen:

```java
import java.util.Random;
import java.util.Scanner;
