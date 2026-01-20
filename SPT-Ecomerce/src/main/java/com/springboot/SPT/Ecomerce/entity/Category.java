package com.springboot.SPT.Ecomerce.entity;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "categories")
public class Category {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 100)
    private String name;

    // ✅ Map 2 chiều
    @OneToMany(
            mappedBy = "category",
            fetch = FetchType.LAZY,
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    @JsonManagedReference
    private List<Product> productList;

    // ✅ Không dùng final
    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;

    // ✅ Set thời gian trước khi persist
    @PrePersist
    public void prePersist() {
        this.createdAt = LocalDateTime.now();
    }
}
