package h2;
public class h2_main {
    public static void main(String[] args) {
        boolean x = false, y = false, a = false, b = false, c = false;
        int input = 10;
        
        x = (input == 10 || input == 11);
        y = (input == 11 || input == 1);
        
        a = (x && y);
        b = (x || (x != y));
        
        if (x && y) {
            c = false;
        } else if (x && !y) {
            c = true;
        } else if (!x && y) {
            c = false;
        } else {
            c = true;
        }
        
        System.out.println("input: " + input);
        System.out.println("x: " + x);
        System.out.println("y: " + y);
        System.out.println("a: " + a);
        System.out.println("b: " + b);
        System.out.println("c: " + c);
    }
}
