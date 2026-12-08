# 🦁 Creating a Zoo — Java OOP Project

**English** · [Deutsch](README.de.md)

A console-based Java application that models a zoo using core Object-Oriented Programming principles: inheritance, interfaces, method overriding, and encapsulation.

---

## 📋 Project Overview

This project demonstrates how to design a class hierarchy for a zoo management system. Users interact with a menu-driven interface to select an animal, set its properties, display its details, and trigger its behaviours (eating and movement).

---

## 🏗️ Class & Interface Structure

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

## 🐾 Animals

### Tiger
| Property | Type |
|---|---|
| numberOfStripes | int |
| speed | int |
| soundLevelOfRoar | int |

- Walks on land → implements `Walk`
- Eats meat → overrides `eatingFood()` and implements `eatingCompleted()`

### Dolphin
| Property | Type |
|---|---|
| color | String |
| swimmingSpeed | int |

- Swims in water → implements `Swim`
- Eats fish → overrides `eatingFood()` and implements `eatingCompleted()`

### Penguin
| Property | Type |
|---|---|
| isSwimming | boolean |
| walkSpeed | int |
| swimSpeed | int |

- Can both walk and swim → implements `Walk` and `Swim`
- The `isSwimming` flag determines which movement method is called at runtime
- Eats fish → overrides `eatingFood()` and implements `eatingCompleted()`

---

## 🖥️ Menu System

On launch, the user is presented with the **Zoo Animal Choice Menu**:

```
******* ZOO ANIMAL choice menu ******
1. Tiger
2. Dolphin
3. Penguin
Enter choice of animal:
```

After selecting an animal, the **Animal Details Menu** appears:

```
******* ANIMAL details menu for: Tiger ******
1. Set properties
2. Display properties
3. Display movement
4. Display eating
Enter choice (1-4):
```

The user can continue interacting with the selected animal or return to the main menu.

---

## 📁 File Structure

```
├── Animal.java       # Abstract base class with shared properties
├── Tiger.java        # Land animal — walks and eats
├── Dolphin.java      # Water animal — swims and eats
├── Penguin.java      # Dual animal — walks, swims, and eats
├── Eat.java          # Interface: eatingFood(), eatingCompleted()
├── Walk.java         # Interface: walking()
├── Swim.java         # Interface: swimming()
└── Main.java         # Entry point with menu system
```

---

## ▶️ How to Run

1. Clone or download the project files.
2. Open the project in **IntelliJ IDEA** (or any Java IDE).
3. Compile all `.java` files.
4. Run `Main.java`.
5. Follow the on-screen menu prompts.

**Requirements:** Java 8 or higher.

---

## 💡 Key OOP Concepts Demonstrated

- **Inheritance** — `Tiger`, `Dolphin`, and `Penguin` all extend the abstract `Animal` class, reusing shared properties (`name`, `age`, `weight`, `height`) and behaviour.
- **Interfaces** — `Eat`, `Walk`, and `Swim` define contracts that animal classes implement, allowing flexible and consistent behaviour across different types.
- **Method Overriding** — Each animal provides its own implementation of `eatingFood()`, `walking()`, and/or `swimming()` to reflect realistic behaviour.
- **Encapsulation** — All properties are declared `private` and accessed via `public` getters and setters.
- **Polymorphism** — The `animalDetailsManipulationMenu()` method accepts an `Animal` reference, working with any subclass at runtime.
