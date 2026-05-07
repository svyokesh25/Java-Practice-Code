package operators;
public class Unary{
    public static void main(String[] args) {
        int x = 5;

        System.out.println(++x); // pre-increment: 6
        System.out.println(x++); // post-increment: 6 (x becomes 7 after)
        System.out.println(--x); // pre-decrement: 6
        System.out.println(x--); // post-decrement: 6 (x becomes 5 after)
        System.out.println(-x);  // unary minus: -5
        System.out.println(!true); // logical NOT: false
    }
}