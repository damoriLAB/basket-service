package zzorg.javax.ecommerce.basketservice.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import zzorg.javax.ecommerce.basketservice.client.PlatziStoreClient;
import zzorg.javax.ecommerce.basketservice.client.response.PlatziProductResponse;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class ProductService {
    private final PlatziStoreClient platziStoreClient;

    @Cacheable(value = "products")
    public List<PlatziProductResponse> getAllProducts() {
        log.info("Getting all products");
        return  platziStoreClient.getAllProducts();
    }

    @Cacheable(value = "products", key = "#id")
    public PlatziProductResponse getProductById(Long id){
        log.info("Getting product with id: {}", id);
        return platziStoreClient.getProductById(id);
    }

}
