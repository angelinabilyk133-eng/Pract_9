import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Static nested vs Inner ===");
        Car.Engine engine = new Car.Engine(250);
        System.out.println(engine);
        Library myLib = new Library("NaUKMA Library");
        Library.Book book = myLib.new Book("Java Design Patterns", "Erich Gamma");
        System.out.println(book.bookLabel());


        System.out.println("\n===Local + Anonymous ===");
        TicketService service = new TicketService();
        System.out.println("Generated ID: " + service.buildTicketId("BASE"));
        service.runOnce().run();

        System.out.println("\n === Рефакторинг & Сортування ===");
        List<Ticket> tickets = new ArrayList<>();
        tickets.add(new Ticket(1, 1640000000L));
        tickets.add(new Ticket(5, 1670000000L));
        tickets.add(new Ticket(5, 1600000000L));
        TicketApp app = new TicketApp();app.sortTickets(tickets, "priorityThenCreatedAt");

        for (Ticket t : tickets) {
            System.out.println("Ticket: Priority=" + t.getPriority() + ", Created=" + t.getCreatedAt());
        }
    }
}