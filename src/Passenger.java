import java.util.*;


@SuppressWarnings({"unused", "FieldCanBeLocal"})
public class Passenger {
    private final String name;
    private final String passID;
    private final Ticket ticket;
    private final String mesto;
    private final int price;
    private static final Scanner sc = new Scanner(System.in);

    public Passenger(String name, String passID, String mesto, int price, Ticket ticket) {
        this.mesto = mesto;
        this.name = name;
        this.passID = passID;
        this.price = price;
        this.ticket = ticket;
    }

    public static Passenger create() {
        Ticket ticket;
        ticket = Ticket.buy();
        Check.CheckPassID(sc);

        return new Passenger(Check.CheckName(sc), UUID.randomUUID().toString(), ticket.getMesto(), ticket.getPrice(), ticket);
    }

    public static Passenger createRand() {
        ArrayList<String> names = new ArrayList<>(Arrays.asList("Emelya", "Ilya", "Torcheslav", "KhuyanLao"));

        String name = names.get(new Random().nextInt(names.size()));
        String passId = UUID.randomUUID().toString();

        Ticket ticket = Ticket.buyRand();

        return new Passenger(name, passId, ticket.getMesto(), ticket.getPrice(), ticket);
    }

    public void show() {
        System.out.printf("Билет: имечко %s\n пассId %s\n цена %d\n", name, passID, ticket.getPrice());
    }

    @Override
    public String toString() {
        return "Пассажир {" +
                "имя ='" + name + '\'' +
                ", ID ='" + passID + '\'' +
                ", место =" + ticket.getMesto() + '\'' +
                ", цена =" + ticket.getPrice() +
                '}';
    }
}
