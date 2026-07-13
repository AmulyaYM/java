class LiquidDetergent {

    public static String getBrand() {
        return "Godrej Fab";
    }

    public static String getItemForm() {
        return "Liquid";
    }

    public static String getScent() {
        return "Floral";
    }

    public static double getNetQuantity() {
        return 850.0;
    }

    public static int getNumberOfItems() {
        return 1;
    }

    public static String getSpecificUsesForProduct() {
        return "Detergent";
    }

    public static int getItemWeight() {
        return 1000;
    }

    public static int getLiquidVolume() {
        return 1000;
    }

    public static String getItemDimensions() {
        return "18 x 6 x 27 Centimeters";
    }

    public static String getProductBenefits() {
        return "Fights Odor";
    }

    public static String getModelNumber() {
        return "8901023029721";
    }

    public static String getItemTypeName() {
        return "Liquid Detergent";
    }

    public static double getCustomerRating() {
        return 4.4;
    }

    public static int getCustomerReviews() {
        return 12392;
    }

    public static String getSkinType() {
        return "All";
    }

    public static String getFormulationType() {
        return "Regular";
    }

    public static void main(String liquid[]) {

        System.out.println("Features of Liquid Detergent:");

        String brand = getBrand();
        System.out.println("Brand is " + brand);

        String itemForm = getItemForm();
        System.out.println("Item Form is " + itemForm);

        String scent = getScent();
        System.out.println("Scent is " + scent);

        double netQuantity = getNetQuantity();
        System.out.println("Net Quantity is " + netQuantity + " Milliliters");

        int numberOfItems = getNumberOfItems();
        System.out.println("Number of Items is " + numberOfItems);

        String specificUses = getSpecificUsesForProduct();
        System.out.println("Specific Uses for Product are " + specificUses);

        int itemWeight = getItemWeight();
        System.out.println("Item Weight is " + itemWeight + " Grams");

        int liquidVolume = getLiquidVolume();
        System.out.println("Liquid Volume is " + liquidVolume + " Millilitres");

        String itemDimensions = getItemDimensions();
        System.out.println("Item Dimensions are " + itemDimensions);

        String productBenefits = getProductBenefits();
        System.out.println("Product Benefits are " + productBenefits);

        String modelNumber = getModelNumber();
        System.out.println("Model Number is " + modelNumber);

        String itemType = getItemTypeName();
        System.out.println("Item Type Name is " + itemType);

        double rating = getCustomerRating();
        System.out.println("Customer Rating is " + rating + " out of 5 Stars");

        int reviews = getCustomerReviews();
        System.out.println("Customer Reviews are " + reviews);

        String skinType = getSkinType();
        System.out.println("Skin Type is " + skinType);

        String formulationType = getFormulationType();
        System.out.println("Formulation Type is " + formulationType);
    }
}