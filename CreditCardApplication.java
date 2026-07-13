class CreditCardApplication {

    static String applicantName = "Amulya";
    static int age = 22;
    static long mobileNo = 9353517203L;
    static String occupation = "Student";
    static double annualIncome = 300000.00;
    static String cardType = "Platinum Card";

    public static void main(String card[]) {

        System.out.println("The applicant name is " + applicantName);
        System.out.println("The age of the applicant is " + age);
        System.out.println("The mobile no is " + mobileNo);
        System.out.println("The occupation of the applicant is " + occupation);
        System.out.println("The annual income is " + annualIncome);
        System.out.println("The type of card applicant wants is " + cardType);

        System.out.println("==================================================");
        System.out.println("The updated data is");

        applicantName = "Ammu";
        age = 23;
        occupation = "Software Engineer";
        annualIncome = 600000.00;
        cardType = "Gold Card";

        System.out.println("The applicant name is " + applicantName);
        System.out.println("The age of the applicant is " + age);
        System.out.println("The mobile no is " + mobileNo);
        System.out.println("The occupation of the applicant is " + occupation);
        System.out.println("The annual income is " + annualIncome);
        System.out.println("The type of card applicant wants is " + cardType);
    }
}