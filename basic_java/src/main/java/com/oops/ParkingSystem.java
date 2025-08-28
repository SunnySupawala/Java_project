package com.oops;

import java.util.Map;
import java.util.UUID;

public abstract class ParkingSystem {


    public void ConcreteParkingSystem(VehicleType vehicleType, Map<VehicleType, Integer> mapOfSlots){
        Boolean isAvailable = isSlotsAvailable(vehicleType, mapOfSlots);
        VehicleDetails vehicleDetails = buildVehiclewithTicket(vehicleType, mapOfSlots);


    }

    private VehicleDetails buildVehiclewithTicket(VehicleType vehicleType, Map<VehicleType, Integer> mapOfSlots) {
        mapOfSlots.put(vehicleType,mapOfSlots.getOrDefault(vehicleType, 0)+1);
        VehicleDetails vehicleDetails = new VehicleDetails(UUID.randomUUID().toString(), UUID.randomUUID().toString(),
                "MH-02-AZ-8394", vehicleType, mapOfSlots.get(vehicleType) );
        return vehicleDetails;
    }

    public Boolean isSlotsAvailable(VehicleType vehicleType, Map<VehicleType, Integer> mapOfSlots){
        Integer truckSlots = 10;
        Integer carSlots = 40;
        Integer bikeSlots = 70;

        return switch (vehicleType) {
            case BIKE -> {
                if(mapOfSlots.get(VehicleType.BIKE) < bikeSlots)
                    yield Boolean.TRUE;
                else yield Boolean.FALSE;
            }
            case CAR -> {
                if(mapOfSlots.get(VehicleType.BIKE) < carSlots)
                    yield Boolean.TRUE;
                else yield Boolean.FALSE;
            }
            case TRUCK -> {
                if(mapOfSlots.get(VehicleType.BIKE) < truckSlots)
                    yield Boolean.TRUE;
                else yield Boolean.FALSE;
            }
        };
    }
}
