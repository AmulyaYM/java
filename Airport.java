class Airport {

    static String airportName;
    static String location;
    static String airlineName;
    static String passengerName;
    static int passengerAge;
    static String destination;
    static long contactNumber;
    static String flightNumber;

    public static boolean startAirport(String aName, String place, String airline,String pName, int age, String dest, long contact, String flightNo) {

        boolean isStarted = false;

        boolean isAirportNameValid = false;
        boolean isLocationValid = false;
        boolean isAirlineNameValid = false;
        boolean isPassengerNameValid = false;
        boolean isPassengerAgeValid = false;
        boolean isDestinationValid = false;
        boolean isContactNumberValid = false;
        boolean isFlightNumberValid = false;

        if (aName != null) {
            airportName = aName;
            isAirportNameValid = true;
        } else
            System.out.println("Invalid Airport Name");

        if (place != null) {
            location = place;
            isLocationValid = true;
        } else
            System.out.println("Invalid Location");

        if (airline != null) {
            airlineName = airline;
            isAirlineNameValid = true;
        } else
            System.out.println("Invalid Airline Name");

        if (pName != null) {
            passengerName = pName;
            isPassengerNameValid = true;
        } else
            System.out.println("Invalid Passenger Name");

        if (age > 0) {
            passengerAge = age;
            isPassengerAgeValid = true;
        } else
            System.out.println("Invalid Passenger Age");

        if (dest != null) {
            destination = dest;
            isDestinationValid = true;
        } else
            System.out.println("Invalid Destination");

        if (contact != 0L) {
            contactNumber = contact;
            isContactNumberValid = true;
        } else
            System.out.println("Invalid Contact Number");

        if (flightNo != null) {
            flightNumber = flightNo;
            isFlightNumberValid = true;
        } else
            System.out.println("Invalid Flight Number");

        if (isAirportNameValid == true &&
            isLocationValid == true &&
            isAirlineNameValid == true &&
            isPassengerNameValid == true &&
            isPassengerAgeValid == true &&
            isDestinationValid == true &&
            isContactNumberValid == true &&
            isFlightNumberValid == true) {

            isStarted = true;
        }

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