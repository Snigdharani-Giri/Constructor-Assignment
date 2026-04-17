package Constructor2;

class Car3 {
    String model;
    int price;

    Car3() {
        model = "Default";
        price = 0;
    }

    Car3(String model, int price) {
        this.model = model;
        this.price = price;
    }

    void display() {
        System.out.println(model + " " + price);
    }

    public static void main(String[] args) {
        Car3 c1 = new Car3();
        Car3 c2 = new Car3("BMW", 5000000);

        c1.display();
        c2.display();
    }
}