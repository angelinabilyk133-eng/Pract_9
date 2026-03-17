import java.util.Comparator;
import java.util.List;

public class TicketApp {
    public void sortTickets(List<Ticket> tickets, String strategy) {
        Comparator<Ticket> comparator;
        if (strategy.equals("priority")) {
            comparator = TicketComparators.BY_PRIORITY;
        } else if (strategy.equals("createdAt")) {
            comparator = TicketComparators.BY_CREATED_AT;
        } else {
            comparator = TicketComparators.BY_PRIORITY.thenComparing(TicketComparators.BY_CREATED_AT);
        }

        tickets.sort(comparator);
    }
}
