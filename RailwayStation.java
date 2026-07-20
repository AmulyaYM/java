class RailwayStation {

    static String stationName;
    static String location;
    static String stationMaster;
    static String passengerName;
    static int passengerAge;
    static String trainName;
    static long contactNumber;
    static String trainNumber;

    public static boolean startRailwayStation(String sName, String place, String master, String pName, int age, String train, long contact, String trainNo) {

        boolean isStarted = false;

        boolean isStationNameValid = false;
        boolean isLocationValid = false;
        boolean isStationMasterValid = false;
        boolean isPassengerNameValid = false;
        boolean isPassengerAgeValid = false;
        boolean isTrainNameValid = false;
        boolean isContactNumberValid = false;
        boolean isTrainNumberValid = false;

        if (sName != null) {
            stationName = sName;
            isStationNameValid = true;
        } else
            System.out.println("Invalid Station Name");

        if (place != null) {
            location = place;
            isLocationValid = true;
        } else
            System.out.println("Invalid Location");

        if (master != null) {
            stationMaster = master;
            isStationMasterValid = true;
        } else
            System.out.println("Invalid Station Master");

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

        if (train != null) {
            trainName = train;
            isTrainNameValid = true;
        } else
            System.out.println("Invalid Train Name");

        if (contact != 0L) {
            contactNumber = contact;
            isContactNumberValid = true;
        } else
            System.out.println("Invalid Contact Number");

        if (trainNo != null) {
            trainNumber = trainNo;
            isTrainNumberValid = true;
        } else
            System.out.println("Invalid Train Number");

        if (isStationNameValid == true &&
            isLocationValid == true &&
            isStationMasterValid == true &&
            isPassengerNameValid == true &&
            isPassengerAgeValid == true &&
            isTrainNameValid == true &&
            isContactNumberValid == true &&
            isTrainNumberValid == true) {

            isStarted = true;
        }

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