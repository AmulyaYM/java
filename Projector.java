class Projector {

    static boolean isOn;
    static int maxBrightness = 10;
    static int minBrightness = 1;
    static int currentBrightness = 1;

    public static void onOrOff() {
        if (isOn == false) {
            isOn = true;
            System.out.println("The Projector is ON");
        } else {
            isOn = false;
            System.out.println("The Projector is OFF");
        }
    }

    public static void increaseBrightness() {
        if (isOn == true) {
            if (currentBrightness < maxBrightness) {
                currentBrightness = currentBrightness + 1;
                System.out.println("The increased brightness is " + currentBrightness);
            } else {
                System.out.println("Maximum brightness reached");
            }
        } else {
            System.out.println("Turn ON the Projector");
        }
    }

    public static void decreaseBrightness() {
        if (isOn == true) {
            if (currentBrightness > minBrightness) {
                currentBrightness = currentBrightness - 1;
                System.out.println("The decreased brightness is " + currentBrightness);
            } else {
                System.out.println("Minimum brightness reached");
            }
        } else {
            System.out.println("Turn ON the Projector");
        }
    }

    public static void main(String[] args) {

        System.out.println("Main method started");

        onOrOff();
        increaseBrightness();
        increaseBrightness();
        increaseBrightness();
        increaseBrightness();
        increaseBrightness();
        decreaseBrightness();
        decreaseBrightness();
        onOrOff();
        increaseBrightness();
        decreaseBrightness();

        System.out.println("Main method ended");
    }
}