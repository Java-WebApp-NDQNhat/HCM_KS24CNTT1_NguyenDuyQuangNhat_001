package com.re.bookmanagement.validator;

import com.re.bookmanagement.annotation.UniqueId;
import com.re.bookmanagement.repository.BookRepository;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import org.springframework.beans.factory.annotation.Autowired;

import java.time.LocalDate;

public class UniqueIdValidator implements ConstraintValidator<UniqueId, Long> {
    private BookRepository repository;

    @Autowired
    public UniqueIdValidator(BookRepository repository) {
        this.repository = repository;
    }

    @Override
    public boolean isValid(Long id, ConstraintValidatorContext constraintValidatorContext) {
        return !repository.isIdExisted(id);
    }
}
