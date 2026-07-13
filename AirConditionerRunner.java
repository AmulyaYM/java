   class AirConditionerRunner{
   public static void main(String air[]) {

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