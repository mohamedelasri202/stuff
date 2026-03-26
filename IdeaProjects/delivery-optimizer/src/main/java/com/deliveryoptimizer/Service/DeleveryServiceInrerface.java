package com.deliveryoptimizer.Service;

import com.deliveryoptimizer.DTO.DeliveryDTO;
import com.deliveryoptimizer.Model.Delivery;

import java.util.List;
import java.util.Map;
import java.util.Optional;

public interface DeleveryServiceInrerface {
    Delivery create(DeliveryDTO dto);
    Delivery update(Delivery delivery);
    void delete(int id);


}
