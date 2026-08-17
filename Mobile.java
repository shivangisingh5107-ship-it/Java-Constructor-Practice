class Mobile {
    String brand;
    String model;
    double price;

    // Constructor
    Mobile(String brand, String model, double price) {
        this.brand = brand;
        this.model = model;
        this.price = price;
    }

    // Display mobile details
    void display() {
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Price: " + price);
        System.out.println();
    }

    public static void main(String[] args) {

        // Creating 3 mobile objects
        Mobile m1 = new Mobile("Apple", "iPhone 15", 70000);
        Mobile m2 = new Mobile("Samsung", "Galaxy S24", 65000);
        Mobile m3 = new Mobile("OnePlus", "OnePlus 12", 60000);

        // Display information
        m1.display();
        m2.display();
        m3.display();
    }
}