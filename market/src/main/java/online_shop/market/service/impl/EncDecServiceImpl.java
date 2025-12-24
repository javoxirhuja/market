package online_shop.market.service.impl;

import online_shop.market.service.EncDecService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Base64;

@Service
public class EncDecServiceImpl implements EncDecService {

    private final PasswordEncoder passwordEncoder;

    public EncDecServiceImpl(PasswordEncoder passwordEncoder) {
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public String encode(String raw) {
        return passwordEncoder.encode(raw);
    }

    @Override
    public boolean matches(String raw, String encode) {
        return passwordEncoder.matches(raw, encode);
    }
}
