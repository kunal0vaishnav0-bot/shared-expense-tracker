# Shared Expense Tracker

A console-based **Java** application for managing shared group expenses, splitting bills multiple ways, tracking monthly budgets, and minimizing settlement transactions.

## Features

- **User Management**
  - Add users with auto-generated unique 4-digit IDs
  - View all users, view user profile by ID, search by name, update details, and delete users (cleans up associated group memberships and expenses)
- **Group Management**
  - Create groups with auto-generated unique 3-digit IDs and add existing users
  - View groups and members, remove members, rename groups, delete groups (adjusting balances), and view group expense summaries
- **Expense Management**
  - Add expenses with three split modes: **Equal Split**, **Exact Amount Split**, and **Percentage Split**
  - Edit and delete expenses with balance recalculation
  - Filter expenses by user, group, or date (`dd-mm-yyyy`)
- **Reports, Budgets & Settlement**
  - Show individual balances, record manual settlements, and clear balances
  - Monthly (`MM-yyyy`) and weekly (weeks 1–5) expense reports
  - Monthly budget tracking with an **80% warning** and **100% overspending alert**
  - **Smart Settlement Optimizer** that pairs debtors and creditors to settle balances in fewer transfers

## Concepts Used

- Object-Oriented Programming (inheritance: `Person` → `User`, encapsulation, static & instance initializer blocks)
- Fixed-size arrays and record tracking without external libraries
- Menu-driven CLI using Java switch expressions (`->`)

## Prerequisites

- **Java JDK 14+** (required for switch arrow syntax)

## Compile & Run

```bash
javac SharedExpenseTracker.java
java SharedExpenseTracker
```
