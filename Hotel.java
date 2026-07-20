class Hotel {

    static String hotelName;
    static String location;
    static String managerName;
    static String customerName;
    static int customerAge;
    static long contactNumber;
    static int roomNumber;
    static String roomType;

    public static boolean startHotel(String hName, String place, String mName,String cName, int age, String type,long contact, int room) {

        boolean isStarted = false;

        boolean isHotelNameValid = false;
        boolean isLocationValid = false;
        boolean isManagerNameValid = false;
        boolean isCustomerNameValid = false;
        boolean isCustomerAgeValid = false;
        boolean isRoomTypeValid = false;
        boolean isContactNumberValid = false;
        boolean isRoomNumberValid = false;

        if (hName != null) {
            hotelName = hName;
            isHotelNameValid = true;
        } else
            System.out.println("Invalid Hotel Name");

        if (place != null) {
            location = place;
            isLocationValid = true;
        } else
            System.out.println("Invalid Location");

        if (mName != null) {
            managerName = mName;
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

        if (type != null) {
            roomType = type;
            isRoomTypeValid = true;
        } else
            System.out.println("Invalid Room Type");

        if (contact != 0L) {
            contactNumber = contact;
            isContactNumberValid = true;
        } else
            System.out.println("Invalid Contact Number");

        if (room > 0) {
            roomNumber = room;
            isRoomNumberValid = true;
        } else
            System.out.println("Invalid Room Number");

        if (isHotelNameValid == true &&
            isLocationValid == true &&
            isManagerNameValid == true &&
            isCustomerNameValid == true &&
            isCustomerAgeValid == true &&
            isRoomTypeValid == true &&
            isContactNumberValid == true &&
            isRoomNumberValid == true) {

            isStarted = true;
        }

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