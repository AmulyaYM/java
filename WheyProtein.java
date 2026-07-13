class WheyProtein {

    public static String getFlavor() {
        return "Banana Vanilla";
    }

    public static String getDietType() {
        return "Vegetarian";
    }

    public static String getProductBenefits() {
        return "Muscle Growth";
    }

    public static int getItemWeight() {
        return 1;
    }

    public static double getUnitCount() {
        return 1000.0;
    }

    public static int getNumberOfItems() {
        return 1;
    }

    public static String getItemDimensions() {
        return "15.8 x 11 x 11 Centimeters";
    }

    public static void main(String whey[]) {

        System.out.println("Features of Whey Protein:");

        String flavor = getFlavor();
        System.out.println("Flavor is " + flavor);

        String dietType = getDietType();
        System.out.println("Diet Type is " + dietType);

        String productBenefits = getProductBenefits();
        System.out.println("Product Benefits are " + productBenefits);

        int weight = getItemWeight();
        System.out.println("Item Weight is " + weight + " Kilogram");

        double unitCount = getUnitCount();
        System.out.println("Unit Count is " + unitCount + " Grams");

        int numberOfItems = getNumberOfItems();
        System.out.println("Number of Items is " + numberOfItems);

        String dimensions = getItemDimensions();
        System.out.println("Item Dimensions are " + dimensions);
    }
}