package InterviewPractice;

public class SwapWithoutThirdVariable {

    public static void main(String[] args) {

        // Original values
        int a = 5;
        int b = 10;
        System.out.println("Original values: a = " + a + ", b = " + b);

        // ----- Method 1: Using addition and subtraction -----
        int x = a;
        int y = b;
        x = x + y;  // sum
        y = x - y;  // original x
        x = x - y;  // original y
        System.out.println("After Method 1 (a+b & a-b): x = " + x + ", y = " + y);

        // ----- Method 2: Using multiplication and division -----
        int m = a;
        int n = b;
        // Make sure neither m nor n is zero to avoid division by zero
        m = m * n;  // product
        n = m / n;  // original m
        m = m / n;  // original n
        System.out.println("After Method 2 (a*b & a/b): m = " + m + ", n = " + n);

        // ----- Method 3: Using XOR -----
        int p = a;
        int q = b;
        p = p ^ q;  // XOR
        q = p ^ q;  // original p
        p = p ^ q;  // original q
        System.out.println("After Method 3 (XOR): p = " + p + ", q = " + q);
    }
}