package bm.coder.shop.dtos;

import java.util.ArrayList;
import java.util.List;

import bm.coder.shop.models.OrderItem;
import lombok.AllArgsConstructor;

@AllArgsConstructor
public class OrderDto {
    private List<OrderItemDto> orderItems;
    private double total;

    public double getTotal() {
        total = 0;
        for (OrderItemDto item : orderItems) {
            total += item.getPrice();
        }
        return total;
    }

    public List<OrderItem> getOrderItems() {
        List<OrderItem> oItems = new ArrayList<OrderItem>();
        for (OrderItemDto item : orderItems) {
            oItems.add(item.getOrderItem());
        }
        return oItems;
    }
}
