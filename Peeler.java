class Peeler {

    public static String getBrand() {
        return "GANESH";
    }

    public static String getRecommendedUsesForProduct() {
        return "Fruit, Vegetable";
    }

    public static String getColour() {
        return "Color May Vary";
    }

    public static String getSpecificUsesForProduct() {
        return "Vegetable";
    }

    public static String getProductDimensions() {
        return "10L x 10W Millimeters";
    }

    public static String getModelName() {
        return "Ganesh Classic Stainless Steel Peeler Kitchen Tool For Home & Professional Use";
    }

    public static String getManufacturer() {
        return "Ganesh";
    }

    public static String getModelNumber() {
        return "Classic Peeler";
    }

    public static String getCountryOfOrigin() {
        return "India";
    }

    public static int getUnitCount() {
        return 1;
    }

    public static String getIncludedComponents() {
        return "Classic Peeler";
    }

    public static String getOperationMode() {
        return "Manual";
    }

    public static String getBladeEdge() {
        return "Serrated";
    }

    public static int getNumberOfBlades() {
        return 2;
    }

    public static String getHandleMaterial() {
        return "Stainless Steel";
    }

    public static String getBladeMaterial() {
        return "Stainless Steel";
    }

    public static String getEnclosureMaterial() {
        return "Stainless Steel";
    }

    public static String getStyle() {
        return "Traditional";
    }

    public static void main(String peel[]) {

        System.out.println("Features of Peeler:");

        String brand = getBrand();
        System.out.println("Brand is " + brand);

        String recommendedUses = getRecommendedUsesForProduct();
        System.out.println("Recommended Uses are " + recommendedUses);

        String colour = getColour();
        System.out.println("Colour is " + colour);

        String specificUses = getSpecificUsesForProduct();
        System.out.println("Specific Uses are " + specificUses);

        String dimensions = getProductDimensions();
        System.out.println("Product Dimensions are " + dimensions);

        String modelName = getModelName();
        System.out.println("Model Name is " + modelName);

        String manufacturer = getManufacturer();
        System.out.println("Manufacturer is " + manufacturer);

        String modelNumber = getModelNumber();
        System.out.println("Model Number is " + modelNumber);

        String country = getCountryOfOrigin();
        System.out.println("Country of Origin is " + country);

        int unitCount = getUnitCount();
        System.out.println("Unit Count is " + unitCount);

        String components = getIncludedComponents();
        System.out.println("Included Components are " + components);

        String operationMode = getOperationMode();
        System.out.println("Operation Mode is " + operationMode);

        String bladeEdge = getBladeEdge();
        System.out.println("Blade Edge is " + bladeEdge);

        int blades = getNumberOfBlades();
        System.out.println("Number of Blades is " + blades);

        String handleMaterial = getHandleMaterial();
        System.out.println("Handle Material is " + handleMaterial);

        String bladeMaterial = getBladeMaterial();
        System.out.println("Blade Material is " + bladeMaterial);

        String enclosureMaterial = getEnclosureMaterial();
        System.out.println("Enclosure Material is " + enclosureMaterial);

        String style = getStyle();
        System.out.println("Style is " + style);
    }
}