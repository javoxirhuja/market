package online_shop.market.validator;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import online_shop.market.helper.PasswordCheckerUtility;
import online_shop.market.validator.annotation.CheckPassword;

public class PasswordChecker implements ConstraintValidator<CheckPassword, String> {
    @Override
    public boolean isValid(String password, ConstraintValidatorContext constraintValidatorContext) {
        return PasswordCheckerUtility.check(password);
    }
}
