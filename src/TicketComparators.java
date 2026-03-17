import java.util.Comparator;

class TicketComparators {
    public static final Comparator<Ticket> BY_PRIORITY = Comparator.comparingInt(Ticket::getPriority);
    public static final Comparator<Ticket> BY_CREATED_AT = Comparator.comparingLong(Ticket::getCreatedAt);
}