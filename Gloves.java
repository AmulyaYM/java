class Gloves {

    public static String getMaterial() {
        return "Latex, Rubber";
    }

    public static String getBrand() {
        return "F8WARES";
    }

    public static String getSize() {
        return "L (Pack of 1)";
    }

    public static String getColour() {
        return "Yellow";
    }

    public static String getSpecialFeature() {
        return "Waterproof";
    }

    public static String getAgeRangeDescription() {
        return "Adult";
    }

    public static String getCountryOfOrigin() {
        return "India";
    }

    public static String getModelName() {
        return "F8W-GARDENGLOVES-LONG";
    }

    public static int getItemWeight() {
        return 200;
    }

    public static double getCustomerRating() {
        return 4.1;
    }

    public static int getCustomerReviews() {
        return 1152;
    }

    public static String getItemDimensions() {
        return "25 x 229 x 356 Millimeters";
    }

    public static double getItemThickness() {
        return 0.6;
    }

    public static String getReusability() {
        return "Reusable";
    }

    public static boolean isWaterproof() {
        return true;
    }

    public static String getHandOrientation() {
        return "Ambidextrous";
    }

    public static String getWaterResistanceLevel() {
        return "Waterproof";
    }

    public static String getFitType() {
        return "Regular";
    }

    public static String getClosureType() {
        return "Pull On";
    }

    public static String getRecommendedUsesForProduct() {
        return "Construction, Laundry, Painting, Tattoo";
    }

    public static void main(String glo[]) {

        System.out.println("Features of Gloves:");

        String material = getMaterial();
        System.out.println("Material is " + material);

        String brand = getBrand();
        System.out.println("Brand is " + brand);

        String size = getSize();
        System.out.println("Size is " + size);

        String colour = getColour();
        System.out.println("Colour is " + colour);

        String specialFeature = getSpecialFeature();
        System.out.println("Special Feature is " + specialFeature);

        String ageRange = getAgeRangeDescription();
        System.out.println("Age Range is " + ageRange);

        String country = getCountryOfOrigin();
        System.out.println("Country of Origin is " + country);

        String modelName = getModelName();
        System.out.println("Model Name is " + modelName);

        int weight = getItemWeight();
        System.out.println("Item Weight is " + weight + " Grams");

        double rating = getCustomerRating();
        System.out.println("Customer Rating is " + rating + " out of 5 Stars");

        int reviews = getCustomerReviews();
        System.out.println("Customer Reviews are " + reviews);

        String dimensions = getItemDimensions();
        System.out.println("Item Dimensions are " + dimensions);

        double thickness = getItemThickness();
        System.out.println("Item Thickness is " + thickness + " Millimetres");

        String reusability = getReusability();
        System.out.println("Reusability is " + reusability);

        boolean waterproof = isWaterproof();
        System.out.println("Waterproof: " + waterproof);

        String handOrientation = getHandOrientation();
        System.out.println("Hand Orientation is " + handOrientation);

        String waterResistance = getWaterResistanceLevel();
        System.out.println("Water Resistance Level is " + waterResistance);

        String fitType = getFitType();
        System.out.println("Fit Type is " + fitType);

        String closureType = getClosureType();
        System.out.println("Closure Type is " + closureType);

        String uses = getRecommendedUsesForProduct();
        System.out.println("Recommended Uses are " + uses);
    }
}