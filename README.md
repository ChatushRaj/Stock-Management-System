<div align="center">

# 📦 Stock Management System

**Desktop inventory, point-of-sale and supplier management for retail stores — Java Swing + MySQL.**

[![Java](https://img.shields.io/badge/Java-8+-ED8B00?logo=openjdk&logoColor=white)](#)
[![Swing](https://img.shields.io/badge/UI-Java%20Swing-5382A1)](#)
[![MySQL](https://img.shields.io/badge/MySQL-4479A1?logo=mysql&logoColor=white)](#)
[![JDBC](https://img.shields.io/badge/JDBC-Connector%2FJ%208.0-4479A1)](#)
[![Ant](https://img.shields.io/badge/Build-Ant%20%2F%20NetBeans-A81C7D?logo=apacheant&logoColor=white)](#)
[![License: All rights reserved](https://img.shields.io/badge/License-All%20rights%20reserved-red.svg)](LICENSE)

</div>

---

## ▶ Walkthrough video (2 min 29 s)

[**Watch the walkthrough**](docs/walkthrough.mp4), recorded from the running app against MySQL. The retailer adds a product, checks the inventory, sells two items (checkout deducts stock in one transaction) and gets the invoice, then requests a restock; the supplier signs in and approves it (stock 39 → 89), and the retailer finds the day's sale in Track Sales.

## Preview

A complete sale recorded from the running app against MySQL: sign in → search and add items to the cart → checkout → invoice → sales report → product return → supplier approvals → updated inventory.

<p align="center">
  <img src="docs/screenshots/demo.gif" alt="Stock Management System demo of a complete sale" width="760">
</p>

## Screenshots

| Login | Dashboard |
|:---:|:---:|
| ![Login](docs/screenshots/login.png) | ![Dashboard](docs/screenshots/dashboard.png) |
| **Search & sell** | **Cart & checkout** |
| ![Search and sell](docs/screenshots/search-and-sell.png) | ![Cart and checkout](docs/screenshots/cart.png) |
| **Invoice** | **Sales report by date** |
| ![Invoice](docs/screenshots/invoice.png) | ![Track sales](docs/screenshots/track-sales.png) |
| **Product return** | **Supplier approves restock requests** |
| ![Product return](docs/screenshots/return.png) | ![Supplier approval](docs/screenshots/supplier-approve.png) |
| **Inventory** | |
| ![Inventory](docs/screenshots/inventory.png) | |

## Features

- **Login** — separate retailer and supplier login flows
- **Inventory management** — add products, view current stock
- **Search & sell** — case-insensitive partial search by Item ID or Name, live total-price calculation while typing, stock validation before adding to cart
- **Cart & checkout** — multi-item cart, transactional checkout (stock deduction, bill generation, and cart clearing all happen atomically — if anything fails, nothing is changed)
- **Purchase requests** — request more stock for a product; a supplier can review and approve requests, which restocks inventory
- **Returns** — look up a bill by number and return an item, restocking it
- **Sales tracking** — look up all sales for a given date
- **Invoice printing** — print the most recent bill directly from the app

## Tech stack

| Layer      | Technology                                   |
|------------|-----------------------------------------------|
| UI         | Java Swing, hand-built layouts (see "UI / Design" below) |
| Database   | MySQL                                          |
| Connectivity | JDBC (`MySQL Connector/J 8.0.33`)         |
| Build      | Ant (NetBeans project) — `build.xml`           |

## Project structure

```
StockManagementSystem/
├── src/MainFiles/           # All application source (one class per screen)
│   ├── DBConnect.java           # JDBC connection helper (reads DB_URL / DB_USER / DB_PASSWORD)
│   ├── AppTheme.java            # Shared UI theme (colors, fonts, cards, buttons, tables, motion)
│   ├── AppIcons.java            # Flat vector icon set (drawn with Graphics2D, no image assets)
│   ├── Login.java / Slogin.java # Retailer / supplier login
│   ├── mainFrame.java           # Main dashboard (sidebar nav + menu bar)
│   ├── addproduct.java          # Add product to inventory
│   ├── Inventory.java           # View current inventory
│   ├── Searchproduct.java       # Search products & add to cart
│   ├── addtocart.java           # View cart & checkout
│   ├── bill.java                # Invoice view / print
│   ├── Purchase.java            # Request a product restock
│   ├── supplierapprove.java     # Supplier approves pending purchase requests
│   ├── returnproduct.java       # Process a product return
│   └── Track.java               # Sales lookup by date
├── lib/mysql-connector-j-8.0.33.jar  # JDBC driver (project-relative, portable)
├── database_schema.sql     # MySQL schema + sample data (database name: fs)
├── build.xml               # Ant build script (NetBeans-generated)
└── nbproject/               # NetBeans project metadata
```

## Getting started

### 1. Prerequisites

- JDK 8 or later
- MySQL Server (5.x or 8.x)
- NetBeans IDE (optional — this project builds fine as a plain Ant project; NetBeans is convenient since the project already includes `nbproject/` metadata), or any IDE/editor that can run an Ant build

### 2. Set up the database

```bash
mysql -u your_mysql_username -p -e "CREATE DATABASE fs"
mysql -u your_mysql_username -p fs < database_schema.sql
```

This creates the `fs` database with the `inventory`, `cart`, `bill`, and `purchase` tables (plus a little sample data to explore with).

### 3. Configure the database connection

The application reads the database credentials from environment variables.

#### Windows (PowerShell)

```powershell
setx DB_USER "your_mysql_username"
setx DB_PASSWORD "your_mysql_password"
```

#### macOS / Linux

```bash
export DB_USER="your_mysql_username"
export DB_PASSWORD="your_mysql_password"
# optional, defaults to jdbc:mysql://localhost:3306/fs
export DB_URL="jdbc:mysql://localhost:3306/fs"
```

Restart your IDE or terminal after setting the variables. If they are not set, the app falls back to user `root` with an empty password.

### 4. Open and run

1. Open the `StockManagementSystem` folder as a project in NetBeans (**File → Open Project**).
2. Make sure `lib/mysql-connector-j-8.0.33.jar` (included in this repo) is on the project's classpath — it's already wired up via the NetBeans project properties.
3. Run the project — it starts at `Login.java`.

**Demo credentials** (hardcoded for this project — see note below):
- Retailer login: `admin` / `123`
- Supplier login: `supplier` / `123`

### Building/running from the command line (without NetBeans)

```bash
cd StockManagementSystem/src
javac -encoding UTF-8 -cp /path/to/mysql-connector-j-8.0.33.jar -d ../build MainFiles/*.java
java -cp ../build:/path/to/mysql-connector-j-8.0.33.jar MainFiles.Login
```

## Design highlights

- **Hand-built modern UI** — a shared theme (`AppTheme.java`) and a vector icon set drawn with `Graphics2D` (`AppIcons.java`), so the app has no image assets that can go missing.
- **Data integrity** — checkout, purchase approval and returns run inside transactions with stock validation, so a failure part-way through never leaves the database inconsistent.
- **Safe queries** — every query with user input uses `PreparedStatement`.
- **Auditable records** — invoice numbers per checkout, logged returns and timestamped purchase requests.

The full list of fixes and the reasoning behind the redesign is in [docs/DEVELOPMENT_NOTES.md](docs/DEVELOPMENT_NOTES.md).

## Known limitations

- Login credentials are hardcoded rather than stored and hashed in the database.
- Single-user desktop application with no multi-user session handling.

## License

Copyright © 2026 Chatush Raj Thotamsetty. **All rights reserved.**

This code is published for viewing and evaluation only. It may not be copied, reused, modified or redistributed, in whole or in part, without written permission. See [LICENSE](LICENSE) for the full terms.
