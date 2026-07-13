class Swiggy {

    public static double getsearch(String item) {
        System.out.println("Swiggy Search started");

        double price = 0.0;

        if (item == "Apple") {
            price = 120.00;
        } else if (item == "Banana") {
            price = 50.00;
        } else if (item == "Orange") {
            price = 90.00;
        } else if (item == "Grapes") {
            price = 85.00;
        } else if (item == "Watermelon") {
            price = 70.00;
        } else if (item == "Pineapple") {
            price = 95.00;
        } else if (item == "Mango") {
            price = 140.00;
        } else if (item == "Papaya") {
            price = 60.00;
        } else if (item == "Guava") {
            price = 55.00;
        } else if (item == "Pomegranate") {
            price = 160.00;
        } else if (item == "Kiwi") {
            price = 180.00;
        } else if (item == "Strawberry") {
            price = 200.00;
        } else if (item == "Blueberry") {
            price = 250.00;
        } else if (item == "Blackberry") {
            price = 240.00;
        } else if (item == "Muskmelon") {
            price = 65.00;
        } else if (item == "Custard Apple") {
            price = 110.00;
        } else if (item == "Dragon Fruit") {
            price = 175.00;
        } else if (item == "Litchi") {
            price = 130.00;
        } else if (item == "Pear") {
            price = 100.00;
        } else if (item == "Plum") {
            price = 115.00;
        } else if (item == "Peach") {
            price = 125.00;
        } else if (item == "Apricot") {
            price = 150.00;
        } else if (item == "Avocado") {
            price = 190.00;
        } else if (item == "Coconut") {
            price = 45.00;
        } else if (item == "Fig") {
            price = 170.00;
        } else if (item == "Dates") {
            price = 210.00;
        } else if (item == "Raspberry") {
            price = 260.00;
        } else if (item == "Cherry") {
            price = 280.00;
        } else if (item == "Star Fruit") {
            price = 75.00;
        } else if (item == "Jamun") {
            price = 95.00;
        }

        System.out.println("Swiggy Search ended");
        return price;
    }

    public static double search(String item, int quantity) {
        System.out.println("Swiggy Search with Quantity started");

        double totalPrice = 0.0;

        if (item == "Apple") {
            totalPrice = 120.00 * quantity;
        } else if (item == "Banana") {
            totalPrice = 50.00 * quantity;
        } else if (item == "Orange") {
            totalPrice = 90.00 * quantity;
        } else if (item == "Grapes") {
            totalPrice = 85.00 * quantity;
        } else if (item == "Watermelon") {
            totalPrice = 70.00 * quantity;
        } else if (item == "Pineapple") {
            totalPrice = 95.00 * quantity;
        } else if (item == "Mango") {
            totalPrice = 140.00 * quantity;
        } else if (item == "Papaya") {
            totalPrice = 60.00 * quantity;
        } else if (item == "Guava") {
            totalPrice = 55.00 * quantity;
        } else if (item == "Pomegranate") {
            totalPrice = 160.00 * quantity;
        } else if (item == "Kiwi") {
            totalPrice = 180.00 * quantity;
        } else if (item == "Strawberry") {
            totalPrice = 200.00 * quantity;
        } else if (item == "Blueberry") {
            totalPrice = 250.00 * quantity;
        } else if (item == "Blackberry") {
            totalPrice = 240.00 * quantity;
        } else if (item == "Muskmelon") {
            totalPrice = 65.00 * quantity;
        } else if (item == "Custard Apple") {
            totalPrice = 110.00 * quantity;
        } else if (item == "Dragon Fruit") {
            totalPrice = 175.00 * quantity;
        } else if (item == "Litchi") {
            totalPrice = 130.00 * quantity;
        } else if (item == "Pear") {
            totalPrice = 100.00 * quantity;
        } else if (item == "Plum") {
            totalPrice = 115.00 * quantity;
        } else if (item == "Peach") {
            totalPrice = 125.00 * quantity;
        } else if (item == "Apricot") {
            totalPrice = 150.00 * quantity;
        } else if (item == "Avocado") {
            totalPrice = 190.00 * quantity;
        } else if (item == "Coconut") {
            totalPrice = 45.00 * quantity;
        } else if (item == "Fig") {
            totalPrice = 170.00 * quantity;
        } else if (item == "Dates") {
            totalPrice = 210.00 * quantity;
        } else if (item == "Raspberry") {
            totalPrice = 260.00 * quantity;
        } else if (item == "Cherry") {
            totalPrice = 280.00 * quantity;
        } else if (item == "Star Fruit") {
            totalPrice = 75.00 * quantity;
        } else if (item == "Jamun") {
            totalPrice = 95.00 * quantity;
        }

        System.out.println("Swiggy Search with Quantity ended");
        return totalPrice;
    }

    public static void main(String[] food) {

        System.out.println("Main started");

        String itemName = "Star Fruit";
        int quantity = 3;

        double price = getsearch(itemName);
        System.out.println("Price of " + itemName + " is Rs." + price);

        double totalPrice = search(itemName, quantity);
        System.out.println("Total price of " + quantity + " " + itemName + " is Rs." + totalPrice);

        System.out.println("Main ended");
    }
}