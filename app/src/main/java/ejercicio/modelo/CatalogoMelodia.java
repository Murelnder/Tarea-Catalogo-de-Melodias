package ejercicio.modelo;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

public class CatalogoMelodia {
  private ArrayList<Melodia> melodias;

  public CatalogoMelodia() {
    melodias = new ArrayList<>();
  }

  public boolean agregarMelodia(Melodia melodia) {
    boolean bandera = true;
    for (Melodia melodia1 : melodias) {
      if (melodia1.equals(melodia)) {
        bandera = false;
      }
      if (melodia1.getCantante().equalsIgnoreCase(melodia.getCantante()) && melodia1.getYear() == melodia.getYear()) {

      } else
        bandera = true;
    }
    if (bandera) {
      melodias.add(melodia);
    }
    return bandera;
  }

  public String getCantidadDeMelodias() {
    String cadena = "";
    if (melodias.isEmpty()) {
      cadena = "\nNo se ha introducido ninguna melodía.\nEn el menú presione opción 1 para agregar una melodía primero.\n";
    } else {
      cadena = "\nCantidad de melodias en el catalogo:" + melodias.size() + "\n";
    }
    return cadena;
  }

  public String mostrarMelodias() {
    String cadena = "";
    for (Melodia melodia : melodias) {
      cadena += melodia + "\n";
    }
    return cadena;
  }

  public String getMelodiaTitulo(String song) {
    int verificacion = 0;
    String cadena = "";
    for (Melodia melodia : melodias) {
      if (melodia.getNombreCancion().equalsIgnoreCase(song)) {
        verificacion = 1;
        cadena = melodia.toString();
        break;
      }
    }
    if (verificacion == 0) {
      cadena = "No se encontro una melodia con ese nombre.";
    }
    return cadena;
  }

  public Melodia getMelodiaEspecifica(String nombre) {
    Melodia melodiaModificar = null;
    for (Melodia melodia : melodias) {
      if (melodia.getNombreCancion().equalsIgnoreCase(nombre))
        ;
      melodiaModificar = melodia;
    }
    return melodiaModificar;
  }

  public void corregirDatos(Melodia melodiaCorregida, String nombre) {
    for (Melodia melodia : melodias) {
      if (melodia.getNombreCancion().equalsIgnoreCase(nombre)) {
        melodia.setNombreCancion(melodiaCorregida.getNombreCancion());
        melodia.setCantante(melodiaCorregida.getCantante());
        melodia.setCompositor(melodiaCorregida.getCompositor());
        melodia.setYear(melodiaCorregida.getYear());
        melodia.setGenero(melodiaCorregida.getGenero());
        melodia.setPrecio(melodiaCorregida.getPrecio());
        melodia.setFormato(melodiaCorregida.getFormato());
      }
    }
  }

  public void eliminarMelodiaPorNombre(String cancionEliminar) {
    boolean eliminardo = melodias.removeIf(melodia -> melodia.getNombreCancion().equalsIgnoreCase(cancionEliminar));
    if (eliminardo) {
      System.out.println("La cancion:" + cancionEliminar + " fue elimanda.");
    } else {
      System.out.println("No se encontro una cancion con el nombre:" + cancionEliminar);
    }
  }

  public String melodiasPorArtista(String artista) {
    String cadena = "\nMelodias con el artista:" + artista;
    for (Melodia melodia : melodias) {
      if (melodia.getCompositor().equalsIgnoreCase(artista)) {
        cadena += "\n" + melodia.toString();
      }
    }
    if (cadena.equalsIgnoreCase("")) {
      cadena = "\nNo se encontraron canciones con ese nombre de artista.";
    } else {
    }
    return cadena;
  }

  public String melodiasPorGenero(String genero) {
    String cadena = "";
    for (Melodia melodia : melodias) {
      if (melodia.getGenero().equalsIgnoreCase(genero)) {
        cadena += melodia.toString() + "\n";
      }
    }

    return cadena;
  }

  public HashMap cantidadGeneroMelodias() {
    HashMap<String, Integer> mapa = new HashMap<>();
    for (Melodia melodia : melodias) {
      if (!mapa.containsKey(melodia.getGenero())) {
        mapa.put(melodia.getGenero(), 1);

      } else {
        int valor = mapa.get(melodia.getGenero());
        valor++;
        mapa.put(melodia.getGenero(), valor);
      }
    }
    return mapa;
  }

  public HashSet recoperarTodasLosGeneros() {
    HashSet hs = new HashSet();
    for (Melodia melodia : melodias) {
      hs.add(melodia.getGenero());
    }
    return hs;
  }
}