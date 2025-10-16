package zzorg.javax.ecommerce.basketservice.controller.request;
import zzorg.javax.ecommerce.basketservice.entity.Status;
import java.util.List;

public record BasketRequest(Long clientId, List<ProductRequest> products, Status status) {
}
