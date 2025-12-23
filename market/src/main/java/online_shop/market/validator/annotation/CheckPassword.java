package online_shop.market.validator.annotation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import online_shop.market.validator.PasswordChecker;

import java.lang.annotation.*;

@Target({ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = PasswordChecker.class)
@Documented
public @interface CheckPassword {
    String message() default "parol notogri kiritildi, harfala va sonlardan tashkil topsin";

    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}
