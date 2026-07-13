class AirConditioner {

    static boolean isOn;
    static int maxTemperature = 30;
    static int minTemperature = 16;
    static int currentTemperature = 24;

    public static void onOrOff() {
        if (isOn == false) {
            isOn = true;
            System.out.println("Air Conditioner is ON");
        } else {
            isOn = false;
            System.out.println("Air Conditioner is OFF");
        }
    }

    public static void increaseTemperature() {
        if (isOn == true) {
            if (currentTemperature < maxTemperature) {
                currentTemperature = currentTemperature + 1;
                System.out.println("Current Temperature is " + currentTemperature + "°C");
            } else {
                System.out.println("Maximum Temperature Reached");
            }
        } else {
            System.out.println("Turn ON the Air Conditioner");
        }
    }

    public static void decreaseTemperature() {
        if (isOn == true) {
            if (currentTemperature > minTemperature) {
                currentTemperature = currentTemperature - 1;
                System.out.println("Current Temperature is " + currentTemperature + "°C");
            } else {
                System.out.println("Minimum Temperature Reached");
            }
        } else {
            System.out.println("Turn ON the Air Conditioner");
        }
    }

    public static void main(String args[]) {

        System.out.println("Main Started");
        System.out.println(isOn);

        onOrOff();

        decreaseTemperature();
        decreaseTemperature();

        increaseTemperature();
        increaseTemperature();
        increaseTemperature();

        onOrOff();

        System.out.println(isOn);

        onOrOff();

        System.out.println(isOn);

        System.out.println("Main Ended");
    }
}