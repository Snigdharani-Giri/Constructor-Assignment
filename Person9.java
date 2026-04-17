package Constructor2;

class Person9 {
    String name;
    int age;

    Person9() {
        this("Unknown", 0);
    }

    Person9(String name) {
        this(name, 18);
    }

    Person9(String name, int age) {
        this.name = name;
        this.age = age;
    }

    void display() {
        System.out.println(name + " " + age);
    }

    public static void main(String[] args) {
        Person9 p = new Person9("Seenu");
        p.display();
    }
}