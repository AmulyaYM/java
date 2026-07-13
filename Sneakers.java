class Sneakers {

    public static String getMaterialType() {
        return "Mesh";
    }

    public static String getClosureType() {
        return "Pull-On";
    }

    public static String getHeelType() {
        return "No Heel";
    }

    public static String getWaterResistanceLevel() {
        return "Not Water Resistant";
    }

    public static String getSoleMaterial() {
        return "Rubber";
    }

    public static String getStyle() {
        return "Sneaker";
    }

    public static String getCountryOfOrigin() {
        return "India";
    }

    public static String getDateFirstAvailable() {
        return "14 July 2023";
    }

    public static String getManufacturer() {
        return "Skechers";
    }

    public static String getASIN() {
        return "B0CBVN2SCS";
    }

    public static String getItemModelNumber() {
        return "896220ID-NVMT";
    }

    public static String getDepartment() {
        return "Womens";
    }

    public static String getManufacturerDetails() {
        return "MOCHIKO SPORTS PRIVATE LIMITED, C-18 PHASE-II EXTN, HOSIERY COMPLEX, NOIDA, Gautam Buddha Nagar, Uttar Pradesh, 201305, Skechers";
    }

    public static String getPacker() {
        return "MOCHIKO SPORTS PRIVATE LIMITED, C-18 PHASE-II EXTN, HOSIERY COMPLEX, NOIDA, Gautam Buddha Nagar, Uttar Pradesh, 201305";
    }

    public static int getItemWeight() {
        return 600;
    }

    public static String getGenericName() {
        return "Sneakers";
    }

    public static String getBestSellersRank() {
        return "1054 in Shoes and Handbags";
    }

    public static void main(String sne[]) {

        System.out.println("Features of Sneakers:");

        String materialType = getMaterialType();
        System.out.println("Material Type is " + materialType);

        String closureType = getClosureType();
        System.out.println("Closure Type is " + closureType);

        String heelType = getHeelType();
        System.out.println("Heel Type is " + heelType);

        String waterResistance = getWaterResistanceLevel();
        System.out.println("Water Resistance Level is " + waterResistance);

        String soleMaterial = getSoleMaterial();
        System.out.println("Sole Material is " + soleMaterial);

        String style = getStyle();
        System.out.println("Style is " + style);

        String country = getCountryOfOrigin();
        System.out.println("Country of Origin is " + country);

        String date = getDateFirstAvailable();
        System.out.println("Date First Available is " + date);

        String manufacturer = getManufacturer();
        System.out.println("Manufacturer is " + manufacturer);

        String asin = getASIN();
        System.out.println("ASIN is " + asin);

        String modelNumber = getItemModelNumber();
        System.out.println("Item Model Number is " + modelNumber);

        String department = getDepartment();
        System.out.println("Department is " + department);

        String manufacturerDetails = getManufacturerDetails();
        System.out.println("Manufacturer Details are " + manufacturerDetails);

        String packer = getPacker();
        System.out.println("Packer is " + packer);

        int itemWeight = getItemWeight();
        System.out.println("Item Weight is " + itemWeight + " g");

        String genericName = getGenericName();
        System.out.println("Generic Name is " + genericName);

        String bestSellersRank = getBestSellersRank();
        System.out.println("Best Sellers Rank is " + bestSellersRank);
    }
}