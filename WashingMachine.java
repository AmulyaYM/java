class WashingMachine {

    static boolean isOn;
    static int maxTimer = 60;
    static int minTimer = 10;
    static int currentTimer = 10;

    public static void onOrOff() {
        if (isOn == false) {
            isOn = true;
            System.out.println("The Washing Machine is ON");
        } else {
            isOn = false;
            System.out.println("The Washing Machine is OFF");
        }
    }

    public static void increaseTimer() {
        if (isOn == true) {
            if (currentTimer < maxTimer) {
                currentTimer = currentTimer + 1;
                System.out.println("The increased timer is " + currentTimer);
            } else {
                System.out.println("Maximum timer reached");
            }
        } else {
            System.out.println("Turn ON the Washing Machine");
        }
    }

    public static void decreaseTimer() {
        if (isOn == true) {
            if (currentTimer > minTimer) {
                currentTimer = currentTimer - 1;
                System.out.println("The decreased timer is " + currentTimer);
            } else {
                System.out.println("Minimum timer reached");
            }
        } else {
            System.out.println("Turn ON the Washing Machine");
        }
    }

    public static void main(String[] args) {

        System.out.println("Main method started");

        onOrOff();
        increaseTimer();
        increaseTimer();
        increaseTimer();
        increaseTimer();
        increaseTimer();
        decreaseTimer();
        decreaseTimer();
        onOrOff();
        increaseTimer();
        decreaseTimer();

        System.out.println("Main method ended");
    }
}