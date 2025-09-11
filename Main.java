import java.util.Scanner;


public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Brutto inntekt ");
        double brutto = input.nextDouble();



        if (brutto <= 208050 )
            System.out.print( "Du må betale " +(brutto * (0 / 100))+ " Kroner i skatt");

        else if ( brutto > 208050 && brutto <= 292850)
        System.out.print( "Du må betale " + (brutto * (1.7 / 100)) + " Kroner i skatt");

        else if ( brutto > 292851 && brutto <= 670000)
            System.out.print( "Du må betale " + (brutto * (4.0 / 100)) + " Kroner i skatt");

        else if ( brutto > 670001 && brutto <= 937900)
            System.out.print( "Du må betale " + (brutto * (13.7 / 100)) + " Kroner i skatt");

        else if ( brutto > 937901 && brutto <= 1350000)
            System.out.print( "Du må betale " + (brutto * (16.7 / 100)) + " Kroner i skatt");

        else if ( brutto > 1350001 )
            System.out.print( "Du må betale " + (brutto * (17.7 / 100)) + " Kroner i skatt");
    }
    }
