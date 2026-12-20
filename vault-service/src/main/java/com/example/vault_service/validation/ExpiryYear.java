package com.example.vault_service.validation;


import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.Target;

import static java.lang.annotation.ElementType.FIELD;
import static java.lang.annotation.ElementType.PARAMETER;
import static java.lang.annotation.RetentionPolicy.RUNTIME;

//custom annotation
@Target({ FIELD, PARAMETER })
@Retention(RUNTIME)
@Documented//whenever anyone creates java documentation this annotation occurs in that doc
@Constraint(validatedBy = { ExpiryYearValidator.class})
public @interface ExpiryYear {

    String message() default "Expiry Year cannot be in Past";

    Class<?>[] groups() default { };

    Class<? extends Payload>[] payload() default { };
}
//earlier we use to make the bean ,with concept of aop using @component, now we use @interface

