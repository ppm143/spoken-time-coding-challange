# Spoken Time Converter

This project converts digital time into **British spoken form**.

## Examples
- `12:00` → `noon`
- `00:00` → `midnight`
- `04:15` → `quarter past four`
- `07:30` → `half past seven`
- `23:45` → `quarter to twelve`

## Requirements
- Java 8+
- Maven 2+

## How to Run

```bash
# Compile
mvn clean install

# Run Main
mvn exec:java -Dexec.mainClass="com.example.spokentime.SpokenTimeApp"

# Run Tests
mvn test
```

## Project Structure
- `model` → Holds the `TimeInput` class
- `service/strategy` → Strategies for time conversion (Past, To, Exact hour)
- `factory` → Chooses correct strategy
- `util` → Utility for number-to-words conversion
- `SpokenTimeApp.java` → Main entry point

## Design Patterns Used
- **Factory Pattern**: To select conversion strategy
- **Strategy Pattern**: To handle different time conversion rules

---
