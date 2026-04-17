package Constructor2;

class Rectangle6 {
    int length, breadth;

    Rectangle6(int l, int b) {
        this.length = l;
        this.breadth = b;
    }

    Rectangle6(int side) {
        this.length = side;
        this.breadth = side;
    }

    void area() {
        System.out.println("Area: " + (length * breadth));
    }

    public static void main(String[] args) {
        Rectangle6 r1 = new Rectangle6(5, 3);
        Rectangle6 r2 = new Rectangle6(4);
        System.out.println("Area of rectangle");
        r1.area();
        System.out.println("Area of Square");
        r2.area();
    }
}