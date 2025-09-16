package de.friedrichjan;


import io.micronaut.data.annotation.Repository;
import io.micronaut.data.jpa.repository.JpaRepository;

@Repository // wie in Spring
public interface ProductRepository extends JpaRepository<Product, Long> {

}
