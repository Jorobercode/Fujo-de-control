import java.util.Locale;
import java.util.Scanner;

public class ejercicio3 {
    public static void main(String [] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Hola, Bienvenido al mejor parqueadero de la ciudad");

        System.out.println("Que tipo de vehiculo vas a parquear: carro , moto , bicicleta");
        String tipo = scanner.nextLine();

        System.out.println("digite la Hora de ingreso: ");
        double ingreso = scanner.nextDouble();

        double valorHora;
        switch (tipo) {
            case "carro":
                valorHora = 6000;
                break;
            case "moto":
                valorHora = 4000;
                break;
            case "bicicleta":
                valorHora = 2000;
            default:
                System.out.println("El tipo de vehiculo no es valido");
                return;
        }

        if (ingreso >= 20){
            valorHora = valorHora + (valorHora * 0.2);
        }

        System.out.println("El costo total de tu instancia en nuestro parqueadero es: " + valorHora);
        scanner.close();
    }
}
