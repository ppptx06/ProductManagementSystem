public static void main(String[] args) {
    product[] products = new product[5];

    products[0] = new product();
    products[0].setName("Iphone");
    products[0].setCategory("Electronics");
    products[0].setPrice(9999.0);

    products[1] = new product("Turtle", "Pet", 20.0);

    products[2] = new product();
    products[2].setName("Coffee");
    products[2].setCategory("drinks");
    products[2].setPrice(5.0);

    products[3] = new product("Mouse", "periphery", 100.0);

    products[4] = new product("Headphones", "Audio", 70.0);

    System.out.println("===== PRODUCT MANAGEMENT SYSTEM =====\n");

    for (int i = 0; i < products.length; i++) {
        System.out.println(products[i].toString());
    }
}