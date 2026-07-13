class Byjus {

    static String userName;
    static long phoneNo;
    static String password;
    static String confirmPassword;
    static String state;
    static String course;
    static String languagePreferred;

    public static void main(String bi[]) {

        userName = "Amulya";
        phoneNo = 9353517203L;
        password = "Amulya@123";
        confirmPassword = "Amulya@123";
        state = "Karnataka";
        course = "PCMB";
        languagePreferred = "English and Kannada";

        System.out.println("The user name is " + userName);
        System.out.println("The phone number is " + phoneNo);
        System.out.println("The password is " + password);
        System.out.println("The confirmed password is " + confirmPassword);
        System.out.println("The state is " + state);
        System.out.println("The course is " + course);
        System.out.println("The language preferred is " + languagePreferred);

        System.out.println("====================================================");
        System.out.println("The updated data is");

        userName = "Ammu";
        phoneNo = 9876543210L;
        password = "Ammu@123";
        confirmPassword = "Ammu@123";
        state = "Karnataka";
        course = "PUC Science";
        languagePreferred = "English";

        System.out.println("The user name is " + userName);
        System.out.println("The phone number is " + phoneNo);
        System.out.println("The password is " + password);
        System.out.println("The confirmed password is " + confirmPassword);
        System.out.println("The state is " + state);
        System.out.println("The course is " + course);
        System.out.println("The language preferred is " + languagePreferred);
    }
}