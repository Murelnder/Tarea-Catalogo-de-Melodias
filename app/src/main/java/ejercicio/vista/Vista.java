package ejercicio.vista;

import java.util.Scanner;
import java.util.HashMap;
import java.util.HashSet;

import ejercicio.modelo.Melodia;

public class Vista {
    public Melodia capturarMelodia() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Ingrese el nombre de la cancion:");
        String nombreCacion = sc.nextLine();
        System.out.println("Ingrese el compositor:");
        String compositor = sc.nextLine();
        System.out.println("Ingrese el cantante:");
        String cantante = sc.nextLine();
        System.out.println("Ingrese el year de la cancion:");
        int year = Integer.parseInt(sc.nextLine());
        System.out.println("Ingrese el genero de la cancion:");
        String genero = sc.nextLine();
        System.out.println("Ingrese el precio de la cancion:");
        double precio = sc.nextDouble();
        sc.nextLine();
        System.out.println("Ingrese el formato:");
        String formato = sc.nextLine();

        Melodia melodia = new Melodia(nombreCacion, compositor, cantante, year, genero, precio, formato);
        return melodia;
    }

    public void exitoInsertar(Boolean bandera) {
        String cadena = bandera ? "Melodia agregada correctamente." : "La melodia ya existe en el catalogo.";
        System.out.println(cadena);
    }

    public void mostrarTodasLasMelodias(String cadenaMelodias) {
        System.out.println(cadenaMelodias);
    }

    public void mostrarCantidad(String cantidad) {
        System.out.println(cantidad);
    }

    public void mostrarMelodiaPorNombre(String melodia) {
        System.out.println(melodia);
    }

    public int mostrarMenu() {
        System.out.println("1. Insertar melodia");
        System.out.println("2. Mostrar cantidad de melodias en el catalogo");
        System.out.println("3. Mostrar todas las melodias");
        System.out.println("4. Mostrar la cantidad de canciones por Genero");
        System.out.println("5. Conocer melodia por el nombre de la cancion");
        System.out.println("6. Eliminar melodia por nombre");
        System.out.println("7. Qué melodías tiene un artista específico");
        System.out.println("8. Corregir los datos de una melodía");
        System.out.println("9. Cuales melodias tienen cierto genero");
        System.out.println("10. Salir");
        System.out.println("Seleccione una opcion: ");
        Scanner sc = new Scanner(System.in);
        int opcion = sc.nextInt();
        return opcion;
    }

    public void mostrarHashMap(HashMap hm) {
        System.out.println(hm);
    }

    public String tomarNombreMelodia() {
        Scanner sc = new Scanner(System.in);
        String song = sc.nextLine();
        return song;
    }

    public String leeCadena(String cadena) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduce el " + cadena);
        String cadena2 = sc.nextLine();
        return cadena2;
    }

    public void mostrarHashSet(HashSet hm) {
        System.out.println(hm);
    }

    public String capturarGenero(HashSet hm) {
        Scanner sc = new Scanner(System.in);
        String genero = "";
        System.out.println(hm);
        boolean check = false;
        do {
            System.out.println("\nIngrese el genero para mostrar las melodas de ese genero.");
            genero = sc.nextLine();
            if (hm.contains(genero)) {
                check = true;
            } else {
                System.out.println("\nEse genero no se encuentra en el catalogo.\nIntenta de nuevo.");
            }

        } while (!check);
        return genero;
    }

    public String capturarArtista() {
        Scanner sc = new Scanner(System.in);
        String artista = sc.nextLine();
        return artista;
    }

    public void mostrarMelodiasPorArtista(String cadena) {
        System.out.println(cadena);
    }

    public void miniMenuDatos() {
        System.out.println("\n1. Nombre de la melodia");
        System.out.println("\n2. Cantante de la melodia");
        System.out.println("\n3. Compositor de la melodia");
        System.out.println("\n4. Year de la melodia");
        System.out.println("\n5. Genero de la melodia");
        System.out.println("\n6. Precio de la melodia");
        System.out.println("\n7. Formato de la melodia");
    }

    public int corregirDatos(Melodia melodia) {
        Scanner sc = new Scanner(System.in);
        System.out.println(melodia.toString());
        int op = 0;
        do {
            miniMenuDatos();
            System.out.println("\nCual datos quiere corregir:");
            op = sc.nextInt();
            if (op < 0 && op < 7) {
                System.out.println("\nEsa opcion no es valida.\nIngrese una opcion valida.");
            }
        } while (op < 0 && op < 7);
        return op;
    }

    public void mostrarMelodiasXGenero(String cadena) {
        System.out.println(cadena);
    }
}