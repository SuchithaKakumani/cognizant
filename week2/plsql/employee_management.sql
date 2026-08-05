-- =========================================================
-- Module 3: PL/SQL Programming - Employee Management
-- =========================================================

-- 1. Create a table for Employees
CREATE TABLE employees (
    emp_id NUMBER PRIMARY KEY,
    first_name VARCHAR2(50),
    last_name VARCHAR2(50),
    salary NUMBER,
    department_id NUMBER,
    last_updated TIMESTAMP
);

-- 2. Create a sequence for emp_id
CREATE SEQUENCE emp_seq START WITH 1 INCREMENT BY 1;

-- 3. Create a Trigger to automatically set emp_id and last_updated
CREATE OR REPLACE TRIGGER trg_employee_insert
BEFORE INSERT OR UPDATE ON employees
FOR EACH ROW
BEGIN
    IF INSERTING THEN
        IF :NEW.emp_id IS NULL THEN
            :NEW.emp_id := emp_seq.NEXTVAL;
        END IF;
    END IF;
    
    :NEW.last_updated := SYSTIMESTAMP;
END;
/

-- 4. Create a Stored Procedure for giving a salary raise
CREATE OR REPLACE PROCEDURE give_raise (
    p_emp_id IN NUMBER,
    p_percentage IN NUMBER
)
AS
    v_current_salary NUMBER;
    v_new_salary NUMBER;
BEGIN
    -- Fetch current salary
    SELECT salary INTO v_current_salary
    FROM employees
    WHERE emp_id = p_emp_id;
    
    -- Calculate new salary
    v_new_salary := v_current_salary + (v_current_salary * p_percentage / 100);
    
    -- Update employee record
    UPDATE employees
    SET salary = v_new_salary
    WHERE emp_id = p_emp_id;
    
    DBMS_OUTPUT.PUT_LINE('Employee ID: ' || p_emp_id || ' salary updated to: ' || v_new_salary);
    
EXCEPTION
    WHEN NO_DATA_FOUND THEN
        DBMS_OUTPUT.PUT_LINE('Error: Employee ID ' || p_emp_id || ' not found.');
    WHEN OTHERS THEN
        DBMS_OUTPUT.PUT_LINE('An unexpected error occurred: ' || SQLERRM);
END;
/

-- 5. Test data population and procedure call (Anonymous block)
DECLARE
    v_id NUMBER;
BEGIN
    -- Enable DBMS_OUTPUT to see console logs
    DBMS_OUTPUT.ENABLE;
    
    -- Insert test data
    INSERT INTO employees (first_name, last_name, salary, department_id)
    VALUES ('John', 'Doe', 50000, 101)
    RETURNING emp_id INTO v_id;
    
    DBMS_OUTPUT.PUT_LINE('Inserted new employee with ID: ' || v_id);
    
    -- Call the stored procedure to give a 10% raise
    give_raise(v_id, 10);
    
    COMMIT;
END;
/
