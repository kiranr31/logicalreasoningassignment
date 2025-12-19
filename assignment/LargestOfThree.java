// Largest of Three Numbers
public class LargestOfThree {
    public static int largest(int a, int b, int c) {
        int max = a;

        if (b > max)
            max = b;
        if (c > max)
            max = c;

        return max;
    }

    public static void main(String[] args) {
        System.out.println(largest(10, 25, 15));
    }
}
