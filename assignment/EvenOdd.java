public class EvenOdd {
    public static String checkEvenOdd(int num) {
        if (num % 2 == 0)
            return "Even";
        else
            return "Odd";
    }

    public static void main(String[] args) {
        System.out.println(checkEvenOdd(10));
    }
}
