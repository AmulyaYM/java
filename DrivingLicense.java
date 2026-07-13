class DrivingLicense {

    static String applicantName = "Amulya";
    static int age = 22;
    static String gender = "Female";
    static long mobileNo = 9353517203L;
    static String address = "Bangalore";
    static String vehicleType = "Two Wheeler";
    static String licenseType = "Learner's License";
    static String applicationStatus = "Submitted";

    public static void main(String dl[]) {

        System.out.println("The name of the applicant is " + applicantName);
        System.out.println("The age of the applicant is " + age);
        System.out.println("The gender of the applicant is " + gender);
        System.out.println("The mobile number of the applicant is " + mobileNo);
        System.out.println("The address of the applicant is " + address);
        System.out.println("The type of vehicle is " + vehicleType);
        System.out.println("The type of license is " + licenseType);
        System.out.println("The status of the application is " + applicationStatus);

        System.out.println("==================================================");
        System.out.println("The updated data is");

        applicantName = "Ammu";
        age = 23;
        address = "Mysuru";
        vehicleType = "Four Wheeler";
        licenseType = "Permanent License";
        applicationStatus = "Approved";

        System.out.println("The name of the applicant is " + applicantName);
        System.out.println("The age of the applicant is " + age);
        System.out.println("The gender of the applicant is " + gender);
        System.out.println("The mobile number of the applicant is " + mobileNo);
        System.out.println("The address of the applicant is " + address);
        System.out.println("The type of vehicle is " + vehicleType);
        System.out.println("The type of license is " + licenseType);
        System.out.println("The status of the application is " + applicationStatus);
    }
}