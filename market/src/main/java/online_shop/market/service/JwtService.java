package online_shop.market.service;

public interface JwtService {

    String generateToken(Long userId, String role);

    Long extractUserId(String token);

    boolean isTokenValid(String token);

    String extractRole(String token);
}
