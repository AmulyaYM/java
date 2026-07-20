class MobileRecharge {

    static String serviceProvider;
    static String location;
    static String retailerName;
    static String customerName;
    static int customerAge;
    static String rechargePlan;
    static long mobileNumber;
    static String transactionId;

    public static boolean startMobileRecharge(String provider, String place, String retailer, String cName, int age, String plan,long mobileNo, String txnId) {

        boolean isStarted = false;

        boolean isServiceProviderValid = false;
        boolean isLocationValid = false;
        boolean isRetailerNameValid = false;
        boolean isCustomerNameValid = false;
        boolean isCustomerAgeValid = false;
        boolean isRechargePlanValid = false;
        boolean isMobileNumberValid = false;
        boolean isTransactionIdValid = false;

        if (provider != null) {
            serviceProvider = provider;
            isServiceProviderValid = true;
        } else
            System.out.println("Invalid Service Provider");

        if (place != null) {
            location = place;
            isLocationValid = true;
        } else
            System.out.println("Invalid Location");

        if (retailer != null) {
            retailerName = retailer;
            isRetailerNameValid = true;
        } else
            System.out.println("Invalid Retailer Name");

        if (cName != null) {
            customerName = cName;
            isCustomerNameValid = true;
        } else
            System.out.println("Invalid Customer Name");

        if (age > 0) {
            customerAge = age;
            isCustomerAgeValid = true;
        } else
            System.out.println("Invalid Customer Age");

        if (plan != null) {
            rechargePlan = plan;
            isRechargePlanValid = true;
        } else
            System.out.println("Invalid Recharge Plan");

        if (mobileNo != 0L) {
            mobileNumber = mobileNo;
            isMobileNumberValid = true;
        } else
            System.out.println("Invalid Mobile Number");

        if (txnId != null) {
            transactionId = txnId;
            isTransactionIdValid = true;
        } else
            System.out.println("Invalid Transaction ID");

        if (isServiceProviderValid == true &&
            isLocationValid == true &&
            isRetailerNameValid == true &&
            isCustomerNameValid == true &&
            isCustomerAgeValid == true &&
            isRechargePlanValid == true &&
            isMobileNumberValid == true &&
            isTransactionIdValid == true) {

            isStarted = true;
        }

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