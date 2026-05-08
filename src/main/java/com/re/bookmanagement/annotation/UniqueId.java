package com.re.bookmanagement.annotation;

import com.re.bookmanagement.validator.UniqueIdValidator;
import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

@Documented
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.FIELD)
@Constraint(validatedBy = UniqueIdValidator.class)
public @interface UniqueId {
    String message() default "Id phải chưa tồn tại!";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}
