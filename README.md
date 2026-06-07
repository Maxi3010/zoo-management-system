# Zoo Management System

A console-based Java OOP project that models zoo animals with inheritance, interfaces, method overriding, and encapsulation. Users interact with a menu-driven program to choose an animal, set its properties, display details, and trigger movement or eating behavior.

## Project Status

This is a Java learning project focused on object-oriented programming fundamentals. It is best presented as a coursework/practice project rather than a production application.

## Class and Interface Structure

```text
Animal (abstract)
|-- Tiger extends Animal, implements Eat and Walk
|-- Dolphin extends Animal, implements Eat and Swim
`-- Penguin extends Animal, implements Eat, Walk, and Swim

Interfaces
|-- Eat: eatingFood(), eatingCompleted()
|-- Walk: walking()
`-- Swim: swimming()
```

## Animals

### Tiger

- Properties: `numberOfStripes`, `speed`, `soundLevelOfRoar`
- Walks on land through the `Walk` interface
- Eats meat through overridden eating behavior

### Dolphin

- Properties: `color`, `swimmingSpeed`
- Swims through the `Swim` interface
- Eats fish through overridden eating behavior

### Penguin

- Properties: `isSwimming`, `walkSpeed`, `swimSpeed`
- Can walk and swim
- Uses `isSwimming` to choose movement behavior at runtime
- Eats fish through overridden eating behavior

## Menu System

On launch, the program displays a zoo animal choice menu:

```text
******* ZOO ANIMAL choice menu ******
1. Tiger
2. Dolphin
3. Penguin
Enter choice of animal:
```

After selecting an animal, the details menu allows the user to set properties, display properties, show movement, or show eating behavior.

## Project Structure

```text
.
|-- src/
|   |-- Animal.java
|   |-- Tiger.java
|   |-- Dolphin.java
|   |-- Penguin.java
|   |-- Eat.java
|   |-- Walk.java
|   |-- Swim.java
|   `-- Main.java
`-- README.md
```

## How to Run

Using a Java IDE:

1. Open the project folder.
2. Compile all files in `src/`.
3. Run `Main.java`.
4. Follow the terminal prompts.

Using the command line:

```bash
cd zoo-management-system
javac src/*.java
java -cp src Main
```

Requirements: Java 8 or higher.

## OOP Concepts Demonstrated

- Inheritance through animal subclasses
- Interfaces for eating, walking, and swimming behavior
- Method overriding for animal-specific behavior
- Encapsulation with private fields and getters/setters
- Polymorphism through methods that operate on `Animal` references

## License

No license file has been added yet.
