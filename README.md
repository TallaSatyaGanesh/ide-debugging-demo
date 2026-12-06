# IntelliJ IDEA Debugging Demo (`ide-debugging-demo`)

A hands-on Java Maven project built to practice core and advanced debugging workflows in **IntelliJ IDEA**.

## Project Structure

- `src/main/java/org/example/Main.java` — Entry point running a loop of sample orders and triggering an intentional `ArithmeticException` to test exception breakpoints.
- `src/main/java/org/example/OrderProcessor.java` — Business logic for calculating subtotals, applying VIP discounts, tracking `totalRevenue`, and demonstrating risky division.
- `pom.xml` — Maven project configuration.

## Debugging Concepts Covered

1. **Line & Conditional Breakpoints** — Pausing execution only when specific conditions (e.g., `i == 4`) evaluate to true.
2. **Log / Tracepoints** — Printing runtime variable states to the console without suspending execution.
3. **Method Breakpoints** — Automatically halting execution upon entering or exiting `applyVipDiscount()`.
4. **Field Watchpoints** — Tracking read/write modifications on `totalRevenue` in real time.
5. **Exception Breakpoints** — Catching `ArithmeticException` at the exact line of origin before the application crashes.
6. **Execution Controls** — Navigating code with **Step Over (`F8`)**, **Step Into (`F7`)**, and **Step Out (`Shift + F8`)**.

## How to Run

1. Open the project folder in **IntelliJ IDEA**.
2. Open `src/main/java/org/example/Main.java`.
3. Click the green **Run** (`▶`) or **Debug** (`🐞`) button next to the `main` method.
