# Vehicle Management System (Assignment 2)

Student: Ayana Duisenbiyeva  
Group: ST-2607

## A. Project Overview

This is a Java project for Assignment 2 that implements a Vehicle Management System to demonstrate OOP principles: abstraction, inheritance, method overriding, composition, and aggregation.

- **Abstraction:** `Vehicle` is an abstract class with abstract methods `startEngine()` and `stopEngine()`.
- **Inheritance:** `Car`, `Motorcycle`, and `Truck` extend `Vehicle` and reuse shared fields and constructors via `super`.
- **Composition & Aggregation:** Each `Vehicle` has a `Driver`, and one driver can be assigned to multiple vehicles.

## B. Class Hierarchy

- `Vehicle` (abstract class): stores `brand`, `year` (`protected`), and `driver` (default access). Includes `displayInfo()`, `startEngine()`, `stopEngine()`, `setDriver()`, and `displayDriver()`.
- `Car`: adds `doors` and `fuelType` (`private`). Overrides `startEngine()`, `stopEngine()`, and `displayInfo()`.
- `Motorcycle`: adds `hasSidecar` (`private`). Overrides `startEngine()`, `stopEngine()`, and `displayInfo()`.
- `Truck`: adds `capacity` and `numAxles` (`private`). Overrides `startEngine()`, `stopEngine()`, and `displayInfo()`.
- `Driver`: stores `name`, `licenseNumber` (`private`), and a list of assigned vehicles. Includes `addVehicle()` and `displayDriverInfo()`.

### Access Modifiers
- `private` is used for subclass-specific fields and `Driver` fields to keep encapsulation.
- `protected` is used for `brand` and `year` in `Vehicle` so subclasses can access them directly.
- Default (no modifier) is used for `driver` in `Vehicle` as required by the assignment.

## C. How to Compile and Run

cd src
javac *.java
java Main

## D. Screenshots

<img width="1562" height="738" alt="image" src="https://github.com/user-attachments/assets/494a7b5c-50d2-4694-bbcb-cd988ac8e266" />


## E. Reflection

Inheritance simplified the project because shared state and behavior (`brand`, `year`, constructor chaining with `super`, and base info printing) lived in one abstract `Vehicle` class instead of being duplicated across `Car`, `Motorcycle`, and `Truck`. Method overriding allowed each subclass to customize `startEngine()`, `stopEngine()`, and `displayInfo()` while still handling all objects uniformly inside a single `Vehicle[]` array.

The main challenge was keeping track of `protected` and default (package-private) access modifiers when splitting classes across files and linking `Vehicle` with `Driver`. Adding explicit `null` checks before printing driver info prevented crashes when no driver was assigned.
