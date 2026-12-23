# Assignment 2: Vehicle Management System

## A. Project Overview
This project demonstrates inheritance, abstraction, composition, and aggregation
in Java. It models a Vehicle hierarchy with an abstract superclass 'Vehicle'
and three subclasses: 'Car', 'Motorcycle', 'Truck'. A 'Driver' class is associated
with vehicles to show composition (each vehicle has a driver) and aggregation
(one driver can be associated with multiple vehicles).

## B. Class Hierarchy
- 'Vehicle' (abstract) — fields: 'brand', 'year', 'driver' (protected).
  Abstract methods: 'startEngine()', 'stopEngine()'. Concrete: 'displayInfo()'.
- 'Car extends Vehicle' — adds 'doors', 'fuelType'; overrides engine methods.
- 'Motorcycle extends Vehicle' — adds 'hasSidecar'; overrides engine methods.
- 'Truck extends Vehicle' — adds 'capacity', 'numAxles'; overrides engine methods.
- 'Driver' — fields: 'name', 'licenseNumber'; method 'displayDriverInfo()'.

Access modifiers: 'brand'/'year' are 'private' (encapsulation), 'driver' is
'protected' (accessible in subclasses), methods are 'public'.

## C. Instructions to Compile and Run
```bash
javac src/*.java -d out
java -cp out Main
```

## D. Screenshots
![Program output](docs/screenshots/output.png)

## E. Reflection
Inheritance simplified the design because common fields ('brand', 'year') and
behaviour ('displayInfo') live in 'Vehicle', and subclasses only add what is
specific. Method overriding let each subclass customize 'startEngine()' and
'stopEngine()' behaviour. The challenge was choosing between 'protected' and
default access — 'protected' allows subclass access while keeping fields hidden
from the outside. Composition/aggregation clarified how 'Driver' relates to
'Vehicle': each vehicle holds a driver reference, but the same driver can be
shared across multiple vehicles.