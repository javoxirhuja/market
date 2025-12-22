package online_shop.market.handler;

import online_shop.market.common.ErrorCustomResponse;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

public class GlobalExceptionHandler extends ResponseEntityExceptionHandler {

    @ExceptionHandler(CustomNotFoundException.class)
    public ErrorCustomResponse handleCustomNotFoundException(CustomNotFoundException exception){
        return new ErrorCustomResponse(exception.getMessage());
    }
}
