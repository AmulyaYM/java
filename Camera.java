class Camera {

    static boolean isOn;
    static int maxZoom = 10;
    static int minZoom = 1;
    static int currentZoom = 1;

    public static void onOrOff() {
        if (isOn == false) {
            isOn = true;
            System.out.println("The Camera is ON");
        } else {
            isOn = false;
            System.out.println("The Camera is OFF");
        }
    }

    public static void increaseZoom() {
        if (isOn == true) {
            if (currentZoom < maxZoom) {
                currentZoom = currentZoom + 1;
                System.out.println("The increased zoom is " + currentZoom);
            } else {
                System.out.println("Maximum zoom reached");
            }
        } else {
            System.out.println("Turn ON the Camera");
        }
    }

    public static void decreaseZoom() {
        if (isOn == true) {
            if (currentZoom > minZoom) {
                currentZoom = currentZoom - 1;
                System.out.println("The decreased zoom is " + currentZoom);
            } else {
                System.out.println("Minimum zoom reached");
            }
        } else {
            System.out.println("Turn ON the Camera");
        }
    }

    public static void main(String[] args) {

        System.out.println("Main method started");

        onOrOff();
        increaseZoom();
        increaseZoom();
        increaseZoom();
        increaseZoom();
        decreaseZoom();
        decreaseZoom();
        onOrOff();
        increaseZoom();
        decreaseZoom();

        System.out.println("Main method ended");
    }
}