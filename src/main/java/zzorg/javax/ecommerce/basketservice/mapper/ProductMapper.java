package zzorg.javax.ecommerce.basketservice.mapper;

import lombok.experimental.UtilityClass;
import zzorg.javax.ecommerce.basketservice.client.response.PlatziProductResponse;
import zzorg.javax.ecommerce.basketservice.entity.Product;

@UtilityClass
public class ProductMapper {

    public static Product platziResponseToProduct(PlatziProductResponse platziProductResponse) {
        return Product.builder()
                .id(platziProductResponse.id())
                .title(platziProductResponse.title())
                .price(platziProductResponse.price())
                .build();

    }

    public static Product platziResponseToProduct(PlatziProductResponse platziProductResponse, Integer quantity){
        Product product = platziResponseToProduct(platziProductResponse);
        product.setQuantity(quantity);
        return product;
    }
}
