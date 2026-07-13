class Instagram {
		static String userName = "amulya";
		static long phoneNo = 9353517203L;
		static String password = "Amulya@123";
		static String confirmPassword = "Amulya@123";
    public static void main(String insta[]) {
        System.out.println("The user name is " + userName);
        System.out.println("The phone no is " + phoneNo);
        System.out.println("The password is " + password);
        System.out.println("The confirmed password is " + confirmPassword);
        System.out.println("==================================================");
        System.out.println("The updated data is");
        userName = "ammu";
        phoneNo = 9876543210L;
        password = "Ammu@123";
        confirmPassword = "Ammu@123";
        System.out.println("The user name is " + userName);
        System.out.println("The phone no is " + phoneNo);
        System.out.println("The password is " + password);
        System.out.println("The confirmed password is " + confirmPassword);
    }
}