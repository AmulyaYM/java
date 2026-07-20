class Hospital {

    static String hospitalName;
    static String location;
    static String doctorName;
    static String patientName;
    static int patientAge;
    static long contactNumber;
    static int wardNumber;
    static String disease;

    public static boolean startHospital(String hName, String place, String dName,String pName, int age, String illness,long contact, int roomNumber) {

        boolean isStarted = false;

        boolean isHospitalNameValid = false;
        boolean isLocationValid = false;
        boolean isDoctorNameValid = false;
        boolean isPatientNameValid = false;
        boolean isPatientAgeValid = false;
        boolean isDiseaseValid = false;
        boolean isContactNumberValid = false;
        boolean isWardNumberValid = false;

        if (hName != null) {
            hospitalName = hName;
            isHospitalNameValid = true;
        } else 
            System.out.println("Invalid Hospital Name");

        if (place != null) {
            location = place;
            isLocationValid = true;
        } else {
            System.out.println("Invalid Location");
        }

        if (dName != null) {
            doctorName = dName;
            isDoctorNameValid = true;
        } else {
            System.out.println("Invalid Doctor Name");
        }

        if (pName != null) {
            patientName = pName;
            isPatientNameValid = true;
        } else {
            System.out.println("Invalid Patient Name");
        }

        if (age > 0) {
            patientAge = age;
            isPatientAgeValid = true;
        } else {
            System.out.println("Invalid Patient Age");
        }

        if (illness != null) {
            disease = illness;
            isDiseaseValid = true;
        } else {
            System.out.println("Invalid Disease");
        }

        if (contact != 0L) {
            contactNumber = contact;
            isContactNumberValid = true;
        } else {
            System.out.println("Invalid Contact Number");
        }

        if (roomNumber > 0) {
            wardNumber = roomNumber;
            isWardNumberValid = true;
        } else {
            System.out.println("Invalid Ward Number");
        }

        if (isHospitalNameValid == true && isLocationValid == true &&
            isDoctorNameValid == true &&
            isPatientNameValid == true &&
            isPatientAgeValid == true &&
            isDiseaseValid == true &&
            isContactNumberValid == true &&
            isWardNumberValid == true) {

            isStarted = true;
        }

        return isStarted;
    }

    public static void getHospital() {

        System.out.println("Hospital Name : " + hospitalName);
        System.out.println("Location : " + location);
        System.out.println("Doctor Name : " + doctorName);
        System.out.println("Patient Name : " + patientName);
        System.out.println("Patient Age : " + patientAge);
        System.out.println("Disease : " + disease);
        System.out.println("Contact Number : " + contactNumber);
        System.out.println("Ward Number : " + wardNumber);
    }
}