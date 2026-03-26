package com.deliveryoptimizer.Service;

import com.deliveryoptimizer.DTO.VehicleDTO;
import com.deliveryoptimizer.Model.Vehicle;
import com.deliveryoptimizer.Model.VehicleType;

import java.util.List;

public interface VehicleServiceInterface {
    VehicleDTO create(VehicleDTO vehicleDTO);
    VehicleDTO update(VehicleDTO vehicleDTO);
    Boolean delete(int id);


}
