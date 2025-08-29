class AllSameTest {

    public static boolean allSame(int a, int b, int c) {
        return (a == b && b == c);
    }

    public static void main(String[] args) {

        System.out.println(allSame(10, 20, 10));

        int value1 = 9;
        int value2 = 9;
        int value3 = 9;

        if (allSame(value1, value2, value3))
            System.out.println(value1 + ", " + value2 + ", " + value3 + " are the same");
        else
            System.out.println(value1 + ", " + value2 + ", " + value3 + " are NOT the same");

        System.out.println(allSame(5, 5, 7));

        System.out.println();
    }
}


