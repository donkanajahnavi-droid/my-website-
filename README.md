# Online Shopping Cart Management System

A console-based Java application that demonstrates basic shopping cart operations using the **Java Collection Framework**.

## Project overview

The application lets a customer:
- View a sample product catalogue.
- Add products to a shopping cart.
- Increase or change an item's quantity.
- Remove an item from the cart.
- View line totals and the grand total.
- Display an order summary at checkout.

This is an educational, in-memory project. It does not include a database, user login, web interface, inventory synchronisation, or online payment processing.

## Technologies

- Java 17 (JDK 17)
- `ArrayList` for shopping cart items
- `HashMap` for product lookup by product ID
- Git and GitHub for version control

## Repository structure

```text
online-shopping-cart/
├── src/
│   ├── Main.java
│   ├── Product.java
│   ├── CartItem.java
│   └── ShoppingCart.java
├── .gitignore
└── README.md
```

## Requirements

Install JDK 17 or later. Confirm Java and the Java compiler are available:

```bash
java -version
javac -version
```

## Compile and run

From the repository's root directory:

```bash
javac -d out src/*.java
java -cp out Main
```

## Menu

```text
1. Display Products
2. Add Product to Cart
3. View Shopping Cart
4. Update Product Quantity
5. Remove Product from Cart
6. Checkout and Order Summary
0. Exit
```

The sample catalogue contains Notebook, Pen, USB Drive, Headphones, Water Bottle, and School Bag.

## Collection Framework usage

| Collection | Purpose |
|---|---|
| `HashMap<Integer, Product>` | Finds products using their unique IDs |
| `ArrayList<CartItem>` | Stores selected cart items and supports traversal |

## Notes

- Product and cart data exist only while the program is running.
- Checkout displays a demo order summary and clears the cart; it does not process a payment.
- The sample stock values are used for quantity validation.

## Author

Donkana Jahnavi  
Project: Online Shopping Cart Management System Using Java Collection Framework
