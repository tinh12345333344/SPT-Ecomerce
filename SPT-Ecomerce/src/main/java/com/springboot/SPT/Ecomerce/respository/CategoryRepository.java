package com.springboot.SPT.Ecomerce.respository;

import com.springboot.SPT.Ecomerce.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository
        extends JpaRepository<Category, Long > {
}
