package com.deliveryoptimizer.Repositories;

import com.deliveryoptimizer.Model.Delivery;
import com.deliveryoptimizer.Model.DeliveryStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface DeliveryRepository extends JpaRepository<Delivery, Integer> {

    List<Delivery> findAll();
}
