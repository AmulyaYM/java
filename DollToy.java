class DollToy {

    public static String getBrand() {
        return "Mirada";
    }

    public static String getToyFigureType() {
        return "Stuffed Toy";
    }

    public static String getCharacter() {
        return "Vinyl Face Doll";
    }

    public static double getMinimumRecommendedAge() {
        return 3.0;
    }

    public static String getModelName() {
        return "Mirada Celestra Vinyl Face Doll Toy";
    }

    public static String getModelNumber() {
        return "MP3267";
    }

    public static String getCountryOfOrigin() {
        return "India";
    }

    public static double getMaximumRecommendedAge() {
        return 196.0;
    }

    public static String getAnimalTheme() {
        return "Elephant";
    }

    public static String getTheme() {
        return "Cartoon";
    }

    public static String getColour() {
        return "Purple Vinyl Face Doll";
    }

    public static String getCollectionName() {
        return "Mirada Vinyl Face Doll Collection";
    }

    public static String getStyleName() {
        return "Realistic";
    }

    public static boolean isAssemblyRequired() {
        return false;
    }

    public static boolean areBatteriesRequired() {
        return false;
    }

    public static boolean isAutographed() {
        return false;
    }

    public static String getPlayActivityLocation() {
        return "Tabletop";
    }

    public static String getRecommendedUsesForProduct() {
        return "Cuddling, Pretend_Play, Companionship";
    }

    public static String getIndoorOutdoorUsage() {
        return "Indoor";
    }

    public static String getOperationMode() {
        return "Manual";
    }

    public static String getPowerSource() {
        return "Manual";
    }

    public static String getMaterial() {
        return "Polyester";
    }

    public static String getOuterMaterialType() {
        return "Polyester";
    }

    public static void main(String doll[]) {

        System.out.println("Features of Doll Toy:");

        String brand = getBrand();
        System.out.println("Brand is " + brand);

        String toyFigureType = getToyFigureType();
        System.out.println("Toy Figure Type is " + toyFigureType);

        String character = getCharacter();
        System.out.println("Character is " + character);

        double minAge = getMinimumRecommendedAge();
        System.out.println("Minimum Recommended Age is " + minAge + " Years");

        String modelName = getModelName();
        System.out.println("Model Name is " + modelName);

        String modelNumber = getModelNumber();
        System.out.println("Model Number is " + modelNumber);

        String country = getCountryOfOrigin();
        System.out.println("Country of Origin is " + country);

        double maxAge = getMaximumRecommendedAge();
        System.out.println("Maximum Recommended Age is " + maxAge + " Years");

        String animalTheme = getAnimalTheme();
        System.out.println("Animal Theme is " + animalTheme);

        String theme = getTheme();
        System.out.println("Theme is " + theme);

        String colour = getColour();
        System.out.println("Colour is " + colour);

        String collection = getCollectionName();
        System.out.println("Collection Name is " + collection);

        String style = getStyleName();
        System.out.println("Style Name is " + style);

        boolean assembly = isAssemblyRequired();
        System.out.println("Assembly Required: " + assembly);

        boolean batteries = areBatteriesRequired();
        System.out.println("Batteries Required: " + batteries);

        boolean autograph = isAutographed();
        System.out.println("Autographed: " + autograph);

        String playLocation = getPlayActivityLocation();
        System.out.println("Play Activity Location is " + playLocation);

        String uses = getRecommendedUsesForProduct();
        System.out.println("Recommended Uses are " + uses);

        String usage = getIndoorOutdoorUsage();
        System.out.println("Indoor/Outdoor Usage is " + usage);

        String operation = getOperationMode();
        System.out.println("Operation Mode is " + operation);

        String power = getPowerSource();
        System.out.println("Power Source is " + power);

        String material = getMaterial();
        System.out.println("Material is " + material);

        String outerMaterial = getOuterMaterialType();
        System.out.println("Outer Material Type is " + outerMaterial);
    }
}