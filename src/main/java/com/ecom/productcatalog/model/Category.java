package com.ecom.productcatalog.model;

import jakarta.persistence.*;
import lombok.Data;

import java.util.Set;

@Entity
@Data
public class Category {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;

    @OneToMany(mappedBy = "category",  // This will fill the object with products from
                                       // connection given in Product model with the
                                       // same name category there.
               cascade = CascadeType.ALL, // All the CRUD operations happened in products will be reflected here.
               fetch = FetchType.LAZY)
    private Set<Product> products;

}
