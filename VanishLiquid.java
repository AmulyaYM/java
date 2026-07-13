class VanishLiquid {

    public static String getBrandName() {
        return "Vanish";
    }

    public static String getItemForm() {
        return "Liquid";
    }

    public static int getNumberOfItems() {
        return 1;
    }

    public static String getManufacturer() {
        return "B96 Eldeco SIDCUL Industrial Park, Sitarganj, Uttarakhand 262405; 1800 102 7245; Consumercare_In@reckitt.com, Reckitt Benckiser";
    }

    public static String getModelNumber() {
        return "8901396040804 - For Pantry";
    }

    public static String getPartNumber() {
        return "8901396040804 - For Pantry";
    }

    public static String getIncludedComponents() {
        return "Laundry Cleaning";
    }

    public static String getManufacturerContactInformation() {
        return "B96 Eldeco SIDCUL Industrial Park, Sitarganj, Uttarakhand 262405; 1800 102 7245; Consumercare_In@reckitt.com";
    }

    public static String getPackerContactInformation() {
        return "Reckitt Benckiser India Pvt. Ltd. | B96 Eldeco SIDCUL Industrial Park, Sitarganj, Uttarakhand 262405 | 1800 102 7245";
    }

    public static String getSpecificUsesForProduct() {
        return "Brightening, Hand Wash, Machine Wash, Stain Remover, Whitening";
    }

    public static String getProductBenefits() {
        return "Stain removal, whitening, brightening, freshness";
    }

    public static String getSkinType() {
        return "All";
    }

    public static String getFormulationType() {
        return "Concentrated";
    }

    public static void main(String vanish[]) {

        System.out.println("Features of Vanish Liquid:");

        String brand = getBrandName();
        System.out.println("Brand Name is " + brand);

        String itemForm = getItemForm();
        System.out.println("Item Form is " + itemForm);

        int numberOfItems = getNumberOfItems();
        System.out.println("Number of Items is " + numberOfItems);

        String manufacturer = getManufacturer();
        System.out.println("Manufacturer is " + manufacturer);

        String modelNumber = getModelNumber();
        System.out.println("Model Number is " + modelNumber);

        String partNumber = getPartNumber();
        System.out.println("Part Number is " + partNumber);

        String includedComponents = getIncludedComponents();
        System.out.println("Included Components are " + includedComponents);

        String manufacturerContact = getManufacturerContactInformation();
        System.out.println("Manufacturer Contact Information is " + manufacturerContact);

        String packerContact = getPackerContactInformation();
        System.out.println("Packer Contact Information is " + packerContact);
		
        String specificUses = getSpecificUsesForProduct();
        System.out.println("Specific Uses for Product are " + specificUses);

        String productBenefits = getProductBenefits();
        System.out.println("Product Benefits are " + productBenefits);

        String skinType = getSkinType();
        System.out.println("Skin Type is " + skinType);

        String formulationType = getFormulationType();
        System.out.println("Formulation Type is " + formulationType);
    }
}