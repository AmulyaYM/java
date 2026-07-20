class RTO {

    static String officeName;
    static String location;
    static String officerName;
    static String applicantName;
    static int applicantAge;
    static String vehicleType;
    static long contactNumber;
    static String vehicleNumber;

    public static boolean startRTO(String oName, String place, String officer,String aName, int age, String vehicle,long contact, String vehicleNo) {

        boolean isStarted = false;

        boolean isOfficeNameValid = false;
        boolean isLocationValid = false;
        boolean isOfficerNameValid = false;
        boolean isApplicantNameValid = false;
        boolean isApplicantAgeValid = false;
        boolean isVehicleTypeValid = false;
        boolean isContactNumberValid = false;
        boolean isVehicleNumberValid = false;

        if (oName != null) {
            officeName = oName;
            isOfficeNameValid = true;
        } else
            System.out.println("Invalid Office Name");

        if (place != null) {
            location = place;
            isLocationValid = true;
        } else
            System.out.println("Invalid Location");

        if (officer != null) {
            officerName = officer;
            isOfficerNameValid = true;
        } else
            System.out.println("Invalid Officer Name");

        if (aName != null) {
            applicantName = aName;
            isApplicantNameValid = true;
        } else
            System.out.println("Invalid Applicant Name");

        if (age > 0) {
            applicantAge = age;
            isApplicantAgeValid = true;
        } else
            System.out.println("Invalid Applicant Age");

        if (vehicle != null) {
            vehicleType = vehicle;
            isVehicleTypeValid = true;
        } else
            System.out.println("Invalid Vehicle Type");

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

        if (isOfficeNameValid == true &&
            isLocationValid == true &&
            isOfficerNameValid == true &&
            isApplicantNameValid == true &&
            isApplicantAgeValid == true &&
            isVehicleTypeValid == true &&
            isContactNumberValid == true &&
            isVehicleNumberValid == true) {

            isStarted = true;
        }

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