class RealEstate {

    static String companyName;
    static String location;
    static String agentName;
    static String customerName;
    static int customerAge;
    static String propertyType;
    static long contactNumber;
    static String propertyId;

    public static boolean startRealEstate(String cName, String place, String agent,String custName, int age, String type,long contact, String pId) {

        boolean isStarted = false;

        boolean isCompanyNameValid = false;
        boolean isLocationValid = false;
        boolean isAgentNameValid = false;
        boolean isCustomerNameValid = false;
        boolean isCustomerAgeValid = false;
        boolean isPropertyTypeValid = false;
        boolean isContactNumberValid = false;
        boolean isPropertyIdValid = false;

        if (cName != null) {
            companyName = cName;
            isCompanyNameValid = true;
        } else
            System.out.println("Invalid Company Name");

        if (place != null) {
            location = place;
            isLocationValid = true;
        } else
            System.out.println("Invalid Location");

        if (agent != null) {
            agentName = agent;
            isAgentNameValid = true;
        } else
            System.out.println("Invalid Agent Name");

        if (custName != null) {
            customerName = custName;
            isCustomerNameValid = true;
        } else
            System.out.println("Invalid Customer Name");

        if (age > 0) {
            customerAge = age;
            isCustomerAgeValid = true;
        } else
            System.out.println("Invalid Customer Age");

        if (type != null) {
            propertyType = type;
            isPropertyTypeValid = true;
        } else
            System.out.println("Invalid Property Type");

        if (contact != 0L) {
            contactNumber = contact;
            isContactNumberValid = true;
        } else
            System.out.println("Invalid Contact Number");

        if (pId != null) {
            propertyId = pId;
            isPropertyIdValid = true;
        } else
            System.out.println("Invalid Property ID");

        if (isCompanyNameValid == true &&
            isLocationValid == true &&
            isAgentNameValid == true &&
            isCustomerNameValid == true &&
            isCustomerAgeValid == true &&
            isPropertyTypeValid == true &&
            isContactNumberValid == true &&
            isPropertyIdValid == true) {

            isStarted = true;
        }

        return isStarted;
    }

    public static void getRealEstate() {

        System.out.println("Company Name : " + companyName);
        System.out.println("Location : " + location);
        System.out.println("Agent Name : " + agentName);
        System.out.println("Customer Name : " + customerName);
        System.out.println("Customer Age : " + customerAge);
        System.out.println("Property Type : " + propertyType);
        System.out.println("Contact Number : " + contactNumber);
        System.out.println("Property ID : " + propertyId);
    }
}