class Airport {

    static String airportName;
    static String location;
    static String airlineName;
    static String passengerName;
    static int passengerAge;
    static String destination;
    static long contactNumber;
    static String flightNumber;

    public static boolean startAirport(String aName, String place, String airline,String pName, int age, String dest,long contact, String flightNo) {

        boolean isStarted = false;

        airportName = aName;
        location = place;
        airlineName = airline;
        passengerName = pName;
        passengerAge = age;
        destination = dest;
        contactNumber = contact;
        flightNumber = flightNo;

        isStarted = true;
        return isStarted;
    }

    public static void getAirport() {

        System.out.println("Airport Name : " + airportName);
        System.out.println("Location : " + location);
        System.out.println("Airline Name : " + airlineName);
        System.out.println("Passenger Name : " + passengerName);
        System.out.println("Passenger Age : " + passengerAge);
        System.out.println("Destination : " + destination);
        System.out.println("Contact Number : " + contactNumber);
        System.out.println("Flight Number : " + flightNumber);
    }
}