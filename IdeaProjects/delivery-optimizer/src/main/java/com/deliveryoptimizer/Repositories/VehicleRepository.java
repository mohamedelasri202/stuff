package com.deliveryoptimizer.Repositories;



import com.deliveryoptimizer.Model.Vehicle;
import com.deliveryoptimizer.Model.VehicleType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface VehicleRepository extends JpaRepository<Vehicle, Integer> {

    List<Vehicle> findVehicleByTypeAndMaxVolumeAndMaxWeight(VehicleType type, Double maxVolume, Double maxWeight);
}

