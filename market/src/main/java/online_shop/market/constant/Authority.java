package online_shop.market.constant;

public class Authority {
    public static final String[] SELLER_AUTHORITIES = {"seller:read" , "seller:update" , "seller:create" , "seller:delete"};

    public static final String[] ADMIN_AUTHORITIES = {"seller:read" , "seller:update" , "seller:create" , "seller:delete" ,
                                                        "admin:read" , "admin.update" , "admin.create" , "admin:delete"};
}
