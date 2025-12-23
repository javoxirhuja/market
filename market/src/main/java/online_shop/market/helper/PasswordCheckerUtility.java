package online_shop.market.helper;

import lombok.experimental.UtilityClass;

@UtilityClass
public class PasswordCheckerUtility {
    public boolean check(String password){
        if (password == null || password.isBlank() || password.trim().isEmpty()){
            return false;
        }

        if (password.length() < 8){
            return false;
        }
        boolean hasDigit = false;

        char[] chars = password.toCharArray();
        for (char ch : chars){
            if (Character.isDigit(ch)){
                hasDigit = true;
            }
        }
        return hasDigit;
    }
}
