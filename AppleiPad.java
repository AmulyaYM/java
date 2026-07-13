class AppleiPad {

    public static String getBrand() {
        return "Apple";
    }

    public static String getModelName() {
        return "iPad (A16, 2025)";
    }

    public static String getMemoryStorageCapacity() {
        return "128 GB";
    }

    public static int getScreenSize() {
        return 11;
    }

    public static String getDisplayResolution() {
        return "2360x1640 Pixels";
    }

    public static int getModelYear() {
        return 2025;
    }

    public static String getOperatingSystem() {
        return "iPadOS";
    }

    public static String getColour() {
        return "Silver";
    }

    public static double getCustomerRating() {
        return 4.6;
    }

    public static int getCustomerReviews() {
        return 1673;
    }

    public static String getProcessorBrand() {
        return "Apple";
    }

    public static String getBatteryPower() {
        return "28.93 Watt Hours";
    }

    public static String getDisplayType() {
        return "Liquid Retina Display";
    }

    public static int getDisplayRefreshRate() {
        return 60;
    }

    public static String getRearCameraResolution() {
        return "12 MP";
    }

    public static String getVideoCaptureResolution() {
        return "4K UHD 2160p";
    }

    public static double getItemWeight() {
        return 0.48;
    }

    public static void main(String apple[]) {

        System.out.println("Features of Apple iPad:");

        String brand = getBrand();
        System.out.println("Brand is " + brand);

        String modelName = getModelName();
        System.out.println("Model Name is " + modelName);

        String memory = getMemoryStorageCapacity();
        System.out.println("Memory Storage Capacity is " + memory);

        int screenSize = getScreenSize();
        System.out.println("Screen Size is " + screenSize + " Inches");

        String resolution = getDisplayResolution();
        System.out.println("Display Resolution is " + resolution);

        int modelYear = getModelYear();
        System.out.println("Model Year is " + modelYear);

        String operatingSystem = getOperatingSystem();
        System.out.println("Operating System is " + operatingSystem);

        String colour = getColour();
        System.out.println("Colour is " + colour);

        double rating = getCustomerRating();
        System.out.println("Customer Rating is " + rating + " out of 5 Stars");

        int reviews = getCustomerReviews();
        System.out.println("Customer Reviews are " + reviews);

        String processor = getProcessorBrand();
        System.out.println("Processor Brand is " + processor);

        String battery = getBatteryPower();
        System.out.println("Battery Power is " + battery);

        String displayType = getDisplayType();
        System.out.println("Display Type is " + displayType);

        int refreshRate = getDisplayRefreshRate();
        System.out.println("Display Refresh Rate is " + refreshRate + " Hz");

        String camera = getRearCameraResolution();
        System.out.println("Rear Camera Resolution is " + camera);

        String video = getVideoCaptureResolution();
        System.out.println("Video Capture Resolution is " + video);

        double weight = getItemWeight();
        System.out.println("Item Weight is " + weight + " Kilograms");
    }
}