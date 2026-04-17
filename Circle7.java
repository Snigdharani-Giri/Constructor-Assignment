package Constructor2;

class Circle7 {
    double radius;

    Circle7(double radius) {
        this.radius = radius;
    }

    void area() {
        System.out.println("Area: " + (Math.PI * this.radius * this.radius));
    }

    void circumference() {
        System.out.println("Circumference: " + (2 * Math.PI * this.radius));
    }

    public static void main(String[] args) {
        Circle7 c = new Circle7(5);
        c.area();
        c.circumference();
    }
}
