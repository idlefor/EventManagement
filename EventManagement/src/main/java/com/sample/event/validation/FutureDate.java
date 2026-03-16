package com.sample.event.validation;

import jakarta.validation.Constraint;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import jakarta.validation.Payload;

import java.lang.annotation.*;
import java.time.LocalDate;

@Documented
@Target({ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = FutureDate.FutureDataValidator.class)
public @interface FutureDate {
    // mandatory method for bean validation annotation using HSR303/JSR380
    String message() default "event date must be in future";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};

    class FutureDataValidator implements ConstraintValidator<FutureDate, LocalDate> {
        @Override
        public boolean isValid(LocalDate value, ConstraintValidatorContext context) {
            return value != null && value.isAfter(LocalDate.now());
        }
    }
}