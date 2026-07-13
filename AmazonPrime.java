class AmazonPrime{
		static String userName;
		static String email;
		static String password;
		static String confirmPassword;
		static long mobileNo;
		static String membershipPlan;
		static String preferredLanguage;
		static String paymentMethod;
		
    public static void main(String amazon[]){
        userName = "Amulya";
        email = "amulya@gmail.com";
        password = "Amulya@123";
        confirmPassword = "Amulya@123";
        mobileNo = 9353517203L;
        membershipPlan = "Prime Annual";
        preferredLanguage = "English";
        paymentMethod = "UPI";
		
        System.out.println("The user name is " + userName);
        System.out.println("The email is " + email);
        System.out.println("The password is " + password);
        System.out.println("The confirmed password is " + confirmPassword);
        System.out.println("The mobile number is " + mobileNo);
        System.out.println("The membership plan is " + membershipPlan);
        System.out.println("The preferred language is " + preferredLanguage);
        System.out.println("The payment method is " + paymentMethod);
		System.out.println("=========================================================================");
		
		System.out.println("The updated data is ");
		
		userName = "Ammu";
        email = "ammu@gmail.com";
        password = "Ammu@123";
        confirmPassword = "Ammu@123";
        mobileNo = 9353517203L;
        membershipPlan = "Prime Annual";
        preferredLanguage = "English";
        paymentMethod = "UPI";
		
		System.out.println("The user name is " + userName);
        System.out.println("The email is " + email);
        System.out.println("The password is " + password);
        System.out.println("The confirmed password is " + confirmPassword);
        System.out.println("The mobile number is " + mobileNo);
        System.out.println("The membership plan is " + membershipPlan);
        System.out.println("The preferred language is " + preferredLanguage);
        System.out.println("The payment method is " + paymentMethod);
    }
}