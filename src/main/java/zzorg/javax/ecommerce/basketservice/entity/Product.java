package zzorg.javax.ecommerce.basketservice.entity;

import lombok.*;

import java.math.BigDecimal;

@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
@Builder
public class Product {
    private Long id;
    private String title;
    private BigDecimal price;
    private Integer quantity;
}
