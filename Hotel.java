class Hotel {

    static String hotelName;
    static String location;
    static String managerName;
    static String customerName;
    static int customerAge;
    static long contactNumber;
    static int roomNumber;
    static String roomType;

    public static boolean startHotel(String hName, String place, String mName,String cName, int age, String type, long contact, int room) {

        boolean isStarted = false;

        hotelName = hName;
        location = place;
        managerName = mName;
        customerName = cName;
        customerAge = age;
        roomType = type;
        contactNumber = contact;
        roomNumber = room;

        isStarted = true;
        return isStarted;
    }

    public static void getHotel() {

        System.out.println("Hotel Name is " + hotelName);
        System.out.println("Location is " + location);
        System.out.println("Manager Name is " + managerName);
        System.out.println("Customer Name is " + customerName);
        System.out.println("Customer Age is " + customerAge);
        System.out.println("Room Type is " + roomType);
        System.out.println("Contact Number is " + contactNumber);
        System.out.println("Room Number is " + roomNumber);
    }
}