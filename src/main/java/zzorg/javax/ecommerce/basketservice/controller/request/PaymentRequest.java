package zzorg.javax.ecommerce.basketservice.controller.request;

import zzorg.javax.ecommerce.basketservice.entity.PaymentMethod;

public record PaymentRequest(PaymentMethod paymentMethod) {
}
