//For Validating Email,Phone and EmpId of the User,if entered correctly

package com.service;

import com.exception.ValidationException;
import java.util.regex.Pattern;

public class Validator {

    public static void validateEmail(String email) throws ValidationException {
        String emailRegex = "^[A-Za-z0-9+_.-]+@(.+)$";
        if (!Pattern.matches(emailRegex, email)) {
            throw new ValidationException("Invalid Email Format!");
        }
    }

    public static void validatePhone(String phone) throws ValidationException {
        // Starts with 6-9 and is exactly 10 digits
        if (!Pattern.matches("[6-9][0-9]{9}", phone)) {
            throw new ValidationException("Phone number must be 10 digits starting with 6, 7, 8, or 9.");
        }
    }

    public static void validateEmpId(String empId) throws ValidationException {
        // Format: EMP-XXXX (where X is a digit)
        if (!Pattern.matches("EMP-\\d{4}", empId)) {
            throw new ValidationException("Employee ID must follow format EMP-XXXX.");
        }
    }
}