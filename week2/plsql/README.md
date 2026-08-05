# Module 3 - PL/SQL Programming: Employee Management

This folder contains a fundamental PL/SQL script demonstrating database procedural logic.

## Exercise: Stored Procedures & Triggers
The `employee_management.sql` script showcases several core concepts:
1. **DDL Operations:** Creating tables and sequences.
2. **Triggers:** A `BEFORE INSERT OR UPDATE` trigger that handles auto-incrementing IDs and audit timestamps (`last_updated`).
3. **Stored Procedures:** A procedure `give_raise` that safely calculates and updates an employee's salary, complete with exception handling.
4. **Anonymous Blocks:** A test block demonstrating how to execute the code and output results to the console.

### How to run the code:
This script is designed for an Oracle Database environment. You can run it using Oracle SQL Developer or SQL*Plus:
```sql
@employee_management.sql
```
