import java.util.*;


@SuppressWarnings("FieldCanBeLocal")
class VauxHall {
    private static VauxHall instance;
    private final String name;
    public ArrayList<Passenger> passengers;

    /**
     * подсчет количества билетов? типа рез = было - купили
     */
    private final int totalTickets;
    public int ticketsLeft;

    private VauxHall() {
        this.name = "Moskovsky Railway Terminal, 1 passenger one ticket ONLY!!!";
        this.ticketsLeft = (new Random()).nextInt(23) + 1;
        this.passengers = new ArrayList<>();
        this.totalTickets = 100;
        for (int i = 0; i < totalTickets - ticketsLeft; i++) {
            this.passengers.add(Passenger.createRand());
        }
    }

    public List<Passenger> getPassengers() {
        return this.passengers;
    }

    public static VauxHall getInstance() {
        if (instance == null) {
            instance = new VauxHall();
        }
        return instance;
    }

    public void show() {
        System.out.println("\nName: " + this.name);
        System.out.println("Tickets left: " + this.ticketsLeft);
        System.out.println("\nDestinations: ");

        for (Location l : Location.values()) {
            System.out.printf("%s | ", l.toString());
        }

        System.out.println("\n\nTariffs:");
        for (Tariff t : Tariff.values()) {
            System.out.printf("%s | ", t.toString());
        }
        System.out.println();
        System.out.println();
    }

    public void printPassengers() {
        System.out.println("\nPassengersList: ");
        for (Passenger p : passengers) {
            System.out.printf("%s |\n ", p.toString());
        }
    }
}
