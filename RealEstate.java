class RealEstate {

    static String companyName;
    static String location;
    static String agentName;
    static String customerName;
    static int customerAge;
    static String propertyType;
    static long contactNumber;
    static String propertyId;

    public static boolean startRealEstate(String cName, String place, String agent, String custName, int age, String type, long contact, String pId) {

        boolean isStarted = false;

        companyName = cName;
        location = place;
        agentName = agent;
        customerName = custName;
        customerAge = age;
        propertyType = type;
        contactNumber = contact;
        propertyId = pId;

        isStarted = true;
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