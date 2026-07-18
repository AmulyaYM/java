class Temple {

    static String templeName;
    static String location;
    static String priestName;
    static String devoteeName;
    static int devoteeAge;
    static String poojaType;
    static long contactNumber;
    static String receiptNumber;

    public static boolean startTemple(String tName, String place, String priest,String dName, int age, String pooja ,long contact, String receiptNo) {

        boolean isStarted = false;

        templeName = tName;
        location = place;
        priestName = priest;
        devoteeName = dName;
        devoteeAge = age;
        poojaType = pooja;
        contactNumber = contact;
        receiptNumber = receiptNo;

        isStarted = true;
        return isStarted;
    }

    public static void getTemple() {

        System.out.println("Temple Name : " + templeName);
        System.out.println("Location : " + location);
        System.out.println("Priest Name : " + priestName);
        System.out.println("Devotee Name : " + devoteeName);
        System.out.println("Devotee Age : " + devoteeAge);
        System.out.println("Pooja Type : " + poojaType);
        System.out.println("Contact Number : " + contactNumber);
        System.out.println("Receipt Number : " + receiptNumber);
    }
}