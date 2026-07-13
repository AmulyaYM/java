class Ownly {

    public static double getsearch(String item) {
        System.out.println("Search started");

        double price = 0.0;

        if (item == "Falafel Wrap") {
            price = 149.00;
        } else if (item == "Tandoori Chicken") {
            price = 279.00;
        } else if (item == "Mushroom Soup") {
            price = 109.00;
        } else if (item == "Tomato Soup") {
            price = 99.00;
        } else if (item == "Caesar Salad") {
            price = 159.00;
        } else if (item == "Greek Salad") {
            price = 169.00;
        } else if (item == "Garlic Bread") {
            price = 119.00;
        } else if (item == "Cheese Balls") {
            price = 139.00;
        } else if (item == "Onion Rings") {
            price = 99.00;
        } else if (item == "Nachos") {
            price = 149.00;
        } else if (item == "Tacos") {
            price = 189.00;
        } else if (item == "Burrito") {
            price = 219.00;
        } else if (item == "Sushi") {
            price = 349.00;
        } else if (item == "Ramen") {
            price = 239.00;
        } else if (item == "Kimchi Rice") {
            price = 229.00;
        } else if (item == "Loaded Fries") {
            price = 179.00;
        } else if (item == "Peri Peri Wings") {
            price = 259.00;
        } else if (item == "Fish Fingers") {
            price = 289.00;
        } else if (item == "Prawn Curry") {
            price = 329.00;
        } else if (item == "Butter Naan") {
            price = 45.00;
        } else if (item == "Jeera Rice") {
            price = 129.00;
        } else if (item == "Dal Tadka") {
            price = 149.00;
        } else if (item == "Palak Paneer") {
            price = 199.00;
        } else if (item == "Malai Kofta") {
            price = 209.00;
        } else if (item == "Rasgulla") {
            price = 80.00;
        } else if (item == "Gulab Jamun") {
            price = 90.00;
        } else if (item == "Kaju Katli") {
            price = 220.00;
        } else if (item == "Fruit Custard") {
            price = 110.00;
        } else if (item == "Oreo Shake") {
            price = 160.00;
        } else if (item == "Blueberry Cheesecake") {
            price = 240.00;
        }

        System.out.println("Search ended");
        return price;
    }

    public static double search(String item, int quantity) {
        System.out.println("Search with Quantity started");

        double totalPrice = 0.0;

        if (item == "Falafel Wrap") {
            totalPrice = 149.00 * quantity;
        } else if (item == "Tandoori Chicken") {
            totalPrice = 279.00 * quantity;
        } else if (item == "Mushroom Soup") {
            totalPrice = 109.00 * quantity;
        } else if (item == "Tomato Soup") {
            totalPrice = 99.00 * quantity;
        } else if (item == "Caesar Salad") {
            totalPrice = 159.00 * quantity;
        } else if (item == "Greek Salad") {
            totalPrice = 169.00 * quantity;
        } else if (item == "Garlic Bread") {
            totalPrice = 119.00 * quantity;
        } else if (item == "Cheese Balls") {
            totalPrice = 139.00 * quantity;
        } else if (item == "Onion Rings") {
            totalPrice = 99.00 * quantity;
        } else if (item == "Nachos") {
            totalPrice = 149.00 * quantity;
        } else if (item == "Tacos") {
            totalPrice = 189.00 * quantity;
        } else if (item == "Burrito") {
            totalPrice = 219.00 * quantity;
        } else if (item == "Sushi") {
            totalPrice = 349.00 * quantity;
        } else if (item == "Ramen") {
            totalPrice = 239.00 * quantity;
        } else if (item == "Kimchi Rice") {
            totalPrice = 229.00 * quantity;
        } else if (item == "Loaded Fries") {
            totalPrice = 179.00 * quantity;
        } else if (item == "Peri Peri Wings") {
            totalPrice = 259.00 * quantity;
        } else if (item == "Fish Fingers") {
            totalPrice = 289.00 * quantity;
        } else if (item == "Prawn Curry") {
            totalPrice = 329.00 * quantity;
        } else if (item == "Butter Naan") {
            totalPrice = 45.00 * quantity;
        } else if (item == "Jeera Rice") {
            totalPrice = 129.00 * quantity;
        } else if (item == "Dal Tadka") {
            totalPrice = 149.00 * quantity;
        } else if (item == "Palak Paneer") {
            totalPrice = 199.00 * quantity;
        } else if (item == "Malai Kofta") {
            totalPrice = 209.00 * quantity;
        } else if (item == "Rasgulla") {
            totalPrice = 80.00 * quantity;
        } else if (item == "Gulab Jamun") {
            totalPrice = 90.00 * quantity;
        } else if (item == "Kaju Katli") {
            totalPrice = 220.00 * quantity;
        } else if (item == "Fruit Custard") {
            totalPrice = 110.00 * quantity;
        } else if (item == "Oreo Shake") {
            totalPrice = 160.00 * quantity;
        } else if (item == "Blueberry Cheesecake") {
            totalPrice = 240.00 * quantity;
        }

        System.out.println("Search with Quantity ended");
        return totalPrice;
    }

    public static void main(String[] food) {

        System.out.println("Main started");

        String itemName = "Kaju Katli";
        int quantity = 3;

        double price = getsearch(itemName);
        System.out.println("Price of " + itemName + " is Rs." + price);

        double totalPrice = search(itemName, quantity);
        System.out.println("Total price of " + quantity + " " + itemName + " is Rs." + totalPrice);

        System.out.println("Main ended");
    }
}