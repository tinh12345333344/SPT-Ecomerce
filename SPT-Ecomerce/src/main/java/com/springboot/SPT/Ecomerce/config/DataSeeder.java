package com.springboot.SPT.Ecomerce.config;

import com.springboot.SPT.Ecomerce.entity.Category;
import com.springboot.SPT.Ecomerce.entity.Product;
import com.springboot.SPT.Ecomerce.respository.CategoryRepository;
import com.springboot.SPT.Ecomerce.respository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.Arrays;

@Component
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {

    private final CategoryRepository categoryRepository;
    private final ProductRepository productRepository;

    @Override
    public void run(String... args) throws Exception {
        // Chỉ chạy seeder nếu db trống
        if (categoryRepository.count() == 0 && productRepository.count() == 0) {
            
            // Tạo 3 Categories
            Category c1 = Category.builder().name("Mountain Bikes").build();
            Category c2 = Category.builder().name("Road Bikes").build();
            Category c3 = Category.builder().name("Accessories").build();
            categoryRepository.saveAll(Arrays.asList(c1, c2, c3));

            // Tạo các sản phẩm
            Product p1 = Product.builder()
                    .name("Mountain Explorer X1")
                    .description("The ultimate mountain bike for rugged terrains.")
                    .price(new BigDecimal("899.00"))
                    .imageUrl("https://images.unsplash.com/photo-1576435728678-68ce06050e18?auto=format&fit=crop&q=80&w=800")
                    .category(c1)
                    .build();

            Product p2 = Product.builder()
                    .name("City Cruiser Pro")
                    .description("Smooth and fast road bike for city commuting.")
                    .price(new BigDecimal("450.00"))
                    .imageUrl("https://images.unsplash.com/photo-1532298229144-0ec0c57515c7?auto=format&fit=crop&q=80&w=800")
                    .category(c2)
                    .build();

            Product p3 = Product.builder()
                    .name("Carbon Fiber Race 9")
                    .description("Lightweight carbon fiber road bike for professional racing.")
                    .price(new BigDecimal("2100.00"))
                    .imageUrl("https://images.unsplash.com/photo-1485965120184-e220f721d03e?auto=format&fit=crop&q=80&w=800")
                    .category(c2)
                    .build();

            Product p4 = Product.builder()
                    .name("Hybrid Commuter Lite")
                    .description("Versatile hybrid bike perfect for daily use.")
                    .price(new BigDecimal("620.00"))
                    .imageUrl("https://images.unsplash.com/photo-1511994298241-608e28f14fde?auto=format&fit=crop&q=80&w=800")
                    .category(c1)
                    .build();

            Product p5 = Product.builder()
                    .name("Pro Cycling Helmet")
                    .description("Aerodynamic helmet for maximum safety and comfort.")
                    .price(new BigDecimal("120.00"))
                    .imageUrl("https://images.unsplash.com/photo-1557804506-669a67965ba0?auto=format&fit=crop&q=80&w=800")
                    .category(c3)
                    .build();

            Product p6 = Product.builder()
                    .name("Trail Blazer 500")
                    .description("Affordable mountain bike with excellent suspension.")
                    .price(new BigDecimal("350.00"))
                    .imageUrl("https://images.unsplash.com/photo-1593026857317-1014e7dc2f42?auto=format&fit=crop&q=80&w=800")
                    .category(c1)
                    .build();

            productRepository.saveAll(Arrays.asList(p1, p2, p3, p4, p5, p6));
            System.out.println("✅ Data Seeder: Chèn thành công dữ liệu mẫu (Categories, Products)");
        }
    }
}
