package com.springboot.SPT.Ecomerce.entity;


import com.springboot.SPT.Ecomerce.enums.UserRole;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Collection;

@Data
@Entity
@Table(name = "users")
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class User {
    public boolean getAddress;
    public boolean getOrderItemList;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private String name;

    @Column(unique = true)
    @NotBlank(message = "Email is required")
    private String email;

    @NotBlank(message = "password number is required ")
    private String password;

    @Column(name = "phone_number")
    @NotBlank(message = "Phone number is required")
    private String phoneNumber;

    private UserRole role ;

    public Address getAddress() {
        return null;
    }

    public Collection<Object> getOrderItemList() {
        return null;
    }

//    @OneToMany(mappedBy = "user" , fetch = FetchType.LAZY, cascade = CascadeType.ALL)
//    private List<OrderItem> orderItemList;
//
//    @OneToOne(fetch  = FetchType.LAZY, cascade = CascadeType.ALL)
//    private Addess addess;
//
//    @Column(name = "create_at")
//    private final LocalDateTime createAt = LocalDateTime.now();
//



}
