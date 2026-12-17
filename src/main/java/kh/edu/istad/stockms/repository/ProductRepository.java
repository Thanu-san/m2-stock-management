package kh.edu.istad.stockms.repository;

import kh.edu.istad.stockms.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Integer> {

    @Query("""
        SELECT p
        FROM Product AS p
        WHERE p.isAvailable = :isAvailable AND p.alertQuantity > :quantity
    """)
    List<Product> findAvailableProduct(
             Boolean isAvailable,
             Integer quantity
    );

}
