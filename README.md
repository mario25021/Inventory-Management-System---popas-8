# Inventory Management System

A console-based inventory management application written in Java. It lets you add, view, search, update, and delete products, and persist the inventory to a text file.

## Features

- Add products with full input validation (unique positive ID, non-empty name and category, non-negative quantity and price)
- Display all products in the inventory
- Search a product by ID
- Update a single field or all fields of a product
- Delete a product by ID
- Save the inventory to `Products.txt` (one product per line, fields separated by `;`)
- Robust input handling: invalid numbers, letters, empty strings, and values like `NaN`/`Infinity` are rejected with a re-prompt instead of crashing
- Accepts both `.` and `,` as decimal separator for prices (e.g. `19.99` or `19,99`)

## How to Run

Compile and run from the project root:

```bash
javac -d out src/*.java
java -cp out Main
```

Or simply open the project in IntelliJ IDEA and run the `main` method in `src/Main.java`.

## Project Structure

| File | Description |
|------|-------------|
| `src/Main.java` | Menu loop, user input handling, and input validation helpers |
| `src/Product.java` | Product entity (id, name, quantity, price, category) with getters/setters |
| `src/InventoryManager.java` | Inventory operations backed by an `ArrayList`, plus file persistence |

## Data Format

Products are saved to `Products.txt`, one per line:

```
id;name;quantity;price;category
```

Example:

```
1;Wireless Mouse;15;49.99;Electronics
2;Notebook A5;30;12.50;Stationery
```

## Notes

- The inventory always starts empty — there is no loading from file on startup.
- Changes are only persisted when you select **Save inventory**; exiting without saving loses all changes.
- `Products.txt` is a runtime data file and is excluded from version control via `.gitignore`.
