class Grinder {

    static boolean isOn;
    static int maxSpeed = 5;
    static int minSpeed = 1;
    static int currentSpeed = 1;

    public static void onOrOff() {
        if (isOn == false) {
            isOn = true;
            System.out.println("The Grinder is ON");
        } else {
            isOn = false;
            System.out.println("The Grinder is OFF");
        }
    }

    public static void increaseSpeed() {
        if (isOn == true) {
            if (currentSpeed < maxSpeed) {
                currentSpeed = currentSpeed + 1;
                System.out.println("The increased speed is " + currentSpeed);
            } else {
                System.out.println("Maximum speed reached");
            }
        } else {
            System.out.println("Turn ON the Grinder");
        }
    }

    public static void decreaseSpeed() {
        if (isOn == true) {
            if (currentSpeed > minSpeed) {
                currentSpeed = currentSpeed - 1;
                System.out.println("The decreased speed is " + currentSpeed);
            } else {
                System.out.println("Minimum speed reached");
            }
        } else {
            System.out.println("Turn ON the Grinder");
        }
    }

    public static void main(String[] args) {

        System.out.println("Main method started");

        onOrOff();
        increaseSpeed();
        increaseSpeed();
        increaseSpeed();
        increaseSpeed();
        decreaseSpeed();
        decreaseSpeed();
        onOrOff();
        increaseSpeed();
        decreaseSpeed();

        System.out.println("Main method ended");
    }
}