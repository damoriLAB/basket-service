package zzorg.javax.ecommerce.basketservice.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import zzorg.javax.ecommerce.basketservice.entity.Basket;
import zzorg.javax.ecommerce.basketservice.entity.Status;

import java.util.Optional;

public interface BasketRepository extends MongoRepository<Basket, String> {

    Optional<Basket> findByClientAndStatus(Long client, Status status);


}
