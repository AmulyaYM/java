class Crusher{
    public static String getBrand() {
        return "Frabble Kitchen";
    }

    public static String getColour() {
        return "Garlic Press(Silver)";
    }

    public static String getSpecialFeature() {
        return "Easy to Clean, Manual, Rust Resistant";
    }

    public static String getProductDimensions() {
        return "20D x 7W x 5H Centimeters";
    }

    public static String getMaterial() {
        return "Zinc";
    }

    public static String getModelName() {
        return "FK-HEAVYDUTY-LEMONSQUEEZER-SILVER";
    }

    public static int getManufactureYear() {
        return 2026;
    }

    public static String getIncludedComponents() {
        return "Lemon Squeezer";
    }

    public static double getCustomerRating() {
        return 4.0;
    }

    public static int getCustomerReviews() {
        return 379;
    }

    public static String getPowerSourceType() {
        return "Manual";
    }

    public static String getBladeMaterial() {
        return "Zinc Alloy, Stainless Steel";
    }

    public static boolean isDishwasherSafe() {
        return true;
    }

    public static int getItemWeight() {
        return 300;
    }

    public static String getFinishType() {
        return "Brushed";
    }

    public static void main(String crush[]) {

        System.out.println("Features of Crusher:");

        String brand = getBrand();
        System.out.println("Brand is " + brand);

        String colour = getColour();
        System.out.println("Colour is " + colour);

        String specialFeature = getSpecialFeature();
        System.out.println("Special Feature is " + specialFeature);

        String dimensions = getProductDimensions();
        System.out.println("Product Dimensions are " + dimensions);

        String material = getMaterial();
        System.out.println("Material is " + material);

        String modelName = getModelName();
        System.out.println("Model Name is " + modelName);

        int year = getManufactureYear();
        System.out.println("Manufacture Year is " + year);

        String components = getIncludedComponents();
        System.out.println("Included Components are " + components);

        double rating = getCustomerRating();
        System.out.println("Customer Rating is " + rating + " out of 5 Stars");

        int reviews = getCustomerReviews();
        System.out.println("Customer Reviews are " + reviews);

        String powerSource = getPowerSourceType();
        System.out.println("Power Source Type is " + powerSource);

        String bladeMaterial = getBladeMaterial();
        System.out.println("Blade Material is " + bladeMaterial);

        boolean dishwasherSafe = isDishwasherSafe();
        System.out.println("Dishwasher Safe: " + dishwasherSafe);

        int weight = getItemWeight();
        System.out.println("Item Weight is " + weight + " Grams");

        String finish = getFinishType();
        System.out.println("Finish Type is " + finish);
    }
}