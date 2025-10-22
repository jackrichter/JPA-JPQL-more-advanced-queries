package com.project.app.repository;

import com.project.app.entity.Product;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    // 3. Top-Selling Products (top 3)
    @Query("select p.name, count(o) from Order o " +
            "join o.products p " +
            "group by p.id, p.name " +
            "order by count(o) desc")
    List<Object[]> findTopSellingProducts(Pageable pageable);
}
