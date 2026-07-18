class AmusementPark {

    static String parkName;
    static String location;
    static String managerName;
    static String visitorName;
    static int visitorAge;
    static String rideName;
    static long contactNumber;
    static String ticketNumber;

    public static boolean startAmusementPark(String pName, String place, String manager, String vName, int age, String ride,long contact, String ticketNo) {

        boolean isStarted = false;

        parkName = pName;
        location = place;
        managerName = manager;
        visitorName = vName;
        visitorAge = age;
        rideName = ride;
        contactNumber = contact;
        ticketNumber = ticketNo;

        isStarted = true;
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