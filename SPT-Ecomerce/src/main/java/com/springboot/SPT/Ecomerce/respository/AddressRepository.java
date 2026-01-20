package com.springboot.SPT.Ecomerce.respository;

import com.springboot.SPT.Ecomerce.entity.Address;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AddressRepository extends JpaRepository<Address, Long > {
}
