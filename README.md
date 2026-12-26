# Warehouse Management - Stock Movements

## Project
Java Developer Internship - Task 2

## Objective
Implement inbound and outbound stock movements
without allowing negative stock balances.

## Tools
- Java
- VS Code
- CSV

## Input
The supplied synthetic practice-data.csv contains
24 records with five fields.

## Workflow
1. Read the CSV input.
2. Identify SKU and warehouse.
3. Add stock for inbound movements.
4. Remove stock for outbound movements.
5. Reject insufficient stock.
6. Display movement results.

## Assumptions
- Opening stock is zero.
- Each warehouse has separate stock balances.
- Quantity must be a positive integer.
- Missing inputs are rejected.

## Validation
Three test cases cover normal input,
missing input and insufficient stock.

## Limitations
Stock is stored in memory and resets when
the program restarts.

## How to Run
javac MovementService.java
java MovementService