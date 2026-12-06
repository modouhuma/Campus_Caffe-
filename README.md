# Campus Café Order System

A lightweight Java console application that simulates taking drink orders at a campus café, calculating size-based pricing in GMD (Gambian Dalasi), applying day-of-week discounts, and printing a formatted receipt.

## Features

- **Drink & Size Enums:** Uses `Drink` (`ATTAYA`, `TEA`, `JUICE`, `COFFEE`) with custom display names and base prices in GMD, paired with `Size` (`SMALL`, `MEDIUM`, `LARGE`) multipliers (`1.0x`, `1.5x`, `2.0x`).
- **Order & Item Modeling:** Separates line-item calculations (`OrderItem`) from order totals (`Order`).
- **Menu Display & Input Parsing:** Dynamically prints the menu using `Drink.values()` and parses case-insensitive user input with `Enum.valueOf(...)`.
- **Error Handling:** Catches `IllegalArgumentException` to handle invalid drink names, sizes, or quantities cleanly without crashing.
- **Day-Based Discounts:** Uses `java.time.DayOfWeek` and a `switch` statement to automatically apply a 10%  Monday and Tuesday discount on the final receipt.

## Getting Started

### Prerequisites
- Java Development Kit (JDK) 17 or higher

### Compile and Run
```bash
javac CampusCafeApp.java
java CampusCafeApp
