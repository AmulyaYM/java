class Institution {

    static String institutionName;
    static String location;
    static String principalName;
    static String studentName;
    static int studentAge;
    static String courseName;
    static long contactNumber;
    static int studentId;

    public static boolean startInstitution(String iName, String place, String principal,   String sName, int age, String course, long contact, int id) {

        boolean isStarted = false;

        institutionName = iName;
        location = place;
        principalName = principal;
        studentName = sName;
        studentAge = age;
        courseName = course;
        contactNumber = contact;
        studentId = id;

        isStarted = true;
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