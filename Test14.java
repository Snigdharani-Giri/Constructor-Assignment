package Constructor2;

class Test14 {
    Test14 getObject() {
        return this;
    }

    void display() {
        System.out.println("Returning object");
    }

    public static void main(String[] args) {
        Test14 t = new Test14();
        t.getObject().display();
    }
}
