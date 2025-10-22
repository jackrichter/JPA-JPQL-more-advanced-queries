package com.project.app.repository;

import com.project.app.entity.Order;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {

    // 1. High-Value Orders
    @Query("select o.id, sum(p.price) " +
            "from Order o join o.products p " +
            "group by o.id " +
            "having sum (p.price) > :amount")
    List<Object[]> findHighValueOrders(double amount);

    // 2. Customer Purchase History
    @Query("select o from Order o where o.customer.id = ?1 order by o.orderDate desc")
    List<Order> findOrdersByCustomerIdSorted(Long customerId);

    // 4. Revenue by Customer
//    @Query("select c.name, sum(p.price) from Customer c " +
//            "join c.orders o join o.products p " +
//            "group by c.name")      // Obs. This works fine!
    // The Teacher's solution:
    @Query("select o.customer.name, sum(p.price) from Order o " +
            "join o.products p " +
            "group by o.customer.id, o.customer.name")
    List<Object[]> calculateRevenueByCustomer();

    // 5. Cancel Stale Pending Orders
    @Modifying
    @Transactional
//    @Query("update Order o " +
//            "set o.status = 'CANCELED' " +
//            "WHERE o.status = 'PENDING' " +
//            "and o.orderDate between :cutoffDate and now()")        // Obs. This works fine!
    // The teacher's solution:
    @Query("update Order o " +
            "set o.status = 'CANCELED' " +
            "WHERE o.status = 'PENDING' " +
            "and o.orderDate < :cutoffDate")
    int cancelStalePendingOrders(LocalDate cutoffDate);
}
