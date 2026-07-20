class AmusementPark {

    static String parkName;
    static String location;
    static String managerName;
    static String visitorName;
    static int visitorAge;
    static String rideName;
    static long contactNumber;
    static String ticketNumber;

    public static boolean startAmusementPark(String pName, String place, String manager,String vName, int age, String ride,long contact, String ticketNo) {

        boolean isStarted = false;

        boolean isParkNameValid = false;
        boolean isLocationValid = false;
        boolean isManagerNameValid = false;
        boolean isVisitorNameValid = false;
        boolean isVisitorAgeValid = false;
        boolean isRideNameValid = false;
        boolean isContactNumberValid = false;
        boolean isTicketNumberValid = false;

        if (pName != null) {
            parkName = pName;
            isParkNameValid = true;
        } else
            System.out.println("Invalid Park Name");

        if (place != null) {
            location = place;
            isLocationValid = true;
        } else
            System.out.println("Invalid Location");

        if (manager != null) {
            managerName = manager;
            isManagerNameValid = true;
        } else
            System.out.println("Invalid Manager Name");

        if (vName != null) {
            visitorName = vName;
            isVisitorNameValid = true;
        } else
            System.out.println("Invalid Visitor Name");

        if (age > 0) {
            visitorAge = age;
            isVisitorAgeValid = true;
        } else
            System.out.println("Invalid Visitor Age");

        if (ride != null) {
            rideName = ride;
            isRideNameValid = true;
        } else
            System.out.println("Invalid Ride Name");

        if (contact != 0L) {
            contactNumber = contact;
            isContactNumberValid = true;
        } else
            System.out.println("Invalid Contact Number");

        if (ticketNo != null) {
            ticketNumber = ticketNo;
            isTicketNumberValid = true;
        } else
            System.out.println("Invalid Ticket Number");

        if (isParkNameValid == true &&
            isLocationValid == true &&
            isManagerNameValid == true &&
            isVisitorNameValid == true &&
            isVisitorAgeValid == true &&
            isRideNameValid == true &&
            isContactNumberValid == true &&
            isTicketNumberValid == true) {

            isStarted = true;
        }

        return isStarted;
    }

    public static void getAmusementPark() {

        System.out.println("Park Name : " + parkName);
        System.out.println("Location : " + location);
        System.out.println("Manager Name : " + managerName);
        System.out.println("Visitor Name : " + visitorName);
        System.out.println("Visitor Age : " + visitorAge);
        System.out.println("Ride Name : " + rideName);
        System.out.println("Contact Number : " + contactNumber);
        System.out.println("Ticket Number : " + ticketNumber);
    }
}