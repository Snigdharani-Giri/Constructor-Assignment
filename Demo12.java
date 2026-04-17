package Constructor2;

class Demo12 {
    void display(Demo12 d) {
        System.out.println("Method called");
    }

    void show() {
        display(this);
    }

    public static void main(String[] args) {
        Demo12 d = new Demo12();
        d.show();
    }
}
