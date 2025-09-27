# Vending Machine 2.0 (LLD)

A clean, interview-ready low-level design (LLD) implementation of a simple vending machine in Java.

## Goals

- Simple, readable code suitable for SDE-1 interviews
- Encapsulation and single-responsibility across components
- Deterministic change-making with a greedy algorithm

## Functional Requirements (fulfilled)

- **Display inventory**: Preloaded catalog with codes and quantities (e.g., `A1` Coke 25).
- **Select item**: User selects via `itemCode` (e.g., "A1").
- **Check availability**: Validate item exists and has stock (`isAvailable`).
- **Accept payment**: Accepts a map of denomination strings to counts, e.g., `{ "10": 5 }`.
- **Validate funds**: Ensures inserted total ≥ item price (`isSufficientBalance`).
- **Dispense item**: Decrements inventory atomically on success.
- **Return change**: Calculates change using greedy algorithm over {100,50,20,10,5,2,1} and prints breakdown.
- **Restock inventory**: Increase quantity for existing items (`restock`).

## Non-Functional Assumptions

- Single-threaded, in-memory implementation (no persistence).
- Infinite change supply (focus on algorithm/design, not coin inventory).
- Integer currency units only.

## Project Structure

```
src/main/java/self/sd/vendingmachine2/
  Application.java            # Console demo
  VendingMachineService.java  # Core workflow
  Inventory.java              # Stock management (singleton)
  CashBox.java                # Change calculation (singleton)
  Item.java                   # Product model (Lombok)
  Denomination.java           # Supported currency values
```

## Build & Run

Requirements: JDK 21+, Gradle (wrapper provided)

```bash
./gradlew clean build
./gradlew test
```

Run the console demo (two options):

```bash
# Option A: Compile and run with javac/java
mkdir -p build/run && javac -d build/run $(find src/main/java -name "*.java") && \
  java -cp build/run self.sd.vendingmachine2.Application

# Option B: From IDE, run Application.main
```

## Design Overview

- **VendingMachineService**: Orchestrates operations: availability, balance check, transaction.
- **Inventory**: In-memory map of `itemCode -> Item`. Methods to `restock`, `decrementOne`, and `getItem`. Returns unmodifiable view to avoid external mutation.
- **CashBox**: Returns change via greedy strategy over fixed denominations (100,50,20,10,5,2,1). For simplicity, assumes infinite coins.
- **Item**: Simple data class with Lombok `@Data` for getters/setters, private fields for encapsulation.

## Key Assumptions

- Currency is integer-based units; denominations are {1,2,5,10,20,50,100}.
- No persistence or concurrency; all state is in-memory and single-threaded.
- Change supply is infinite; focus is on algorithmic correctness, not coin inventory.
- Input to the machine is a map of denomination strings (e.g., "10") to counts.

## Example Flow

```java
VendingMachineService svc = new VendingMachineService();
Map<String, Integer> inserted = Map.of("10", 5); // 50
String code = "A1"; // Coke: 25
if (svc.isAvailable(code) && svc.isSufficientBalance(code, inserted)) {
  svc.makeTransaction(code, inserted); // dispenses item and returns change
}
```

## Testing

Tests cover:

- Greedy change calculation for `CashBox`
- Restock and decrement operations in `Inventory`

## Improvements to Discuss (if asked)

- Track coin inventory and detect when exact change cannot be made
- Introduce `State` pattern for machine states (Idle, Accepting, Dispensing)
- Replace console `System.out` with a result object or logger
- Strategy for change-making to swap greedy/dp depending on denominations
- Persistence layer (DB or file) and concurrency control

## Example Output

For 5×10 (=50) inserted, selecting `A1` (price 25):

```
Please collect your change: 25
Change returned: {HUNDRED=0, FIFTY=0, TWENTY=1, TEN=0, FIVE=1, TWO=0, ONE=0}
Please collect your item A1(Coke)
```
