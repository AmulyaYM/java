class Myntra {
    static String userName = "Amulya";
    static String email = "amulya@gmail.com";
    static String password = "Amulya@123";
    static String confirmPassword = "Amulya@123";
    static long mobileNo = 9353517203L;
    static String gender = "Female";
    static String favoriteBrand = "H&M";
    static String paymentMethod = "UPI";
    public static void main(String myn[]) {
        System.out.println("The user name is " + userName);
        System.out.println("The email is " + email);
        System.out.println("The password is " + password);
        System.out.println("The confirmed password is " + confirmPassword);
        System.out.println("The mobile number is " + mobileNo);
        System.out.println("The gender is " + gender);
        System.out.println("The favorite brand is " + favoriteBrand);
        System.out.println("The payment method is " + paymentMethod);
        System.out.println("==================================================");
        System.out.println("The updated data is");
        userName = "Ammu";
        email = "ammu@gmail.com";
        password = "Ammu@123";
        confirmPassword = "Ammu@123";
        mobileNo = 9876543210L;
        favoriteBrand = "Zara";
        paymentMethod = "Credit Card";
        System.out.println("The user name is " + userName);
        System.out.println("The email is " + email);
        System.out.println("The password is " + password);
        System.out.println("The confirmed password is " + confirmPassword);
        System.out.println("The mobile number is " + mobileNo);
        System.out.println("The gender is " + gender);
        System.out.println("The favorite brand is " + favoriteBrand);
        System.out.println("The payment method is " + paymentMethod);
    }
}