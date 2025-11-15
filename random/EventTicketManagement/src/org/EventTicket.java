package org;

import java.time.LocalDate;

public class EventTicket {
	
	int ticketId;
	String eventName;
	String customerName;
	TicketType type;
	LocalDate eventDate;
	double price;
	
	public EventTicket(int ticketId, String eventName, String customerName, TicketType type, LocalDate eventDate) {
		this.ticketId = ticketId;
		this.eventName = eventName;
		this.customerName = customerName;
		this.type = type;
		this.eventDate = eventDate;
		this.price = calculatePrice();  // PRICE IS DECIDED HERE
	}

	//getters
	public int getTicketId() { return ticketId; }
	public String getEventName() { return eventName; }
	public String getCustomerName() { return customerName; }
	public TicketType getType() { return type; }
	public LocalDate getEventDate() { return eventDate; }
	public double getPrice() { return price; }

	//setters
	public void setTicketId(int ticketId) { this.ticketId = ticketId; }
	public void setEventName(String eventName) { this.eventName = eventName; }
	public void setCustomerName(String customerName) { this.customerName = customerName; }
	public void setType(TicketType type) { 
		this.type = type; 
		this.price = calculatePrice();   // recalc price on change
	}
	public void setEventDate(LocalDate eventDate) { this.eventDate = eventDate; }
	public void setPrice(double price) {
	    this.price = price;
	}

	// Calculate price based on type
	public double calculatePrice() {
		switch (this.type) {
			case VIP: return 5000;
			case PREMIUM: return 3000;
			case REGULAR: return 1000;
			default: return 0;
		}
	}

	@Override
	public String toString() {
		return "EventTicket [ticketId=" + ticketId + ", eventName=" + eventName
				+ ", customerName=" + customerName + ", type=" + type 
				+ ", eventDate=" + eventDate + ", price=" + price + "]";
	}
}
