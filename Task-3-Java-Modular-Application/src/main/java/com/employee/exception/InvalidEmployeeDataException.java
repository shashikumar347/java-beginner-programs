
package com.employee.exception;

// Unchecked exception (extends RuntimeException)
public class InvalidEmployeeDataException extends RuntimeException {

    public InvalidEmployeeDataException(String message) {
        super(message);
    }
}
