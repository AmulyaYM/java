class BookMyShow {

    static String userName = "Amulya";
    static String email = "amulyabedag@gmail.com";
    static String password = "Amulya@123";
    static String confirmPassword = "Amulya@123";
    static long mobileNo = 9353517203L;
    static String city = "Bengaluru";
    static String favoriteGenre = "Comedy";
    static String paymentMethod = "UPI";

    public static void main(String book[]) {

        System.out.println("The user name is " + userName);
        System.out.println("The email is " + email);
        System.out.println("The password is " + password);
        System.out.println("The confirmed password is " + confirmPassword);
        System.out.println("The mobile no is " + mobileNo);
        System.out.println("The city of the user is " + city);
        System.out.println("The favorite genre is " + favoriteGenre);
        System.out.println("The method of payment is " + paymentMethod);

        System.out.println("==================================================");
		
        System.out.println("The updated data is");

        userName = "Ammu";
        email = "ammu@gmail.com";
        favoriteGenre = "Action";
        city = "Mysuru";

        System.out.println("The user name is " + userName);
        System.out.println("The email is " + email);
        System.out.println("The city of the user is " + city);
        System.out.println("The favorite genre is " + favoriteGenre);
    }
}