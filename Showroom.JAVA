class Showroom {

    static String showroomName;
    static String location;
    static String managerName;
    static String customerName;
    static int customerAge;
    static String vehicleModel;
    static long contactNumber;
    static String vehicleNumber;

    public static boolean startShowroom(String sName, String place, String manager, String cName, int age, String model, long contact, String vehicleNo) {

        boolean isStarted = false;

        showroomName = sName;
        location = place;
        managerName = manager;
        customerName = cName;
        customerAge = age;
        vehicleModel = model;
        contactNumber = contact;
        vehicleNumber = vehicleNo;

        isStarted = true;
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