package online_shop.market.enumaration;

import online_shop.market.constant.Authority;

public enum Role {
    SELLER(Authority.SELLER_AUTHORITIES),
    ADMIN(Authority.ADMIN_AUTHORITIES);

    private String[] authorities;

    Role(String[] authorities) {
        this.authorities = authorities;
    }

    public String[] getAuthorities() {
        return authorities;
    }
}
