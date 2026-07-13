class Twitter {
		static String emailId = "amulyabedag@gmail.com";
		static long phoneNo = 9353517203L;
		static int age = 22;
		static String gender = "Female";
		static int otp = 1234;
    public static void main(String twi[]) {
        System.out.println("The email id is " + emailId);
        System.out.println("The phone no is " + phoneNo);
        System.out.println("The age is " + age);
        System.out.println("The gender is " + gender);
        System.out.println("The otp is " + otp);

        System.out.println("==================================================");
        System.out.println("The updated data is");

        emailId = "ammu@gmail.com";
        phoneNo = 9876543210L;
        age = 23;
        gender = "Female";
        otp = 5678;
        System.out.println("The email id is " + emailId);
        System.out.println("The phone no is " + phoneNo);
        System.out.println("The age is " + age);
        System.out.println("The gender is " + gender);
        System.out.println("The otp is " + otp);
    }
}