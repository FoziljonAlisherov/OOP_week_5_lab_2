public class Flight {
    private String flightID;
    private String destination;
    private BoardingPass boardingPass;

    public Flight(String flightID,String destination,String seatNUmber, String gate){
        this.flightID=flightID;
        this.destination=destination;
        this.boardingPass=new BoardingPass(seatNUmber,gate);//boarding class inside flight class
    }
   public String getFlightID(){
        return flightID;
   }

    public String getDestination() {
        return destination;
    }

    public BoardingPass getBoardingPass() {
        return boardingPass;
    }

}
