package com.romash.great_kart.repository;

import com.romash.great_kart.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface repository extends JpaRepository<Product, Long> {

}
