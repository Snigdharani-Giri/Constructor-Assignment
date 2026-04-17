package Constructor2;

class Product15 {
    String name;
    double price;

    Product15() {
        this("Unknown", 0);
    }

    Product15(String name, double price) {
        this.name = name;
        this.price = price;
    }

    void display() {
        System.out.println(name + " " + price);
    }

    public static void main(String[] args) {
        Product15 p1 = new Product15();
        Product15 p2 = new Product15("Laptop", 50000);

        p1.display();
        p2.display();
    }
}