package com.oops;

public class VehicleDetails {
    String vehicleId;
    String numberPlate;
    VehicleType vehicleType;
    Integer slotsNumber;

    public void setTicketId(String ticketId) {
        this.ticketId = ticketId;
    }

    String ticketId;



    public VehicleDetails(String ticketId, String vehicleId, String numberPlate, VehicleType vehicleType, Integer slotsNumber) {
        this.ticketId = ticketId;
        this.vehicleId = vehicleId;
        this.numberPlate = numberPlate;
        this.vehicleType = vehicleType;
        this.slotsNumber = slotsNumber;
    }
}
