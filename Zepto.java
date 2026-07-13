class Zepto {

    public static double getsearch(String item) {
        System.out.println("Zepto Search started");

        double price = 0.0;

        if (item == "Rice") {
            price = 60.00;
        } else if (item == "Wheat Flour") {
            price = 55.00;
        } else if (item == "Sugar") {
            price = 45.00;
        } else if (item == "Salt") {
            price = 20.00;
        } else if (item == "Turmeric Powder") {
            price = 35.00;
        } else if (item == "Chilli Powder") {
            price = 40.00;
        } else if (item == "Coriander Powder") {
            price = 38.00;
        } else if (item == "Cumin Seeds") {
            price = 50.00;
        } else if (item == "Mustard Seeds") {
            price = 25.00;
        } else if (item == "Toor Dal") {
            price = 85.00;
        } else if (item == "Moong Dal") {
            price = 90.00;
        } else if (item == "Urad Dal") {
            price = 88.00;
        } else if (item == "Chana Dal") {
            price = 78.00;
        } else if (item == "Poha") {
            price = 42.00;
        } else if (item == "Rava") {
            price = 36.00;
        } else if (item == "Vermicelli") {
            price = 34.00;
        } else if (item == "Oats") {
            price = 99.00;
        } else if (item == "Corn Flakes") {
            price = 120.00;
        } else if (item == "Biscuits") {
            price = 30.00;
        } else if (item == "Bread") {
            price = 40.00;
        } else if (item == "Butter") {
            price = 58.00;
        } else if (item == "Cheese") {
            price = 110.00;
        } else if (item == "Paneer") {
            price = 95.00;
        } else if (item == "Curd") {
            price = 35.00;
        } else if (item == "Milk") {
            price = 28.00;
        } else if (item == "Eggs") {
            price = 72.00;
        } else if (item == "Cooking Oil") {
            price = 145.00;
        } else if (item == "Ghee") {
            price = 220.00;
        } else if (item == "Pickle") {
            price = 65.00;
        } else if (item == "Jam") {
            price = 80.00;
        }

        System.out.println("Zepto Search ended");
        return price;
    }

    public static double search(String item, int quantity) {
        System.out.println("Zepto Search with Quantity started");

        double totalPrice = 0.0;

        if (item == "Rice") {
            totalPrice = 60.00 * quantity;
        } else if (item == "Wheat Flour") {
            totalPrice = 55.00 * quantity;
        } else if (item == "Sugar") {
            totalPrice = 45.00 * quantity;
        } else if (item == "Salt") {
            totalPrice = 20.00 * quantity;
        } else if (item == "Turmeric Powder") {
            totalPrice = 35.00 * quantity;
        } else if (item == "Chilli Powder") {
            totalPrice = 40.00 * quantity;
        } else if (item == "Coriander Powder") {
            totalPrice = 38.00 * quantity;
        } else if (item == "Cumin Seeds") {
            totalPrice = 50.00 * quantity;
        } else if (item == "Mustard Seeds") {
            totalPrice = 25.00 * quantity;
        } else if (item == "Toor Dal") {
            totalPrice = 85.00 * quantity;
        } else if (item == "Moong Dal") {
            totalPrice = 90.00 * quantity;
        } else if (item == "Urad Dal") {
            totalPrice = 88.00 * quantity;
        } else if (item == "Chana Dal") {
            totalPrice = 78.00 * quantity;
        } else if (item == "Poha") {
            totalPrice = 42.00 * quantity;
        } else if (item == "Rava") {
            totalPrice = 36.00 * quantity;
        } else if (item == "Vermicelli") {
            totalPrice = 34.00 * quantity;
        } else if (item == "Oats") {
            totalPrice = 99.00 * quantity;
        } else if (item == "Corn Flakes") {
            totalPrice = 120.00 * quantity;
        } else if (item == "Biscuits") {
            totalPrice = 30.00 * quantity;
        } else if (item == "Bread") {
            totalPrice = 40.00 * quantity;
        } else if (item == "Butter") {
            totalPrice = 58.00 * quantity;
        } else if (item == "Cheese") {
            totalPrice = 110.00 * quantity;
        } else if (item == "Paneer") {
            totalPrice = 95.00 * quantity;
        } else if (item == "Curd") {
            totalPrice = 35.00 * quantity;
        } else if (item == "Milk") {
            totalPrice = 28.00 * quantity;
        } else if (item == "Eggs") {
            totalPrice = 72.00 * quantity;
        } else if (item == "Cooking Oil") {
            totalPrice = 145.00 * quantity;
        } else if (item == "Ghee") {
            totalPrice = 220.00 * quantity;
        } else if (item == "Pickle") {
            totalPrice = 65.00 * quantity;
        } else if (item == "Jam") {
            totalPrice = 80.00 * quantity;
        }

        System.out.println("Zepto Search with Quantity ended");
        return totalPrice;
    }

    public static void main(String[] food) {

        System.out.println("Main started");

        String itemName = "Jam";
        int quantity = 3;

        double price = getsearch(itemName);
        System.out.println("Price of " + itemName + " is Rs." + price);

        double totalPrice = search(itemName, quantity);
        System.out.println("Total price of " + quantity + " " + itemName + " is Rs." + totalPrice);

        System.out.println("Main ended");
    }
}