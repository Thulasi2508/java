import java.util.Scanner;

public class thulasi {
    public static void main(String[] args) {
        Scanner ob = new Scanner(System.in);

        int x, y, z;

        x = ob.nextInt();
        y = ob.nextInt();
        z = ob.nextInt();

        if (x >= y && x >= z) {
            System.out.println("x is bigger " + x);
        } else if (y >= x && y >= z) {
            System.out.println("y is bigger " + y);
        } else {
            System.out.println("z is bigger " + z);
        }
    }
}