package online_shop.market.validator.annotation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import online_shop.market.validator.PhoneChecker;

import java.lang.annotation.*;

@Target({ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = PhoneChecker.class)
@Documented
public @interface CheckPhone {
    String message() default  "mobil raqam notogri kiritildi: 998901234567";

    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}
