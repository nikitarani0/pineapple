package org;

import java.util.Date;

public class GarageBooking extends Booking {

    public GarageBooking(int bookingID, String customerName, String vehicleNumber,
                         ServiceType serviceType, Date serviceDate) {

        super(bookingID, customerName, vehicleNumber, serviceType, serviceDate);
    }

    @Override
    public float calculateServiceCost() {
        switch (serviceType) {
            case REGULAR: return 500;
            case REPAIR: return 1500;
            case CLEANING: return 300;
            default: return 0;
        }
    }

    @Override
    public String toString() {
        return "GarageBooking [bookingID=" + bookingID + ", customerName=" + customerName + 
               ", vehicleNumber=" + vehicleNumber + ", serviceType=" + serviceType + 
               ", serviceDate=" + serviceDate + "]";
    }
}
