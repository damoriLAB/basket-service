package zzorg.javax.ecommerce.basketservice.exception;

import feign.Response;
import feign.codec.ErrorDecoder;

public class CustomErrorDecoder implements ErrorDecoder {
    public Exception decode(String methodKey, Response response){
        switch (response.status()){
            case 400:
                return new NotDataFoundException("Product not found");
            default:
                return new Exception("Error while getting product");
        }
    }
}
