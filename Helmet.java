class Helmet {

    public static String getColour() {
        return "Dull Black";
    }

    public static String getBrand() {
        return "Vega";
    }

    public static String getVehicleServiceType() {
        return "ALL TWO WHEELER VEHICLES";
    }

    public static int getItemWeight() {
        return 700;
    }

    public static String getMaterial() {
        return "Acrylonitrile Butadiene Styrene (ABS)";
    }

    public static String getModelName() {
        return "Helmet";
    }

    public static String getWarrantyDescription() {
        return "1 Year";
    }

    public static String getCountryOfOrigin() {
        return "India";
    }

    public static String getModelNumber() {
        return "ATOM-DK-M";
    }

    public static double getCustomerRating() {
        return 4.2;
    }

    public static int getCustomerReviews() {
        return 30020;
    }

    public static String getCompatibleVehicleType() {
        return "ALL TWO WHEELER VEHICLES";
    }

    public static String getSportType() {
        return "Motorcycling";
    }

    public static String getClosureType() {
        return "Buckle";
    }

    public static String getMaterialType() {
        return "Acrylonitrile Butadiene Styrene (ABS)";
    }

    public static String getFinishType() {
        return "Matte";
    }

    public static String getShellType() {
        return "Hard";
    }

    public static String getCertificateType() {
        return "IS";
    }

    public static String getSpecificationMet() {
        return "ISI Certified";
    }

    public static String getItemShape() {
        return "Oval";
    }

    public static String getStyle() {
        return "(M)57-58CM";
    }

    public static void main(String hel[]) {

        System.out.println("Features of Helmet:");

        String colour = getColour();
        System.out.println("Colour is " + colour);

        String brand = getBrand();
        System.out.println("Brand is " + brand);

        String vehicleServiceType = getVehicleServiceType();
        System.out.println("Vehicle Service Type is " + vehicleServiceType);

        int itemWeight = getItemWeight();
        System.out.println("Item Weight is " + itemWeight + " Grams");

        String material = getMaterial();
        System.out.println("Material is " + material);

        String modelName = getModelName();
        System.out.println("Model Name is " + modelName);

        String warranty = getWarrantyDescription();
        System.out.println("Warranty Description is " + warranty);

        String country = getCountryOfOrigin();
        System.out.println("Country of Origin is " + country);

        String modelNumber = getModelNumber();
        System.out.println("Model Number is " + modelNumber);

        double rating = getCustomerRating();
        System.out.println("Customer Rating is " + rating + " out of 5 Stars");

        int reviews = getCustomerReviews();
        System.out.println("Customer Reviews are " + reviews);

        String compatibleVehicle = getCompatibleVehicleType();
        System.out.println("Compatible Vehicle Type is " + compatibleVehicle);

        String sportType = getSportType();
        System.out.println("Sport Type is " + sportType);

        String closureType = getClosureType();
        System.out.println("Closure Type is " + closureType);

        String materialType = getMaterialType();
        System.out.println("Material Type is " + materialType);

        String finishType = getFinishType();
        System.out.println("Finish Type is " + finishType);

        String shellType = getShellType();
        System.out.println("Shell Type is " + shellType);

        String certificateType = getCertificateType();
        System.out.println("Certificate Type is " + certificateType);

        String specification = getSpecificationMet();
        System.out.println("Specification Met is " + specification);

        String itemShape = getItemShape();
        System.out.println("Item Shape is " + itemShape);

        String style = getStyle();
        System.out.println("Style is " + style);
    }
}