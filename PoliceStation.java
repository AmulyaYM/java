class PoliceStation {

    static String stationName;
    static String location;
    static String inspectorName;
    static String complainantName;
    static int complainantAge;
    static String complaintType;
    static long contactNumber;
    static int caseNumber;

    public static boolean startPoliceStation(String sName, String place, String iName,String cName, int age, String complaint,long contact, int caseNo) {

        boolean isStarted = false;

        stationName = sName;
        location = place;
        inspectorName = iName;
        complainantName = cName;
        complainantAge = age;
        complaintType = complaint;
        contactNumber = contact;
        caseNumber = caseNo;

        isStarted = true;
        return isStarted;
    }

    public static void getPoliceStation() {

        System.out.println("Station Name : " + stationName);
        System.out.println("Location : " + location);
        System.out.println("Inspector Name : " + inspectorName);
        System.out.println("Complainant Name : " + complainantName);
        System.out.println("Complainant Age : " + complainantAge);
        System.out.println("Complaint Type : " + complaintType);
        System.out.println("Contact Number : " + contactNumber);
        System.out.println("Case Number : " + caseNumber);
    }
}