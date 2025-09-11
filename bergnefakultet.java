import java.util.Scanner;
public class bergnefakultet {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        System.out.print("Deklarer n: ");
        int n = input.nextInt();
    int x = 1;

    while (n>1) {
        x = x * n;
        n--;
    }

    System.out.println("n! = " + x);
    }
}