package online_shop.market.helper;


import lombok.experimental.UtilityClass;

@UtilityClass
public class ValidString {
    public boolean check(String str){
        return str != null && !str.isBlank() && !str.trim().isEmpty();
    }
}
