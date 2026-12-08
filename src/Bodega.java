import java.util.Scanner;

public class Bodega {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] codigos = new String[10];
        String[] nombres = new String[10];
        int[] cantidades = new int[10];

        codigos[0] = "P01"; nombres[0] = "Arroz"; cantidades[0] = 20;
        codigos[1] = "P02"; nombres[1] = "Aceite"; cantidades[1] = 4;
        int total = 2;

        int opcion = 0;
        while (opcion != 5) {
            System.out.println("\n1. Listar 2. Ingresar 3. Despachar 4. Alertas 5. Salir");
            System.out.print("Opcion: ");
            while (!sc.hasNextInt()) {
                System.out.print("Ingrese numero valido: ");
                sc.next();
            }
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    for (int i = 0; i < total; i++) {
                        System.out.println(codigos[i] + " - " + nombres[i] + ": " + cantidades[i]);
                    }
                    break;
                case 2:
                    if (total < 10) {
                        System.out.print("Codigo: ");
                        codigos[total] = sc.nextLine();
                        System.out.print("Nombre: ");
                        nombres[total] = sc.nextLine();
                        System.out.print("Cantidad: ");
                        while (!sc.hasNextInt()) {
                            System.out.print("Ingrese numero valido: ");
                            sc.next();
                        }
                        int cant = sc.nextInt();
                        sc.nextLine();
                        if (cant > 0) {
                            cantidades[total] = cant;
                            total++;
                            System.out.println("Producto ingresado");
                        } else {
                            System.out.println("Cantidad invalida");
                        }
                    } else {
                        System.out.println("Bodega llena");
                    }
                    break;
                case 3:
                    System.out.print("Codigo a despachar: ");
                    String cod = sc.nextLine();
                    int pos = -1;
                    for (int i = 0; i < total; i++) {
                        if (codigos[i].equals(cod)) {
                            pos = i;
                        }
                    }
                    if (pos != -1) {
                        System.out.print("Monto: ");
                        while (!sc.hasNextInt()) {
                            System.out.print("Ingrese numero valido: ");
                            sc.next();
                        }
                        int monto = sc.nextInt();
                        sc.nextLine();
                        if (monto > 0 && monto <= cantidades[pos]) {
                            cantidades[pos] -= monto;
                            System.out.println("Despacho exitoso");
                        } else {
                            System.out.println("Stock insuficiente o monto invalido");
                        }
                    } else {
                        System.out.println("Producto no encontrado");
                    }
                    break;
                case 4:
                    for (int i = 0; i < total; i++) {
                        if (cantidades[i] <= 5) {
                            System.out.println("ALERTA STOCK BAJO: " + nombres[i] + " (" + cantidades[i] + ")");
                        }
                    }
                    break;
                case 5:
                    System.out.println("Saliendo...");
                    break;
                default:
                    System.out.println("Opcion incorrecta");
            }
        }
    }
}