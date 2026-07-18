class Gym {

    static String gymName;
    static String location;
    static String trainerName;
    static String memberName;
    static int memberAge;
    static String workoutPlan;
    static long contactNumber;
    static int membershipId;

    public static boolean startGym(String gName, String place, String trainer, String mName, int age, String plan, long contact, int memberId) {

        boolean isStarted = false;

        gymName = gName;
        location = place;
        trainerName = trainer;
        memberName = mName;
        memberAge = age;
        workoutPlan = plan;
        contactNumber = contact;
        membershipId = memberId;

        isStarted = true;
        return isStarted;
    }

    public static void getGym() {

        System.out.println("Gym Name : " + gymName);
        System.out.println("Location : " + location);
        System.out.println("Trainer Name : " + trainerName);
        System.out.println("Member Name : " + memberName);
        System.out.println("Member Age : " + memberAge);
        System.out.println("Workout Plan : " + workoutPlan);
        System.out.println("Contact Number : " + contactNumber);
        System.out.println("Membership ID : " + membershipId);
    }
}