package ejercicio.modelo;

import ejercicio.vista.Vista;
import java.util.HashMap;
import java.util.Scanner;
import java.util.HashSet;

class Controlador {
    private CatalogoMelodia modelo;
    private Vista vista;

    public Controlador(CatalogoMelodia modelo, Vista vista) {
        this.modelo = modelo;
        this.vista = vista;
    }

    public void insertarMelodia() {
        Melodia melodia = vista.capturarMelodia();
        boolean bandera = modelo.agregarMelodia(melodia);
        vista.exitoInsertar(bandera);
    }

    public void cantidadMelodias() {
        vista.mostrarCantidad(modelo.getCantidadDeMelodias());
    }

    public void mostrarMelodias() {
        String cadena = modelo.mostrarMelodias();
        vista.mostrarTodasLasMelodias(cadena);
    }

    public void mostarMelodiaPorNombre() {
        String cancion = vista.tomarNombreMelodia();
        vista.mostrarMelodiaPorNombre(modelo.getMelodiaTitulo(cancion));
    }

    public void eliminarMelodiaPorNombre() {
        modelo.eliminarMelodiaPorNombre(vista.tomarNombreMelodia());
    }

    public void mostrarMelodiasPorArtista() {
        vista.mostrarMelodiasPorArtista(modelo.melodiasPorArtista(vista.capturarArtista()));
    }

    public void corregirDatos() {
        Scanner sc = new Scanner(System.in);
        String melodia = vista.tomarNombreMelodia();
        Melodia melodiaParaModificar = modelo.getMelodiaEspecifica(melodia);
        int op = vista.corregirDatos(melodiaParaModificar);
        switch (op) {
            case 1:
                System.out.println("Ingrese el nombre de la cancion:");
                String nombreCacion = sc.nextLine();
                melodiaParaModificar.setNombreCancion(nombreCacion);
                break;
            case 2:
                System.out.println("Ingrese el compositor:");
                String compositor = sc.nextLine();
                melodiaParaModificar.setCompositor(compositor);
                break;
            case 3:
                System.out.println("Ingrese el cantante:");
                String cantante = sc.nextLine();
                melodiaParaModificar.setCantante(cantante);
                break;
            case 4:
                System.out.println("Ingrese el year de la cancion:");
                int year = Integer.parseInt(sc.nextLine());
                melodiaParaModificar.setYear(year);
                break;
            case 5:
                System.out.println("Ingrese el genero de la cancion:");
                String genero = sc.nextLine();
                melodiaParaModificar.setGenero(genero);
                break;
            case 6:
                System.out.println("Ingrese el precio de la cancion:");
                double precio = sc.nextDouble();
                melodiaParaModificar.setPrecio(precio);
                break;
            case 7:
                System.out.println("Ingrese el formato:");
                String formato = sc.nextLine();
                melodiaParaModificar.setFormato(formato);
                break;
        }
        modelo.corregirDatos(melodiaParaModificar, melodia);
    }

    public void iniciar() {
        int opcion;
        do {
            opcion = vista.mostrarMenu();
            switch (opcion) {
                case 1:
                    insertarMelodia();
                    break;
                case 2:
                    cantidadMelodias();
                    break;
                case 3:
                    mostrarMelodias();
                    break;
                case 4:
                    mostrarCantidadXGenro();
                    break;
                case 5:
                    System.out.println("\nIntroduce el nombre de la melodía para conocer sus datos:");
                    mostarMelodiaPorNombre();
                    break;
                case 6:
                    System.out.println("Introduce el nombre de la melodía que desea eliminar:");
                    eliminarMelodiaPorNombre();
                    break;
                case 7:
                    System.out.println("Introduce un artista para conocer sus melodias:");
                    mostrarMelodiasPorArtista();
                    break;
                case 8:
                    System.out.println(
                            "\nCual melodía deseas corregir\nIngrese el nombre de la melodia para corregir los datos de esa melodia");
                    mostrarMelodias();
                    corregirDatos();
                    break;
                case 9:
                    mostrarMelodiasXGenero();
                    break;
                case 10:
                    System.out.println("Adios");
                    break;
                default:
                    System.out.println("Seleccion una opcion valida");

            }
        } while (opcion != 10);
    }

    public void mostrarCantidadXGenro() {
        HashMap<String, Integer> hm = modelo.cantidadGeneroMelodias();
        vista.mostrarHashMap(hm);
    }

    public void mostrarMelodiasXGenero() {
        HashSet hm = modelo.recoperarTodasLosGeneros();
        String genero;
        genero = vista.capturarGenero(hm);
        vista.mostrarMelodiasXGenero(modelo.melodiasPorGenero(genero));
    }

}
