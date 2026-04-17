package Constructor2;
class Student13 {
    void display(Student13 s) {
        System.out.println("Object passed");
    }

    void show() {
        display(this);
    }

    public static void main(String[] args) {
        Student13 s = new Student13();
        s.show();
    }
}
