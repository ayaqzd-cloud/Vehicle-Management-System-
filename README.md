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

<img width="1560" height="741" alt="Program output" src="docs/screenshots/output.png" />


## E. Reflection

Inheritance simplified the project because shared fields (`brand`, `year`), constructor chaining with `super`, and base output lived in `Vehicle` instead of being repeated in `Car`, `Motorcycle`, and `Truck`. Method overriding let each subclass customize `startEngine()`, `stopEngine()`, and `displayInfo()` while still working uniformly inside a single `Vehicle[]` array.

The main challenge was keeping `protected` and default (package-private) access clear when splitting classes across files and linking `Vehicle` with `Driver`. Adding `null` checks before printing driver info prevented crashes when a vehicle had no driver assigned.

