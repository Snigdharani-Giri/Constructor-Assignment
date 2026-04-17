package Constructor2;

class Laptop10 {
    String brand;
    int price;

    Laptop10() {
        this("HP", 40000);
    }

    Laptop10(String brand, int price) {
        this.brand = brand;
        this.price = price;
    }

    void display() {
        System.out.println(brand + " " + price);
    }

    public static void main(String[] args) {
        Laptop10 l = new Laptop10();
        l.display();
    }
}
