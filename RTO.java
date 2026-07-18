class RTO {

    static String officeName;
    static String location;
    static String officerName;
    static String applicantName;
    static int applicantAge;
    static String vehicleType;
    static long contactNumber;
    static String vehicleNumber;

    public static boolean startRTO(String oName, String place, String officer,String aName, int age, String vehicle ,long contact, String vehicleNo) {

        boolean isStarted = false;

        officeName = oName;
        location = place;
        officerName = officer;
        applicantName = aName;
        applicantAge = age;
        vehicleType = vehicle;
        contactNumber = contact;
        vehicleNumber = vehicleNo;

        isStarted = true;
        return isStarted;
    }

    public static void getRTO() {

        System.out.println("Office Name : " + officeName);
        System.out.println("Location : " + location);
        System.out.println("Officer Name : " + officerName);
        System.out.println("Applicant Name : " + applicantName);
        System.out.println("Applicant Age : " + applicantAge);
        System.out.println("Vehicle Type : " + vehicleType);
        System.out.println("Contact Number : " + contactNumber);
        System.out.println("Vehicle Number : " + vehicleNumber);
    }
}