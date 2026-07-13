class Microwave {

    static boolean isOn;
    static int maxTime = 30;
    static int minTime = 5;
    static int currentTime = 5;

    public static void onOrOff() {
        if (isOn == false) {
            isOn = true;
            System.out.println("The microwave is on");
        } else {
            isOn = false;
            System.out.println("The microwave is off");
        }
    }

    public static void increaseTime() {
        if (isOn == true) {
            if (currentTime < maxTime) {
                currentTime = currentTime + 1;
                System.out.println("The increased time is " + currentTime);
            } else {
                System.out.println("Max time reached");
            }
        } else {
            System.out.println("Turn on the microwave");
        }
    }

    public static void decreaseTime() {
        if (isOn == true) {
            if (currentTime > minTime) {
                currentTime = currentTime - 1;
                System.out.println("The decreased time is " + currentTime);
            } else {
                System.out.println("Min time reached");
            }
        } else {
            System.out.println("Turn on the microwave");
        }
    }

    public static void main(String[] food) {

        System.out.println("Main method started");

        onOrOff();

        increaseTime();
        increaseTime();
        increaseTime();
        increaseTime();
        increaseTime();
        increaseTime();

        decreaseTime();

        onOrOff();

        increaseTime();
        decreaseTime();

        System.out.println("Main method ended");
    }
}