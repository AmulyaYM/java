class Toing {

    public static double getsearch(String item) {
        System.out.println("Toing Search started");

        double price = 0.0;

        if (item == "Shampoo") {
            price = 180.00;
        } else if (item == "Soap") {
            price = 35.00;
        } else if (item == "Toothpaste") {
            price = 90.00;
        } else if (item == "Toothbrush") {
            price = 40.00;
        } else if (item == "Face Wash") {
            price = 120.00;
        } else if (item == "Body Lotion") {
            price = 210.00;
        } else if (item == "Hair Oil") {
            price = 130.00;
        } else if (item == "Comb") {
            price = 25.00;
        } else if (item == "Towel") {
            price = 150.00;
        } else if (item == "Hand Wash") {
            price = 85.00;
        } else if (item == "Sanitizer") {
            price = 75.00;
        } else if (item == "Detergent Powder") {
            price = 160.00;
        } else if (item == "Dish Wash Liquid") {
            price = 95.00;
        } else if (item == "Floor Cleaner") {
            price = 140.00;
        } else if (item == "Phenyl") {
            price = 110.00;
        } else if (item == "Room Freshener") {
            price = 170.00;
        } else if (item == "Mosquito Coil") {
            price = 60.00;
        } else if (item == "Tissue Paper") {
            price = 50.00;
        } else if (item == "Aluminium Foil") {
            price = 65.00;
        } else if (item == "Cling Wrap") {
            price = 70.00;
        } else if (item == "Bucket") {
            price = 220.00;
        } else if (item == "Mug") {
            price = 55.00;
        } else if (item == "Broom") {
            price = 90.00;
        } else if (item == "Mop") {
            price = 190.00;
        } else if (item == "Scrub Pad") {
            price = 20.00;
        } else if (item == "Dustbin Bag") {
            price = 45.00;
        } else if (item == "Matchbox") {
            price = 10.00;
        } else if (item == "Candle") {
            price = 30.00;
        } else if (item == "Notebook") {
            price = 50.00;
        } else if (item == "Pen") {
            price = 15.00;
        }

        System.out.println("Toing Search ended");
        return price;
    }

    public static double search(String item, int quantity) {
        System.out.println("Toing Search with Quantity started");

        double totalPrice = 0.0;

        if (item == "Shampoo") {
            totalPrice = 180.00 * quantity;
        } else if (item == "Soap") {
            totalPrice = 35.00 * quantity;
        } else if (item == "Toothpaste") {
            totalPrice = 90.00 * quantity;
        } else if (item == "Toothbrush") {
            totalPrice = 40.00 * quantity;
        } else if (item == "Face Wash") {
            totalPrice = 120.00 * quantity;
        } else if (item == "Body Lotion") {
            totalPrice = 210.00 * quantity;
        } else if (item == "Hair Oil") {
            totalPrice = 130.00 * quantity;
        } else if (item == "Comb") {
            totalPrice = 25.00 * quantity;
        } else if (item == "Towel") {
            totalPrice = 150.00 * quantity;
        } else if (item == "Hand Wash") {
            totalPrice = 85.00 * quantity;
        } else if (item == "Sanitizer") {
            totalPrice = 75.00 * quantity;
        } else if (item == "Detergent Powder") {
            totalPrice = 160.00 * quantity;
        } else if (item == "Dish Wash Liquid") {
            totalPrice = 95.00 * quantity;
        } else if (item == "Floor Cleaner") {
            totalPrice = 140.00 * quantity;
        } else if (item == "Phenyl") {
            totalPrice = 110.00 * quantity;
        } else if (item == "Room Freshener") {
            totalPrice = 170.00 * quantity;
        } else if (item == "Mosquito Coil") {
            totalPrice = 60.00 * quantity;
        } else if (item == "Tissue Paper") {
            totalPrice = 50.00 * quantity;
        } else if (item == "Aluminium Foil") {
            totalPrice = 65.00 * quantity;
        } else if (item == "Cling Wrap") {
            totalPrice = 70.00 * quantity;
        } else if (item == "Bucket") {
            totalPrice = 220.00 * quantity;
        } else if (item == "Mug") {
            totalPrice = 55.00 * quantity;
        } else if (item == "Broom") {
            totalPrice = 90.00 * quantity;
        } else if (item == "Mop") {
            totalPrice = 190.00 * quantity;
        } else if (item == "Scrub Pad") {
            totalPrice = 20.00 * quantity;
        } else if (item == "Dustbin Bag") {
            totalPrice = 45.00 * quantity;
        } else if (item == "Matchbox") {
            totalPrice = 10.00 * quantity;
        } else if (item == "Candle") {
            totalPrice = 30.00 * quantity;
        } else if (item == "Notebook") {
            totalPrice = 50.00 * quantity;
        } else if (item == "Pen") {
            totalPrice = 15.00 * quantity;
        }

        System.out.println("Toing Search with Quantity ended");
        return totalPrice;
    }

    public static void main(String[] food) {

        System.out.println("Main started");

        String itemName = "Notebook";
        int quantity = 3;

        double price = getsearch(itemName);
        System.out.println("Price of " + itemName + " is Rs." + price);

        double totalPrice = search(itemName, quantity);
        System.out.println("Total price of " + quantity + " " + itemName + " is Rs." + totalPrice);

        System.out.println("Main ended");
    }
}