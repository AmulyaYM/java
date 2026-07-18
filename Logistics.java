class Logistics {

    static String companyName;
    static String branchLocation;
    static String managerName;
    static String customerName;
    static int packageWeight;
    static String destination;
    static long contactNumber;
    static String trackingId;

    public static boolean startLogistics(String cName, String location, String manager, String customer, int weight, String dest,long contact, String tracking) {

        boolean isStarted = false;

        companyName = cName;
        branchLocation = location;
        managerName = manager;
        customerName = customer;
        packageWeight = weight;
        destination = dest;
        contactNumber = contact;
        trackingId = tracking;

        isStarted = true;
        return isStarted;
    }

    public static void getLogistics() {

        System.out.println("Company Name : " + companyName);
        System.out.println("Branch Location : " + branchLocation);
        System.out.println("Manager Name : " + managerName);
        System.out.println("Customer Name : " + customerName);
        System.out.println("Package Weight : " + packageWeight + " kg");
        System.out.println("Destination : " + destination);
        System.out.println("Contact Number : " + contactNumber);
        System.out.println("Tracking ID : " + trackingId);
    }
}