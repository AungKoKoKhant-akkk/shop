package bm.coder.shop.dtos;

import org.springframework.beans.factory.annotation.Autowired;

import bm.coder.shop.models.OrderItem;
import bm.coder.shop.models.Product;
import bm.coder.shop.sevices.OrderService;
import bm.coder.shop.sevices.ProductService;
import lombok.Data;

@Data
public class OrderItemDto {
    @Autowired
    private OrderService orderService;

    @Autowired
    private ProductService productService;

    private Long id;
    private int count;

    public Product getProduct() {
        return productService.get(id);
    }

    public double getPrice() {
        Product product = getProduct();
        return product.getPrice() * count;
    }

    public OrderItem getOrderItem() {
        OrderItem item = new OrderItem();
        item.setCount(count);
        item.setProduct(getProduct());
        return orderService.addItem(item);
    }

}
