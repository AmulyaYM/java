class IronBox {

    static boolean isOn;
    static int maxHeat = 10;
    static int minHeat = 1;
    static int currentHeat = 1;

    public static void onOrOff() {
        if (isOn == false) {
            isOn = true;
            System.out.println("The Iron Box is ON");
        } else {
            isOn = false;
            System.out.println("The Iron Box is OFF");
        }
    }

    public static void increaseHeat() {
        if (isOn == true) {
            if (currentHeat < maxHeat) {
                currentHeat = currentHeat + 1;
                System.out.println("The increased heat is " + currentHeat);
            } else {
                System.out.println("Maximum heat reached");
            }
        } else {
            System.out.println("Turn ON the Iron Box");
        }
    }

    public static void decreaseHeat() {
        if (isOn == true) {
            if (currentHeat > minHeat) {
                currentHeat = currentHeat - 1;
                System.out.println("The decreased heat is " + currentHeat);
            } else {
                System.out.println("Minimum heat reached");
            }
        } else {
            System.out.println("Turn ON the Iron Box");
        }
    }

    public static void main(String[] args) {

        System.out.println("Main method started");

        onOrOff();
        increaseHeat();
        increaseHeat();
        increaseHeat();
        increaseHeat();
        increaseHeat();
        decreaseHeat();
        decreaseHeat();
        onOrOff();
        increaseHeat();
        decreaseHeat();

        System.out.println("Main method ended");
    }
}