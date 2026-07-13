class MosquitoRacquet {

    public static String getBrand() {
        return "Mortein";
    }

    public static String getColour() {
        return "Black Red";
    }

    public static String getStyle() {
        return "Electric Racket";
    }

    public static String getMaterial() {
        return "Aluminium";
    }

    public static String getProductDimensions() {
        return "52L x 22.5W x 5.2H Centimeters";
    }

    public static int getItemWeight() {
        return 315;
    }

    public static int getNumberOfPieces() {
        return 1;
    }

    public static String getRecommendedUsesForProduct() {
        return "Indoor, Outdoor";
    }

    public static boolean isElectric() {
        return true;
    }

    public static String getTargetSpecies() {
        return "Mosquito";
    }

    public static String getPowerSource() {
        return "Battery Powered";
    }

    public static String getEnclosureMaterial() {
        return "Aluminium";
    }

    public static String getModelNumber() {
        return "MORTNRACQUETADV.";
    }

    public static String getCountryOfPublication() {
        return "India";
    }

    public static String getManufacturer() {
        return "JSG Innotech Pvt. Ltd.";
    }

    public static double getCustomerRating() {
        return 4.1;
    }

    public static int getCustomerReviews() {
        return 4483;
    }

    public static void main(String mosquito[]) {

        System.out.println("Features of Mosquito Racquet:");

        String brand = getBrand();
        System.out.println("Brand is " + brand);

        String colour = getColour();
        System.out.println("Colour is " + colour);

        String style = getStyle();
        System.out.println("Style is " + style);

        String material = getMaterial();
        System.out.println("Material is " + material);

        String dimensions = getProductDimensions();
        System.out.println("Product Dimensions are " + dimensions);

        int weight = getItemWeight();
        System.out.println("Item Weight is " + weight + " Grams");

        int pieces = getNumberOfPieces();
        System.out.println("Number of Pieces is " + pieces);

        String uses = getRecommendedUsesForProduct();
        System.out.println("Recommended Uses are " + uses);

        boolean electric = isElectric();
        System.out.println("Electric: " + electric);

        String targetSpecies = getTargetSpecies();
        System.out.println("Target Species is " + targetSpecies);

        String powerSource = getPowerSource();
        System.out.println("Power Source is " + powerSource);

        String enclosureMaterial = getEnclosureMaterial();
        System.out.println("Enclosure Material is " + enclosureMaterial);

        String modelNumber = getModelNumber();
        System.out.println("Model Number is " + modelNumber);

        String country = getCountryOfPublication();
        System.out.println("Country of Publication is " + country);

        String manufacturer = getManufacturer();
        System.out.println("Manufacturer is " + manufacturer);

        double rating = getCustomerRating();
        System.out.println("Customer Rating is " + rating + " out of 5 Stars");

        int reviews = getCustomerReviews();
        System.out.println("Customer Reviews are " + reviews);
    }
}