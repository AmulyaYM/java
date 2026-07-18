class RailwayStation {

    static String stationName;
    static String location;
    static String stationMaster;
    static String passengerName;
    static int passengerAge;
    static String trainName;
    static long contactNumber;
    static String trainNumber;

    public static boolean startRailwayStation(String sName, String place, String master,String pName, int age, String train,long contact, String trainNo) {

        boolean isStarted = false;

        stationName = sName;
        location = place;
        stationMaster = master;
        passengerName = pName;
        passengerAge = age;
        trainName = train;
        contactNumber = contact;
        trainNumber = trainNo;

        isStarted = true;
        return isStarted;
    }

    public static void getRailwayStation() {

        System.out.println("Station Name : " + stationName);
        System.out.println("Location : " + location);
        System.out.println("Station Master : " + stationMaster);
        System.out.println("Passenger Name : " + passengerName);
        System.out.println("Passenger Age : " + passengerAge);
        System.out.println("Train Name : " + trainName);
        System.out.println("Contact Number : " + contactNumber);
        System.out.println("Train Number : " + trainNumber);
    }
}