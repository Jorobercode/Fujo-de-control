import java.util.Scanner;

public class ejercicio4 {
    public static void main(String [] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Bienvenido a la mejor tienda de moda virtual del mundo");

        System.out.println("¿Qué deseas comprar hoy?, un pantalon, una camisa, una chaqueta");
        String prenda = scanner.nextLine();

        System.out.println("¿Cuantas prendas vas a llevar?");
        int cantidad = scanner.nextInt();

        double precioPrenda;
        switch (prenda) {
            case "pantalon":
                precioPrenda = 50000;
                break;
            case "camisa":
                precioPrenda = 120000;
                break;
            case "chaqueta":
                precioPrenda = 200000;
                break;
            default:
                System.out.println("El tipo de prenda no es valido");
                return;
        }

        double total = precioPrenda * cantidad;
        if (cantidad > 5){
            total -= total * 0.05;
        }

        System.out.println("El total de tu compra es: " + total);

        scanner.close();
    }
}
