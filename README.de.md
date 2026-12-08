# 🦁 Ein Zoo in Java – OOP-Projekt

[English](README.md) · **Deutsch**

Eine Java-Konsolenanwendung, die einen Zoo mit den Grundprinzipien der objektorientierten Programmierung abbildet: Vererbung, Interfaces, Überschreiben von Methoden und Kapselung.

---

## 📋 Überblick

Das Projekt zeigt, wie man eine Klassenhierarchie für eine Zooverwaltung entwirft. Über ein Menü wählt man ein Tier aus, setzt seine Eigenschaften, zeigt seine Details an und löst sein Verhalten aus (Fressen und Fortbewegung).

---

## 🏗️ Klassen und Interfaces

```
Animal (abstract)
├── implements Eat
├── Tiger
│   ├── extends Animal
│   └── implements Eat, Walk
├── Dolphin
│   ├── extends Animal
│   └── implements Eat, Swim
└── Penguin
    ├── extends Animal
    └── implements Eat, Walk, Swim

Interfaces
├── Eat       → eatingFood(), eatingCompleted()
├── Walk      → walking()
└── Swim      → swimming()
```

---

## 🐾 Die Tiere

### Tiger
| Eigenschaft | Typ |
|---|---|
| numberOfStripes | int |
| speed | int |
| soundLevelOfRoar | int |

- Läuft an Land → implementiert `Walk`
- Frisst Fleisch → überschreibt `eatingFood()` und implementiert `eatingCompleted()`

### Delfin (Dolphin)
| Eigenschaft | Typ |
|---|---|
| color | String |
| swimmingSpeed | int |

- Schwimmt im Wasser → implementiert `Swim`
- Frisst Fisch → überschreibt `eatingFood()` und implementiert `eatingCompleted()`

### Pinguin (Penguin)
| Eigenschaft | Typ |
|---|---|
| isSwimming | boolean |
| walkSpeed | int |
| swimSpeed | int |

- Kann laufen und schwimmen → implementiert `Walk` und `Swim`
- Das Flag `isSwimming` entscheidet zur Laufzeit, welche Fortbewegungsmethode aufgerufen wird
- Frisst Fisch → überschreibt `eatingFood()` und implementiert `eatingCompleted()`

---

## 🖥️ Menü

Nach dem Start erscheint das **Menü zur Tierauswahl**:

```
******* ZOO ANIMAL choice menu ******
1. Tiger
2. Dolphin
3. Penguin
Enter choice of animal:
```

Nach der Auswahl folgt das **Menü mit den Tierdetails**:

```
******* ANIMAL details menu for: Tiger ******
1. Set properties
2. Display properties
3. Display movement
4. Display eating
Enter choice (1-4):
```

Man kann mit dem gewählten Tier weiterarbeiten oder zurück ins Hauptmenü wechseln.

---

## 📁 Dateien

```
├── Animal.java       # Abstrakte Basisklasse mit gemeinsamen Eigenschaften
├── Tiger.java        # Landtier: läuft und frisst
├── Dolphin.java      # Wassertier: schwimmt und frisst
├── Penguin.java      # Beides: läuft, schwimmt und frisst
├── Eat.java          # Interface: eatingFood(), eatingCompleted()
├── Walk.java         # Interface: walking()
├── Swim.java         # Interface: swimming()
└── Main.java         # Einstiegspunkt mit Menü
```

---

## ▶️ Ausführen

1. Projekt klonen oder die Dateien herunterladen.
2. In **IntelliJ IDEA** (oder einer anderen Java-IDE) öffnen.
3. Alle `.java`-Dateien kompilieren.
4. `Main.java` starten.
5. Den Anweisungen im Menü folgen.

**Voraussetzung:** Java 8 oder neuer.

---

## 💡 Gezeigte OOP-Konzepte

- **Vererbung:** `Tiger`, `Dolphin` und `Penguin` erben von der abstrakten Klasse `Animal` und nutzen deren gemeinsame Eigenschaften (`name`, `age`, `weight`, `height`) und Verhalten.
- **Interfaces:** `Eat`, `Walk` und `Swim` legen Verträge fest, die die Tierklassen umsetzen. So verhalten sich unterschiedliche Tiere flexibel und trotzdem einheitlich.
- **Überschreiben von Methoden:** Jedes Tier hat seine eigene Umsetzung von `eatingFood()`, `walking()` und/oder `swimming()`, passend zu seinem echten Verhalten.
- **Kapselung:** Alle Eigenschaften sind `private` und nur über `public`-Getter und -Setter erreichbar.
- **Polymorphie:** Die Methode `animalDetailsManipulationMenu()` nimmt eine `Animal`-Referenz entgegen und funktioniert zur Laufzeit mit jeder Unterklasse.
