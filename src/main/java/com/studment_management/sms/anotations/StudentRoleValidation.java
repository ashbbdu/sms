    package com.studment_management.sms.anotations;


    import jakarta.validation.Constraint;
    import jakarta.validation.Payload;
    import jakarta.validation.constraints.NotBlank;

    import java.lang.annotation.*;

    @Retention(RetentionPolicy.RUNTIME)
    @Target({ElementType.FIELD , ElementType.PARAMETER})
    @Constraint(validatedBy = {StudentRoleValidator.class})
    public @interface StudentRoleValidation {
        String message() default "Invalid Role";

        Class<?>[] groups() default {};

        Class<? extends Payload>[] payload() default {};
    }
