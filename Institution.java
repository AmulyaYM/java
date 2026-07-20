class Institution {

    static String institutionName;
    static String location;
    static String principalName;
    static String studentName;
    static int studentAge;
    static String courseName;
    static long contactNumber;
    static int studentId;

    public static boolean startInstitution(String iName, String place, String principal,
                                           String sName, int age, String course,
                                           long contact, int id) {

        boolean isStarted = false;

        boolean isInstitutionNameValid = false;
        boolean isLocationValid = false;
        boolean isPrincipalNameValid = false;
        boolean isStudentNameValid = false;
        boolean isStudentAgeValid = false;
        boolean isCourseNameValid = false;
        boolean isContactNumberValid = false;
        boolean isStudentIdValid = false;

        if (iName != null) {
            institutionName = iName;
            isInstitutionNameValid = true;
        } else
            System.out.println("Invalid Institution Name");

        if (place != null) {
            location = place;
            isLocationValid = true;
        } else
            System.out.println("Invalid Location");

        if (principal != null) {
            principalName = principal;
            isPrincipalNameValid = true;
        } else
            System.out.println("Invalid Principal Name");

        if (sName != null) {
            studentName = sName;
            isStudentNameValid = true;
        } else
            System.out.println("Invalid Student Name");

        if (age > 0) {
            studentAge = age;
            isStudentAgeValid = true;
        } else
            System.out.println("Invalid Student Age");

        if (course != null) {
            courseName = course;
            isCourseNameValid = true;
        } else
            System.out.println("Invalid Course Name");

        if (contact != 0L) {
            contactNumber = contact;
            isContactNumberValid = true;
        } else
            System.out.println("Invalid Contact Number");

        if (id > 0) {
            studentId = id;
            isStudentIdValid = true;
        } else
            System.out.println("Invalid Student ID");

        if (isInstitutionNameValid == true &&
            isLocationValid == true &&
            isPrincipalNameValid == true &&
            isStudentNameValid == true &&
            isStudentAgeValid == true &&
            isCourseNameValid == true &&
            isContactNumberValid == true &&
            isStudentIdValid == true) {

            isStarted = true;
        }

        return isStarted;
    }

    public static void getInstitution() {

        System.out.println("Institution Name : " + institutionName);
        System.out.println("Location : " + location);
        System.out.println("Principal Name : " + principalName);
        System.out.println("Student Name : " + studentName);
        System.out.println("Student Age : " + studentAge);
        System.out.println("Course Name : " + courseName);
        System.out.println("Contact Number : " + contactNumber);
        System.out.println("Student ID : " + studentId);
    }
}