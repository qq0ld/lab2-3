import java.util.*;


@SuppressWarnings({"unused", "FieldCanBeLocal"})
public class Ticket  {
    private static final Scanner sc = new Scanner(System.in);
    private final String tariff;
    private final String mesto;  // nu tipa ne mesto v vagone a mesto naznacheniya
    private final int price;

    public static ArrayList<Integer> prices;

    public Ticket(String tariff, String mesto, int price) {
        this.tariff = tariff;
        this.mesto = mesto;
        this.price = price;
    }

    /**
     * вместо прайсов захуярить стратегию<br>
     * блядский интерфейс ыыыыыыыыы
     */
    public static Ticket buy() {
        LocationPriceStrategy locationStrategy = new LocationPriceStrategy();
        TariffCoefficientStrategy tariffStrategy = new TariffCoefficientStrategy();

        PriceCalculator calculator = new PriceCalculator(locationStrategy, tariffStrategy);

        String mesto = Check.CheckLocation(sc);

        Check.varianti(mesto, calculator);
        System.out.println();

        String tariff = Check.CheckTariff(sc);

        int totalPrice = calculator.calculatePrice(mesto, tariff);

        return new Ticket(tariff, mesto, totalPrice);
    }

    public static Ticket buyRand() {
        LocationPriceStrategy locationStrategy = new LocationPriceStrategy();
        TariffCoefficientStrategy tariffStrategy = new TariffCoefficientStrategy();
        PriceCalculator calculator = new PriceCalculator(locationStrategy, tariffStrategy);

        List<Tariff> tariffs = Arrays.asList(Tariff.values());
        String tariff = tariffs.get(new Random().nextInt(tariffs.size())).toString();

        List<Location> location = Arrays.asList(Location.values());
        String mesto = location.get(new Random().nextInt(location.size())).toString();

        int totalPrice = calculator.calculatePrice(mesto, tariff);

        return new Ticket(tariff, mesto, totalPrice);
    }

    public int getPrice() {
        return price;
    }

    public String getMesto() {
        return mesto;
    }

    public void show() {
        System.out.printf("Билет: тариф %s направление %s цена %d руб.\n", tariff, mesto, price);
    }
}
