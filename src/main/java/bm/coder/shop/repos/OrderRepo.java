package bm.coder.shop.repos;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import bm.coder.shop.models.Order;

@Repository
public interface OrderRepo extends JpaRepository<Order, Long> {

}
