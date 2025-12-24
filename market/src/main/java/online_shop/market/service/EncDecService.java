package online_shop.market.service;

public interface EncDecService {
    String encode(String raw);
    boolean matches(String raw, String encode);
}
