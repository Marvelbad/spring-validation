package com.badri.springvalidation.validation.constraint;

import com.badri.springvalidation.validation.validator.MomIsWatchingValidator;
import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = MomIsWatchingValidator.class)
@Target({ElementType.FIELD, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
public @interface MomIsWatching {

    String message() default "Bro... watch your language";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}
