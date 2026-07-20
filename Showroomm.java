class Showroom {

    static String showroomName;
    static String location;
    static String managerName;
    static String customerName;
    static int customerAge;
    static String vehicleModel;
    static long contactNumber;
    static String vehicleNumber;

    public static boolean startShowroom(String sName, String place, String manager, String cName, int age, String model,long contact, String vehicleNo) {

        boolean isStarted = false;

        boolean isShowroomNameValid = false;
        boolean isLocationValid = false;
        boolean isManagerNameValid = false;
        boolean isCustomerNameValid = false;
        boolean isCustomerAgeValid = false;
        boolean isVehicleModelValid = false;
        boolean isContactNumberValid = false;
        boolean isVehicleNumberValid = false;

        if (sName != null) {
            showroomName = sName;
            isShowroomNameValid = true;
        } else
            System.out.println("Invalid Showroom Name");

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

        if (cName != null) {
            customerName = cName;
            isCustomerNameValid = true;
        } else
            System.out.println("Invalid Customer Name");

        if (age > 0) {
            customerAge = age;
            isCustomerAgeValid = true;
        } else
            System.out.println("Invalid Customer Age");

        if (model != null) {
            vehicleModel = model;
            isVehicleModelValid = true;
        } else
            System.out.println("Invalid Vehicle Model");

        if (contact != 0L) {
            contactNumber = contact;
            isContactNumberValid = true;
        } else
            System.out.println("Invalid Contact Number");

        if (vehicleNo != null) {
            vehicleNumber = vehicleNo;
            isVehicleNumberValid = true;
        } else
            System.out.println("Invalid Vehicle Number");

        if (isShowroomNameValid == true &&
            isLocationValid == true &&
            isManagerNameValid == true &&
            isCustomerNameValid == true &&
            isCustomerAgeValid == true &&
            isVehicleModelValid == true &&
            isContactNumberValid == true &&
            isVehicleNumberValid == true) {

            isStarted = true;
        }

        return isStarted;
    }

    public static void getShowroom() {

        System.out.println("Showroom Name : " + showroomName);
        System.out.println("Location : " + location);
        System.out.println("Manager Name : " + managerName);
        System.out.println("Customer Name : " + customerName);
        System.out.println("Customer Age : " + customerAge);
        System.out.println("Vehicle Model : " + vehicleModel);
        System.out.println("Contact Number : " + contactNumber);
        System.out.println("Vehicle Number : " + vehicleNumber);
    }
}