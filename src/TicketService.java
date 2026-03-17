public class TicketService {

    public String buildTicketId(String base) {
        int suffix = 100;

        class IdBuilder {
            String build() {
                return base + "-" + suffix;
            }
        }

        IdBuilder builder = new IdBuilder();
        return builder.build();
    }

    public Runnable runOnce() {
        return new Runnable() {
            @Override
            public void run() {
                System.out.println("Anonymous class is running");
            }
        };
    }
}
