class Swiggy {
		static String userName = "Amulya";
		static long mobileNo = 9353517203L;
		static String email = "amulya@gmail.com";
		static String password = "Amulya@123";
		static String confirmPassword = "Amulya@123";
		static String location = "Bengaluru";
		static String favoriteFood = "Masala Dosa and Idli";
		static String paymentMethod = "UPI";
    public static void main(String swi[]) {
        System.out.println("The user name is " + userName);
        System.out.println("The mobile number is " + mobileNo);
        System.out.println("The email is " + email);
        System.out.println("The password is " + password);
        System.out.println("The confirmed password is " + confirmPassword);
        System.out.println("The location is " + location);
        System.out.println("The favorite food is " + favoriteFood);
        System.out.println("The payment method is " + paymentMethod);

        System.out.println("==================================================");
        System.out.println("The updated data is");

        userName = "Ammu";
        mobileNo = 9876543210L;
        email = "ammu@gmail.com";
        password = "Ammu@123";
        confirmPassword = "Ammu@123";
        location = "Mysuru";
        favoriteFood = "Biryani";
        paymentMethod = "Credit Card";
        System.out.println("The user name is " + userName);
        System.out.println("The mobile number is " + mobileNo);
        System.out.println("The email is " + email);
        System.out.println("The password is " + password);
        System.out.println("The confirmed password is " + confirmPassword);
        System.out.println("The location is " + location);
        System.out.println("The favorite food is " + favoriteFood);
        System.out.println("The payment method is " + paymentMethod);
    }
}