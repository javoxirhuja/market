package online_shop.market.common;

public class ErrorCustomResponse {
    private String message;

    public ErrorCustomResponse(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}
