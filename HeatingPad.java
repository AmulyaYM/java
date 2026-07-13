class HeatingPad {

    public static String getProductDimensions() {
        return "25 x 19 x 5 Centimeters";
    }

    public static String getDateFirstAvailable() {
        return "17 November 2022";
    }

    public static String getManufacturer() {
        return "Careforce";
    }

    public static String getPacker() {
        return "Careforce, Bangalore, 560076, support@careforce.in, 08043702806";
    }

    public static String getImporter() {
        return "Careforce, Bangalore, 560076, support@careforce.in, 08043702806";
    }

    public static double getItemWeight() {
        return 1.2;
    }

    public static String getItemDimensionsLWH() {
        return "25 x 19 x 5 Centimeters";
    }

    public static int getNetQuantity() {
        return 1;
    }

    public static String getGenericName() {
        return "CFEHWBPREMIUM001PINK";
    }

    public static int getBestSellersRankHealthPersonalCare() {
        return 3730;
    }

    public static int getBestSellersRankHotWaterBottles() {
        return 10;
    }

    public static int getBestSellersRankElectricHeatingPads() {
        return 22;
    }

    public static void main(String heat[]) {

        System.out.println("Features of Heating Pad:");

        String productDimensions = getProductDimensions();
        System.out.println("Product Dimensions are " + productDimensions);

        String dateFirstAvailable = getDateFirstAvailable();
        System.out.println("Date First Available is " + dateFirstAvailable);

        String manufacturer = getManufacturer();
        System.out.println("Manufacturer is " + manufacturer);

        String packer = getPacker();
        System.out.println("Packer is " + packer);

        String importer = getImporter();
        System.out.println("Importer is " + importer);

        double itemWeight = getItemWeight();
        System.out.println("Item Weight is " + itemWeight + " Kilograms");

        String itemDimensions = getItemDimensionsLWH();
        System.out.println("Item Dimensions (L x W x H) are " + itemDimensions);

        int netQuantity = getNetQuantity();
        System.out.println("Net Quantity is " + netQuantity + " Count");

        String genericName = getGenericName();
        System.out.println("Generic Name is " + genericName);

        int healthRank = getBestSellersRankHealthPersonalCare();
        System.out.println("Best Sellers Rank in Health & Personal Care is " + healthRank);

        int hotWaterRank = getBestSellersRankHotWaterBottles();
        System.out.println("Best Sellers Rank in Hot Water Bottles is " + hotWaterRank);

        int heatingPadsRank = getBestSellersRankElectricHeatingPads();
        System.out.println("Best Sellers Rank in Electric Heating Pads is " + heatingPadsRank);
    }
}