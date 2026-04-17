package Constructor2;

class Test {
    void show() {
        System.out.println("heyyaa");
    }

    void display() {
        this.show();
    }

    public static void main(String[] args) {
        Test t = new Test();
        t.display();
    }
}
