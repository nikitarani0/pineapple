package org;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CollectionUtils {
	
	public static Map<Integer, EventTicket> populateEvents()
	{
	    Map<Integer, EventTicket> ticketsMap = new HashMap<>();

	    ticketsMap.put(101, new EventTicket(101, "Sunburn", "Arya",
	    		TicketType.PREMIUM, LocalDate.of(2025, 7, 8)));

	    ticketsMap.put(102, new EventTicket(102, "AR Rahman Live", "Aisha",
	    		TicketType.PREMIUM, LocalDate.of(2025, 2, 10)));

	    ticketsMap.put(103, new EventTicket(103, "Tech Conference 2025", "Nisheeta",
	            TicketType.REGULAR, LocalDate.of(2025, 3, 5)));

	    ticketsMap.put(104, new EventTicket(104, "Comedy Fest", "Sarthak",
	            TicketType.VIP, LocalDate.of(2025, 1, 30)));

	    ticketsMap.put(105, new EventTicket(105, "Startup Meetup", "Mira",
	            TicketType.REGULAR, LocalDate.of(2025, 4, 1)));

	    return ticketsMap;
	}

	
	 // 2) Validate duplicate ticket ID
	public static void validateDuplicate(Map<Integer, EventTicket> map, int id)
            throws TicketException {

        if (map.containsKey(id)) {
            throw new TicketException("Ticket ID already exists: " + id);
        }
    }
	
	// 3) Find Ticket by ID
    public static EventTicket findById(Map<Integer, EventTicket> map, int id)
            throws TicketException {

        if (!map.containsKey(id)) {
            throw new TicketException("Ticket ID not found: " + id);
        }
        return map.get(id);
    }
    
    // 4) Validate Future Date (events cannot be past)
   
    	public static void validateEventDate(LocalDate date) throws TicketException {

        if (date.isBefore(LocalDate.now())) {
            throw new TicketException("Event date cannot be in the past: " + date);
        }
    	}
    
 // 5) Validate Ticket Type (String to Enum)
    public static TicketType parseTicketType(String type) throws TicketException {
        try {
            return TicketType.valueOf(type.toUpperCase());
        } catch (Exception e) {
            throw new TicketException("Invalid Ticket Type! Allowed: VIP / PREMIUM / REGULAR");
        }
    }
    
 // 6) Return sorted list by event date
    public static List<EventTicket> getSortedByDate(Map<Integer, EventTicket> map) {

        List<EventTicket> list = new ArrayList<>(map.values());

        list.sort(Comparator.comparing(EventTicket::getEventDate)); // sorting by date

        return list;
    }
    
 // 7) Statistics (VIP, PREMIUM, REGULAR count)
    public static Map<TicketType, Long> getStatistics(Map<Integer, EventTicket> map) {

        Map<TicketType, Long> stats = new EnumMap<>(TicketType.class);

        stats.put(TicketType.VIP,
                map.values().stream().filter(t -> t.getType() == TicketType.VIP).count());

        stats.put(TicketType.PREMIUM,
                map.values().stream().filter(t -> t.getType() == TicketType.PREMIUM).count());

        stats.put(TicketType.REGULAR,
                map.values().stream().filter(t -> t.getType() == TicketType.REGULAR).count());

        return stats;
    }

}
