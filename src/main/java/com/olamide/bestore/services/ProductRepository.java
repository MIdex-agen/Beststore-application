package com.olamide.bestore.services;

import com.olamide.bestore.modules.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Integer> {


}
