package zzorg.javax.ecommerce.basketservice.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import zzorg.javax.ecommerce.basketservice.controller.request.BasketRequest;
import zzorg.javax.ecommerce.basketservice.controller.request.PaymentRequest;
import zzorg.javax.ecommerce.basketservice.entity.Basket;
import zzorg.javax.ecommerce.basketservice.service.BasketService;

@RestController
@RequestMapping("/basket")
@RequiredArgsConstructor
public class BasketController {
    private final BasketService basketService;

    @PostMapping
    public ResponseEntity<Basket> createBasket(@RequestBody BasketRequest basketRequest) {
        return ResponseEntity.status(HttpStatus.CREATED).body(basketService.createBasket(basketRequest));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Basket> findBasketById(@PathVariable String id) {
        return ResponseEntity.ok(basketService.findById(id));
    }

    @PostMapping("/{id}")
    public ResponseEntity<Basket> updateBasketById(@PathVariable String id, @RequestBody BasketRequest basketRequest){
        return ResponseEntity.ok(basketService.updateBasket(id, basketRequest));
    }

    @PostMapping("/payment/{id}")
    public ResponseEntity<Basket> payBasket(@PathVariable String id, @RequestBody PaymentRequest paymentRequest){
        return ResponseEntity.ok(basketService.payBasket(id,paymentRequest));
    }
}
