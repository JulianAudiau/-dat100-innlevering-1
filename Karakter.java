import java.util.Scanner;


public class Karakter {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

            for (int p = 0; p < 3; p++) {
                System.out.print("Poengsum  ");
                int poeng = input.nextInt();

            while (poeng < 0 || poeng > 100){
                System.out.print("Ugyldig poengsum ");
            poeng = input.nextInt();
        }

            if (poeng <= 39)
                System.out.println("F");


            else if (poeng <= 49)
                System.out.println("E");

            else if (poeng <= 59)
                System.out.println("D");

            else if (poeng <= 79)
                System.out.println("C");

            else if (poeng <= 89)
                System.out.println("B");

            else  System.out.println("A");




        }
        input.close();
    }

    }
