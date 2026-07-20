class Gym {

    static String gymName;
    static String location;
    static String trainerName;
    static String memberName;
    static int memberAge;
    static String workoutPlan;
    static long contactNumber;
    static int membershipId;

    public static boolean startGym(String gName, String place, String trainer,String mName, int age, String plan,long contact, int memberId) {

        boolean isStarted = false;

        boolean isGymNameValid = false;
        boolean isLocationValid = false;
        boolean isTrainerNameValid = false;
        boolean isMemberNameValid = false;
        boolean isMemberAgeValid = false;
        boolean isWorkoutPlanValid = false;
        boolean isContactNumberValid = false;
        boolean isMembershipIdValid = false;

        if (gName != null) {
            gymName = gName;
            isGymNameValid = true;
        } else
            System.out.println("Invalid Gym Name");

        if (place != null) {
            location = place;
            isLocationValid = true;
        } else
            System.out.println("Invalid Location");

        if (trainer != null) {
            trainerName = trainer;
            isTrainerNameValid = true;
        } else
            System.out.println("Invalid Trainer Name");

        if (mName != null) {
            memberName = mName;
            isMemberNameValid = true;
        } else
            System.out.println("Invalid Member Name");

        if (age > 0) {
            memberAge = age;
            isMemberAgeValid = true;
        } else
            System.out.println("Invalid Member Age");

        if (plan != null) {
            workoutPlan = plan;
            isWorkoutPlanValid = true;
        } else
            System.out.println("Invalid Workout Plan");

        if (contact != 0L) {
            contactNumber = contact;
            isContactNumberValid = true;
        } else
            System.out.println("Invalid Contact Number");

        if (memberId > 0) {
            membershipId = memberId;
            isMembershipIdValid = true;
        } else
            System.out.println("Invalid Membership ID");

        if (isGymNameValid == true &&
            isLocationValid == true &&
            isTrainerNameValid == true &&
            isMemberNameValid == true &&
            isMemberAgeValid == true &&
            isWorkoutPlanValid == true &&
            isContactNumberValid == true &&
            isMembershipIdValid == true) {

            isStarted = true;
        }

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