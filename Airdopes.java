class Airdopes {

    public static String getBrand() {
        return "boAt";
    }

    public static String getColour() {
        return "Forest Sage";
    }

    public static String getEarPlacement() {
        return "In Ear";
    }

    public static String getFormFactor() {
        return "In Ear";
    }

    public static String getNoiseControl() {
        return "Environmental Noise Cancellation";
    }

    public static String getModelName() {
        return "Airdopes";
    }

    public static double getCustomerRating() {
        return 3.9;
    }

    public static int getCustomerReviews() {
        return 5546;
    }

    public static int getBatteryLife() {
        return 40;
    }

    public static String getBluetoothVersion() {
        return "5.4";
    }

    public static String getWaterResistanceLevel() {
        return "Water Resistant";
    }

    public static String getAudioDriverType() {
        return "Dynamic Driver";
    }

    public static String getFrequencyRange() {
        return "20Hz - 20,000Hz";
    }

    public static String getCompatibleDevices() {
        return "Cellphones, Tablets";
    }

    public static String getProductFeatures() {
        return "Quad Mics with ENx Technology, Powerful 13mm Drivers, Up to 40 hours Playback, BEAST Mode, ASAP Charge, IPX4 Water Resistance, Bluetooth v5.4";
    }

    public static int getItemWeight() {
        return 100;
    }

    public static void main(String air[]) {

        System.out.println("Features of Airdopes:");

        String brand = getBrand();
        System.out.println("Brand is " + brand);

        String colour = getColour();
        System.out.println("Colour is " + colour);

        String earPlacement = getEarPlacement();
        System.out.println("Ear Placement is " + earPlacement);

        String formFactor = getFormFactor();
        System.out.println("Form Factor is " + formFactor);

        String noiseControl = getNoiseControl();
        System.out.println("Noise Control is " + noiseControl);

        String modelName = getModelName();
        System.out.println("Model Name is " + modelName);

        double rating = getCustomerRating();
        System.out.println("Customer Rating is " + rating + " out of 5");

        int reviews = getCustomerReviews();
        System.out.println("Customer Reviews are " + reviews);

        int batteryLife = getBatteryLife();
        System.out.println("Battery Life is " + batteryLife + " Hours");

        String bluetoothVersion = getBluetoothVersion();
        System.out.println("Bluetooth Version is " + bluetoothVersion);

        String waterResistance = getWaterResistanceLevel();
        System.out.println("Water Resistance Level is " + waterResistance);

        String audioDriver = getAudioDriverType();
        System.out.println("Audio Driver Type is " + audioDriver);

        String frequencyRange = getFrequencyRange();
        System.out.println("Frequency Range is " + frequencyRange);

        String compatibleDevices = getCompatibleDevices();
        System.out.println("Compatible Devices are " + compatibleDevices);

        String features = getProductFeatures();
        System.out.println("Product Features are " + features);

        int itemWeight = getItemWeight();
        System.out.println("Item Weight is " + itemWeight + " Grams");
    }
}