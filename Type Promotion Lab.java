
class TypePromotion {

    static void showType(Integer x) {
        System.out.println("Type: int");
    }

    static void showType(Float x) {
        System.out.println("Type: float");
    }

    static void showType(Double x) {
        System.out.println("Type: double");
    }

    public static void main(String[] args) {

        byte a = 10;
        byte b = 20;

        Object result1 = a + b;
        System.out.println("byte + byte = " + result1);
        System.out.print("Resulting ");
        showType((Integer) result1);

        char ch = 'A';
        int num = 10;

        Object result2 = ch + num;
        System.out.println("\nchar + int = " + result2);
        System.out.print("Resulting ");
        showType((Integer) result2);

        int x = 5;
        x *= 2.5;

        System.out.println("\nCompound Assignment: " + x);

        int p = 10, q = 3;

        System.out.println("Integer Division: " + (p / q));
        System.out.println("Floating Division: " + (p / (double) q));

        int large = 16777217;
        float f = large;

        System.out.println("Original int: " + large);
        System.out.println("Converted float: " + f);
    }
}
