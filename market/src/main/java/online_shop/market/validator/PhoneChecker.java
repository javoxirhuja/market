package online_shop.market.validator;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import online_shop.market.helper.PhoneCheckerUtility;
import online_shop.market.validator.annotation.CheckPhone;

public class PhoneChecker implements ConstraintValidator<CheckPhone, String> {

    @Override
    public boolean isValid(String phone, ConstraintValidatorContext constraintValidatorContext) {
        return PhoneCheckerUtility.check(phone);
    }
}
