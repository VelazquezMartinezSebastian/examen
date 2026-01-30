import java.util.Scanner;

public class Escuela{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
    
        final int EDAD_MINIMA = 1;
   
        int Personas = 0;
        int Hombres = 0;
        int Mujeres = 0;
        char continuar = 's';

        while (continuar == 's' || continuar == 'S') {
            System.out.print("Ingrese el sexo H/M: ");
            char sexo = sc.next().toUpperCase().charAt(0);

            System.out.print("Ingrese la edad: ");
            int edad = sc.nextInt();

   
            if (edad < EDAD_MINIMA) {
                System.out.println("Edad no valida");
            } else {

                if (edad <= 15) {
                    System.out.println("eres niño");
                } else if (edad <= 21) {
                    System.out.println("eres adolecente");
                } else if (edad <= 30) {
                    System.out.println("eres adulto joven");
                } else if (edad <= 60) {
                    System.out.println("eres adulto");
                } else {
                    System.out.println("eres mayor");
                }
                switch (sexo) {
                    case 'H':
                        Hombres++;
                        Personas++;
                        break;
                    case 'M':
                        Mujeres++;
                        Personas++;
                        break;
                    default:
                        System.out.println("Sexo invalido");
                        break;
                }
            }

            System.out.print("quieres continuar? (s/n): ");
            continuar = sc.next().charAt(0);

        }
        System.out.println("Total de personas: " + Personas);
        System.out.println("Hombres : " + Hombres);
        System.out.println("Mujeres : " + Mujeres);
    
    }
}