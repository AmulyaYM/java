class FlightBooking {

    static String passengerName = "Amulya";
    static int age = 22;
    static String gender = "Female";
    static long mobileNo = 9353517203L;
    static String sourceCity = "Bengaluru";
    static String destinationCity = "Delhi";
    static String airlineName = "IndiGo";
    static String travelClass = "Economy";

    public static void main(String flight[]) {

        System.out.println("The passenger name is " + passengerName);
        System.out.println("The age is " + age);
        System.out.println("The gender is " + gender);
        System.out.println("The mobile number is " + mobileNo);
        System.out.println("The source city is " + sourceCity);
        System.out.println("The destination city is " + destinationCity);
        System.out.println("The airline name is " + airlineName);
        System.out.println("The travel class is " + travelClass);

        System.out.println("==================================================");
        System.out.println("The updated data is");

        passengerName = "Ammu";
        age = 23;
        sourceCity = "Mysuru";
        destinationCity = "Mumbai";
        airlineName = "Air India";
        travelClass = "Business";

        System.out.println("The passenger name is " + passengerName);
        System.out.println("The age is " + age);
        System.out.println("The gender is " + gender);
        System.out.println("The mobile number is " + mobileNo);
        System.out.println("The source city is " + sourceCity);
        System.out.println("The destination city is " + destinationCity);
        System.out.println("The airline name is " + airlineName);
        System.out.println("The travel class is " + travelClass);
    }
}