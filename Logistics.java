class Logistics {

    static String companyName;
    static String branchLocation;
    static String managerName;
    static String customerName;
    static int packageWeight;
    static String destination;
    static long contactNumber;
    static String trackingId;

    public static boolean startLogistics(String cName, String location, String manager,String customer, int weight, String dest,long contact, String tracking) {

        boolean isStarted = false;

        boolean isCompanyNameValid = false;
        boolean isBranchLocationValid = false;
        boolean isManagerNameValid = false;
        boolean isCustomerNameValid = false;
        boolean isPackageWeightValid = false;
        boolean isDestinationValid = false;
        boolean isContactNumberValid = false;
        boolean isTrackingIdValid = false;

        if (cName != null) {
            companyName = cName;
            isCompanyNameValid = true;
        } else
            System.out.println("Invalid Company Name");

        if (location != null) {
            branchLocation = location;
            isBranchLocationValid = true;
        } else
            System.out.println("Invalid Branch Location");

        if (manager != null) {
            managerName = manager;
            isManagerNameValid = true;
        } else
            System.out.println("Invalid Manager Name");

        if (customer != null) {
            customerName = customer;
            isCustomerNameValid = true;
        } else
            System.out.println("Invalid Customer Name");

        if (weight > 0) {
            packageWeight = weight;
            isPackageWeightValid = true;
        } else
            System.out.println("Invalid Package Weight");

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

        if (tracking != null) {
            trackingId = tracking;
            isTrackingIdValid = true;
        } else
            System.out.println("Invalid Tracking ID");

        if (isCompanyNameValid == true &&
            isBranchLocationValid == true &&
            isManagerNameValid == true &&
            isCustomerNameValid == true &&
            isPackageWeightValid == true &&
            isDestinationValid == true &&
            isContactNumberValid == true &&
            isTrackingIdValid == true) {

            isStarted = true;
        }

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