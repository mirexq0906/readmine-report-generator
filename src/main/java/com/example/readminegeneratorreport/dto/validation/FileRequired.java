package com.example.readminegeneratorreport.dto.validation;

import jakarta.validation.Constraint;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import jakarta.validation.Payload;
import org.springframework.web.multipart.MultipartFile;

import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = FileRequired.FileRequiredValidator.class)
@Target({ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
public @interface FileRequired {

    String message() default "Файл обязателен";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};

    class FileRequiredValidator implements ConstraintValidator<FileRequired, MultipartFile> {

        @Override
        public boolean isValid(MultipartFile multipartFile, ConstraintValidatorContext constraintValidatorContext) {
            return multipartFile != null && !multipartFile.isEmpty();
        }

    }
}
