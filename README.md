# Vehicle Management System (Assignment 2)

Student: [Your Name]  
Group: ST-2607

## A. Project Overview

This is a simple Java project for Assignment 2 that implements a Vehicle Management System. It shows how to use abstract classes, inheritance, method overriding, composition, and aggregation.

- **Abstraction:** `Vehicle` is an abstract class with abstract methods `startEngine()` and `stopEngine()`.
- **Inheritance:** `Car`, `Motorcycle`, and `Truck` extend `Vehicle`.
- **Composition & Aggregation:** Each vehicle has a `Driver`, and one driver (`Alex`) is assigned to both the car and the truck.

## B. Class Hierarchy

- `Vehicle` (abstract class): stores `brand`, `year` (`protected`), and `driver` (default access). Has `displayInfo()`, `startEngine()`, `stopEngine()`.
- `Car`: adds `doors` and `fuelType` (`private`). Overrides `startEngine()`, `stopEngine()`, and `displayInfo()`.
- `Motorcycle`: adds `hasSidecar` (`private`). Overrides `startEngine()`, `stopEngine()`, and `displayInfo()`.
- `Truck`: adds `capacity` and `numAxles` (`private`). Overrides `startEngine()`, `stopEngine()`, and `displayInfo()`.
- `Driver`: stores `name` and `licenseNumber` (`private`). Has `displayDriverInfo()`.

### Access Modifiers
- `private` is used for specific fields in subclasses and `Driver`.
- `protected` is used for `brand` and `year` in `Vehicle` so subclasses can use them directly.
- Default (no modifier) is used for the `driver` field in `Vehicle`.

## C. How to Compile and Run

```bash
cd src
javac *.java
java Main

## D. Screenshots

<img width="1560" height="741" alt="image" src="https://github.com/user-attachments/assets/36b3a826-d199-477e-b1e0-d284231f0731" />

## E. Reflection

## E. Reflection

Inheritance made the design much cleaner because common state and behavior (`brand`, `year`, constructor chaining with `super`, and basic info printing) lived in one abstract `Vehicle` class instead of being copied across `Car`, `Motorcycle`, and `Truck`. Method overriding then let each subclass customize `startEngine()`, `stopEngine()`, and `displayInfo()` with vehicle-specific details while still letting `Main` treat all of them uniformly inside a single `Vehicle[]` loop.

The main challenge was keeping track of `protected` and default (package-private) access modifiers when splitting classes into separate files and wiring up the `Driver` association. It was easy to mix up where a field is visible—especially with bidirectional links between `Vehicle` and `Driver`—so I leaned on explicit `null` checks and encapsulation habits to avoid `NullPointerException`s and accidental state bugs.

