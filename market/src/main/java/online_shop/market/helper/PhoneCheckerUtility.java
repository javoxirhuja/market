package online_shop.market.helper;

import lombok.experimental.UtilityClass;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

@UtilityClass
public class PhoneCheckerUtility {

    public boolean check(String phone){
        if (phone == null || phone.isBlank() || phone.trim().isEmpty()){
            return false;
        }

        if (phone.length() < 6){
            return false;
        }

        final String PHONE_NUMBER_REGEX = "^998\\d{9}$";
        Pattern pattern = Pattern.compile(PHONE_NUMBER_REGEX);
        Matcher matcher = pattern.matcher(phone);

        return matcher.matches();
    }
}
