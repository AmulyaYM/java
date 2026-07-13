class WaterHeater {

    static boolean isOn;
    static int maxTemperature = 75;
    static int minTemperature = 30;
    static int currentTemperature = 30;

    public static void onOrOff() {
        if (isOn == false) {
            isOn = true;
            System.out.println("The Water Heater is ON");
        } else {
            isOn = false;
            System.out.println("The Water Heater is OFF");
        }
    }

    public static void increaseTemperature() {
        if (isOn == true) {
            if (currentTemperature < maxTemperature) {
                currentTemperature = currentTemperature + 1;
                System.out.println("The increased temperature is " + currentTemperature);
            } else {
                System.out.println("Maximum temperature reached");
            }
        } else {
            System.out.println("Turn ON the Water Heater");
        }
    }

    public static void decreaseTemperature() {
        if (isOn == true) {
            if (currentTemperature > minTemperature) {
                currentTemperature = currentTemperature - 1;
                System.out.println("The decreased temperature is " + currentTemperature);
            } else {
                System.out.println("Minimum temperature reached");
            }
        } else {
            System.out.println("Turn ON the Water Heater");
        }
    }

    public static void main(String[] args) {

        System.out.println("Main method started");

        onOrOff();

        increaseTemperature();
        increaseTemperature();
        increaseTemperature();
        increaseTemperature();
        increaseTemperature();
        decreaseTemperature();
        decreaseTemperature();
        onOrOff();
        increaseTemperature();
        decreaseTemperature();

        System.out.println("Main method ended");
    }
}