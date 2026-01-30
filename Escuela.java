import java.util.Scanner;

public class Escuela {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int Personas = 0 , Hombres = 0, Mujeres = 0;
        char seguir = 's';
        final int EDAD_MINIMA = 1;

        while (seguir == 's' && seguir == 'S' ) {
            System.out.print(" ingresa el sexo H/M");
            char sexo = sc.next().toUpperCase().charAt(0);

            System.out.print("Ingrese la edad:");
            int edad = sc.nextInt();

            if (edad < EDAD_MINIMA){
                System.out.print("Edad invalida");

            } else {

                if (edad <= 15){
                    System.out.print("Eres un niño");
                } else if (edad <= 21){
                    System.out.print("Eres Adolecente ");
                } else if (edad <= 30) {
                    System.out.print("Eres un Adulto Joven");
                } else if (edad <=60){
                    System.out.print("Eres un Adulto ");
                } else {
                    System.out.print("Eres Adulto Mayor");
                }
            }
            switch (sexo) {
                case 'H':
                    Hombres ++;
                    Personas++;
                    break;
                case 'M':
                    Mujeres++;
                    Personas++;
                default:
                    System.out.print("dato invalido");
                    break;
            }

            System.out.print("Deseas continuar? s/n");
            seguir = sc.next().charAt(0);

        }

        System.out.print("Reporte:");
        System.out.print("total personas:" + Personas);
        System.out.print("total mujeres" + Mujeres);
        System.out.print("total hombres" + Hombres);
        System.out.print("----------------------------");


    

        


    }
    
}
