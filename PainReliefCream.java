class PainReliefCream {

    public static String getBrand() {
        return "Radian";
    }
    public static String getASIN() {
        return "B07WG3YW5D";
    }

    public static String getScent() {
        return "Unscented";
    }

    public static String getItemForm() {
        return "Cream";
    }

    public static String getIdealFor() {
        return "Body Treatments, Massages, and Reflexology";
    }

    public static int getNumberOfItems() {
        return 1;
    }

    public static int getUnitCount() {
        return 100;
    }

    public static int getItemVolume() {
        return 100;
    }

    public static String getMaterialFeatures() {
        return "Natural";
    }

    public static void main(String cream[]) {

        System.out.println("Features of Pain Relief Cream:");

        String brand = getBrand();
        System.out.println("Brand is " + brand);

        String asin = getASIN();
        System.out.println("ASIN is " + asin);

        String scent = getScent();
        System.out.println("Scent is " + scent);

        String itemForm = getItemForm();
        System.out.println("Item Form is " + itemForm);

        String idealFor = getIdealFor();
        System.out.println("Ideal For is " + idealFor);

        int numberOfItems = getNumberOfItems();
        System.out.println("Number of Items is " + numberOfItems);

        int unitCount = getUnitCount();
        System.out.println("Unit Count is " + unitCount + " Grams");

        int itemVolume = getItemVolume();
        System.out.println("Item Volume is " + itemVolume + " Millilitres");

        String materialFeatures = getMaterialFeatures();
        System.out.println("Material Features are " + materialFeatures);
    }
}