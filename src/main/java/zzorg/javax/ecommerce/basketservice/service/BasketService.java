package zzorg.javax.ecommerce.basketservice.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import zzorg.javax.ecommerce.basketservice.controller.request.BasketRequest;
import zzorg.javax.ecommerce.basketservice.controller.request.PaymentRequest;
import zzorg.javax.ecommerce.basketservice.entity.Basket;
import zzorg.javax.ecommerce.basketservice.entity.Product;
import zzorg.javax.ecommerce.basketservice.entity.Status;
import zzorg.javax.ecommerce.basketservice.exception.BusinessException;
import zzorg.javax.ecommerce.basketservice.exception.NotDataFoundException;
import zzorg.javax.ecommerce.basketservice.mapper.ProductMapper;
import zzorg.javax.ecommerce.basketservice.repository.BasketRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BasketService {
    private final BasketRepository basketRepository;
    private final ProductService productService;


    public Basket updateBasket(String id, BasketRequest basketRequest){
        Basket basket = basketRepository.findById(id)
                .orElseThrow(() -> new NotDataFoundException("There is not basket with id: "+id) );

        List<Product> products = basketRequest.products()
                .stream()
                .map(productRequest -> ProductMapper.platziResponseToProduct(productService.getProductById(productRequest.id()), productRequest.quantity()))
                .toList();

        basket.setProducts(products);
        basket.setStatus(basketRequest.status());

        basket.calculateTotalPrice();

        return basketRepository.save(basket);
    }

    public Basket findById(String id){
        return basketRepository.findById(id)
                .orElseThrow(() -> new NotDataFoundException("There is not basket with id: "+id) );
    }

    public Basket createBasket(BasketRequest basketRequest) {

        basketRepository.findByClientAndStatus(basketRequest.clientId(), Status.OPEN)
                .ifPresent(basket -> {
                    throw new BusinessException("There is already an open for this client");
                });

        List<Product> products = basketRequest.products()
                .stream()
                .map(productRequest -> ProductMapper.platziResponseToProduct(productService.getProductById(productRequest.id()), productRequest.quantity()))
                .toList();

        Basket basket = Basket.builder()
                .client(basketRequest.clientId())
                .status(Status.OPEN)
                .products(products)
                .build();
        basket.calculateTotalPrice();

        return basketRepository.insert(basket);
    }

    public Basket payBasket(String id, PaymentRequest paymentRequest){
        Basket basket = basketRepository.findById(id)
                .orElseThrow(() -> new NotDataFoundException("There is not basket with id: "+id) );

        basket.setPaymentMethod(paymentRequest.paymentMethod());
        basket.setStatus(Status.SOLD);

        return basketRepository.save(basket);

    }

}
