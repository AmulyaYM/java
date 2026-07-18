class MobileRecharge {

    static String serviceProvider;
    static String location;
    static String retailerName;
    static String customerName;
    static int customerAge;
    static String rechargePlan;
    static long mobileNumber;
    static String transactionId;

    public static boolean startMobileRecharge(String provider, String place,String retailer, String cName, int age, String plan,long mobileNo, String txnId) {

        boolean isStarted = false;

        serviceProvider = provider;
        location = place;
        retailerName = retailer;
        customerName = cName;
        customerAge = age;
        rechargePlan = plan;
        mobileNumber = mobileNo;
        transactionId = txnId;

        isStarted = true;
        return isStarted;
    }

    public static void getMobileRecharge() {

        System.out.println("Service Provider : " + serviceProvider);
        System.out.println("Location : " + location);
        System.out.println("Retailer Name : " + retailerName);
        System.out.println("Customer Name : " + customerName);
        System.out.println("Customer Age : " + customerAge);
        System.out.println("Recharge Plan : " + rechargePlan);
        System.out.println("Mobile Number : " + mobileNumber);
        System.out.println("Transaction ID : " + transactionId);
    }
}