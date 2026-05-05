package com.re.bai3.validator;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.FIELD, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
@Documented
@Constraint(validatedBy = MultipleOfValidator.class)
public @interface MultipleOf {
    String message() default "Gia tri khong hop le";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};

    long value();
}
