package com.re.bai3.validator;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class MultipleOfValidator implements ConstraintValidator<MultipleOf, Long> {
    private long divisor;

    @Override
    public void initialize(MultipleOf constraintAnnotation) {
        this.divisor = constraintAnnotation.value();
    }

    @Override
    public boolean isValid(Long value, ConstraintValidatorContext context) {
        // Bean Validation best practice: let @NotNull handle null if null is not allowed.
        if (value == null) return true;
        if (divisor == 0) return false;
        return value % divisor == 0;
    }
}
