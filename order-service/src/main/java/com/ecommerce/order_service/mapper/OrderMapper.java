package com.ecommerce.order_service.mapper;

import com.ecommerce.order_service.dto.OrderLineItemRequest;
import com.ecommerce.order_service.dto.OrderLineItemResponse;
import com.ecommerce.order_service.dto.OrderRequest;
import com.ecommerce.order_service.dto.OrderResponse;
import com.ecommerce.order_service.model.Order;
import com.ecommerce.order_service.model.OrderLineItems;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface OrderMapper {
//    1. De orderRequest a Order
    @Mapping(source = "orderLineItemRequestList", target = "orderLineItemsList")
    Order toOrder(OrderRequest orderRequest);

//    2. De orderLineItemsRequest a orderLineItems
    OrderLineItems toOrderLineItems(OrderLineItemRequest orderLineItemRequest);

//    3. order a OrderResponse
    @Mapping(source = "orderLineItemsList", target = "orderLineItemResponse")
    OrderResponse toOrderResponse(Order order);

//    4. OrderLineItems a OrderLineItemsResponse
    OrderLineItemResponse toOrderLineItemResponse(OrderLineItems orderLineItems);
}
