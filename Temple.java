class Temple {

    static String templeName;
    static String location;
    static String priestName;
    static String devoteeName;
    static int devoteeAge;
    static String poojaType;
    static long contactNumber;
    static String receiptNumber;

    public static boolean startTemple(String tName, String place, String priest, String dName, int age, String pooja, long contact, String receiptNo) {

        boolean isStarted = false;

        boolean isTempleNameValid = false;
        boolean isLocationValid = false;
        boolean isPriestNameValid = false;
        boolean isDevoteeNameValid = false;
        boolean isDevoteeAgeValid = false;
        boolean isPoojaTypeValid = false;
        boolean isContactNumberValid = false;
        boolean isReceiptNumberValid = false;

        if (tName != null) {
            templeName = tName;
            isTempleNameValid = true;
        } else
            System.out.println("Invalid Temple Name");

        if (place != null) {
            location = place;
            isLocationValid = true;
        } else
            System.out.println("Invalid Location");

        if (priest != null) {
            priestName = priest;
            isPriestNameValid = true;
        } else
            System.out.println("Invalid Priest Name");

        if (dName != null) {
            devoteeName = dName;
            isDevoteeNameValid = true;
        } else
            System.out.println("Invalid Devotee Name");

        if (age > 0) {
            devoteeAge = age;
            isDevoteeAgeValid = true;
        } else
            System.out.println("Invalid Devotee Age");

        if (pooja != null) {
            poojaType = pooja;
            isPoojaTypeValid = true;
        } else
            System.out.println("Invalid Pooja Type");

        if (contact != 0L) {
            contactNumber = contact;
            isContactNumberValid = true;
        } else
            System.out.println("Invalid Contact Number");

        if (receiptNo != null) {
            receiptNumber = receiptNo;
            isReceiptNumberValid = true;
        } else
            System.out.println("Invalid Receipt Number");

        if (isTempleNameValid == true &&
            isLocationValid == true &&
            isPriestNameValid == true &&
            isDevoteeNameValid == true &&
            isDevoteeAgeValid == true &&
            isPoojaTypeValid == true &&
            isContactNumberValid == true &&
            isReceiptNumberValid == true) {

            isStarted = true;
        }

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