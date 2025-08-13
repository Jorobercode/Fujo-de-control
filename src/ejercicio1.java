import java.util.Scanner;

public class ejercicio1 {
    public static void main(String [] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Hola es un gusto tenerte en nuestra tienda");

        System.out.println("¿cuentas con nuestra menbresia?: ");
        String menbresia = scanner.nextLine();

        System.out.print("Ingresa el valor de tu compra: ");
        double totalCom = scanner.nextDouble();

        System.out.print("¿Cuanto productos vas a cancelar?: ");
        int totalpro = scanner.nextInt();

        if (menbresia.equals("si")) {
            totalCom = totalCom - (totalCom * 0.10);
        }

        if (totalpro > 10) {
            totalCom = totalCom - (totalCom * 0.05);
        }

        System.out.println("El total a pagar es: $" + totalCom);

        scanner.close();

    }
}
