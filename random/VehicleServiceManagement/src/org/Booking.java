package org;

import java.text.SimpleDateFormat;
import java.util.Date;

public abstract class Booking {

    protected int bookingID;
    protected String customerName;
    protected String vehicleNumber;
    protected ServiceType serviceType;
    protected Date serviceDate;

    private static final SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");

    public Booking(int bookingID, String customerName, String vehicleNumber, 
                   ServiceType serviceType, Date serviceDate) {

        this.bookingID = bookingID;
        this.customerName = customerName;
        this.vehicleNumber = vehicleNumber;
        this.serviceType = serviceType;
        this.serviceDate = serviceDate;
    }

    public int getBookingID() {
        return bookingID;
    }

    public abstract float calculateServiceCost();

    // File-saving support
    public String toCSV() {
        return bookingID + "|" + customerName + "|" + vehicleNumber + "|" +
               serviceType + "|" + sdf.format(serviceDate);
    }
}
