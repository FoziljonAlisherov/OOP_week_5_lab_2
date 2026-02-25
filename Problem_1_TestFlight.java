public class Problem_1_TestFlight {

    public static void main(String[] args) {

        Flight flight = new Flight("A2026", " Andijon", "12sA", "Bds4");
        System.out.println(flight.toString());
        //getting boarding pass with flight
        System.out.println("Seat: " + flight.getBoardingPass());
    }
}
