package com.springboot.SPT.Ecomerce.mapper;

import com.springboot.SPT.Ecomerce.dto.*;
import com.springboot.SPT.Ecomerce.entity.*;
import org.springframework.stereotype.Component;

import java.util.stream.Collectors;

@Component
public class EntityDtoMapper {

    private OrderItemDto orderItemDto;

    public UserDto mapUserToDtoBasic(User user) {
            UserDto userDto = new UserDto();
            userDto.setId(user.getId());
            userDto.setPhoneNumber(user.getPhoneNumber());
            userDto.setName(user.getName());
            userDto.setEmail(user.getEmail());
            userDto.setRole(user.getRole().name());
            return userDto;


        }
        public AddressDto mapAddressToDtoBasic( Address address){
            AddressDto addressDto = new AddressDto();
            addressDto.setId(address.getId());
            addressDto.setCity(address.getCity());
            addressDto.setCountry(address.getCountry());
            addressDto.setState(address.getState());
            addressDto.setStreet(address.getStreet());
            addressDto.setZipcode(address.getZipcode());
            return addressDto;
        }
        public CategoryDto mapCategoryToDtoBasic(Category category){
            CategoryDto categoryDto = new CategoryDto();
            categoryDto.setId(category.getId());
            categoryDto.setName(category.getName());
            return categoryDto;
        }
        public OrderItemDto mapOrderItemToDtoBasic(OrderItem orderItem){
             OrderItemDto orderItemDto = new OrderItemDto();
             orderItemDto.setId(orderItem.getId());
             orderItemDto.setQuantity(orderItem.getQuantity());
             orderItemDto.setPrice(orderItem.getPrice());
             orderItemDto.setStatus(orderItem.getStatus().name());
             orderItemDto.setCreateAt(orderItem.getCreateAt());

            return orderItemDto;
        }
        public ProductDto mapProductToDtoBasic(Product product){
             ProductDto productDto = new ProductDto();
             productDto.setId(product.getId());
             productDto.setName(product.getName());
             productDto.setPrice(product.getPrice());
             productDto.setDescription(product.getDescription());
             productDto.setImageUrl(product.getImageUrl());
             return productDto;
        }

        public UserDto mapUserToDtoPlusAddress( User user){
            UserDto userDto = mapUserToDtoBasic(user);
            if(user.getAddress() != null ){
                AddressDto addressDto = mapAddressToDtoBasic(user.getAddress());
                userDto.setAddress(addressDto);
            }
            return userDto;
        }

        public OrderItemDto mapOrderItemToDtoPlusProduct (OrderItem orderItem){
            OrderItemDto orderItemDto = mapOrderItemToDtoBasic(orderItem);
            if( orderItemDto.getProduct() != null){
                ProductDto productDto = mapProductToDtoBasic(orderItem.getProduct());
                orderItemDto.setProduct(productDto);

            }
            return orderItemDto;
        }
        
        public OrderItemDto mapOrderToDtoPlusProductAndUser( OrderItem orderItem){
            OrderItemDto orderDto = mapOrderItemToDtoPlusProduct(orderItem);
            if(orderItem.getUser() != null){
                UserDto userDto = mapUserToDtoPlusAddress(orderItem.getUser());
                orderItemDto.setUser(userDto);
            }
            return orderItemDto;
        }

        public UserDto mapUserToDtoPlusAddressAndOrderHistory(User user){
             UserDto userDto = mapUserToDtoPlusAddress(user);
             if(user.getOrderItemList) != && !user.getOrderItemList().isEmpty(){
                 userDto.setOrderItemList(user.getOrderItemList()
                         .stream()
                         .map(this :: mapOrderItemToDtoPlusProduct)
                         .collect(Collectors.toList()));
            }
             return userDto;
        }
}
