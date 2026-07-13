class ScholarshipApplicationPortal {
		static String studentName = "Amulya";
		static String collegeName = "Malnad College of Engineering";
		static String course = "Information Science and Engineering";
		static long mobileNo = 9353517203L;
		static String email = "amulya@gmail.com";
		static double percentage = 92.5;
		static String scholarshipType = "Merit Scholarship";
		static String applicationStatus = "Submitted";
    public static void main(String scholar[]) {
        System.out.println("The student name is " + studentName);
        System.out.println("The college name is " + collegeName);
        System.out.println("The course is " + course);
        System.out.println("The mobile number is " + mobileNo);
        System.out.println("The email is " + email);
        System.out.println("The percentage is " + percentage);
        System.out.println("The scholarship type is " + scholarshipType);
        System.out.println("The application status is " + applicationStatus);

        System.out.println("==================================================");
        System.out.println("The updated data is");

        studentName = "Ammu";
        collegeName = "Malnad College of Engineering";
        course = "Computer Science and Engineering";
        mobileNo = 9876543210L;
        email = "ammu@gmail.com";
        percentage = 95.0;
        scholarshipType = "Government Scholarship";
        applicationStatus = "Approved";
        System.out.println("The student name is " + studentName);
        System.out.println("The college name is " + collegeName);
        System.out.println("The course is " + course);
        System.out.println("The mobile number is " + mobileNo);
        System.out.println("The email is " + email);
        System.out.println("The percentage is " + percentage);
        System.out.println("The scholarship type is " + scholarshipType);
        System.out.println("The application status is " + applicationStatus);
    }
}