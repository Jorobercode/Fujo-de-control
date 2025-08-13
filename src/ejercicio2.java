import java.util.Scanner;

public class ejercicio2 {
    public static void main(String [] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Bienvenido a nuestra Veterinaria");
        System.out.println("Ingresa el tipo de tu mascota, es decir: perro , gato , ave , otro: ");
        String tipo = scanner.nextLine();

        System.out.println("¿Cual es la edad tiene tu mascota?, ingresa la edad en años: ");
        int edad = scanner.nextInt();

        String veterinario;

        switch (tipo) {
            case "perro":
                veterinario = "Dr Jordan: Especialista en caninos";
                break;
            case "gato":
                veterinario = "Dr Mariana: Especialista en felinos, Doctorado en Gatos";
                break;
            case "ave":
                veterinario = "Dr Manuel: Especialista en aves";
                break;
            default:
                veterinario = "Dr Juanita: Especialista en especies menores";
        }

        String vacunas = "no tequiere vacunacion";
        if ((tipo.equals("perro") || tipo.equals("gato")) && edad > 5) {
            vacunas = "Se recomienda vacunación adicional.";
        }

        System.out.println("El veterinario encargado de atender a tu mascota es: "+ veterinario);

        System.out.println(vacunas);

        scanner.close();


    }
}
