package Constructor2;

class Counter8 {
    static int count = 0;

    Counter8() {
        count++;
    }

    public static void main(String[] args) {
        new Counter8();
        new Counter8();
        new Counter8();

        System.out.println("Objects created: " + count);
    }
}
