package de.friedrichjan.spring;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository // ganz anders als in Quarkus
public interface ProductRepository extends JpaRepository<Product, Long> {}
