package ejercicio.modelo;

import ejercicio.vista.Vista;

public class Main {
    public static void main(String[] args) {
        CatalogoMelodia modelo = new CatalogoMelodia();
        Vista vista = new Vista();
        Controlador controlador = new Controlador(modelo, vista);
        controlador.iniciar();
    }
}
