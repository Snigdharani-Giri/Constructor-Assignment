package Constructor2;

class Book4 {
    String name;
    double price;

    Book4(String name, double price) {
        this.name = name;
        this.price = price;
    }

    Book4(Book4 b) {
        this.name = b.name;
        this.price = b.price;
    }

    void display() {
        System.out.println(name + " " + price);
    }

    public static void main(String[] args) {
        Book4 b1 = new Book4("Java", 500);
        Book4 b2 = new Book4(b1);

        b1.display();
        b2.display();
    }
}
