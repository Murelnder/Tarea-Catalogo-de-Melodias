package ejercicio.modelo;

import java.util.Objects;

public class Melodia {
  String nombre;
  int year;
  String compositor;
  String genero;
  String cantante;
  double precio;
  String formato;

  public Melodia() {
    nombre = "Creeping death";
    year = 1984;
    cantante = "Metallica";
    precio = 1.99;
    formato = "mp3";
  }

  public Melodia(String nombre, String compositor, String cantante, int year, String genero, double precio,
      String formato) {
    this.nombre = nombre;
    this.compositor = compositor;
    this.cantante = cantante;
    this.year = year;
    this.genero = genero;
    this.precio = precio;
    this.formato = formato;
  }

  public boolean equals(Object obj) {
    if (this == obj) {
      return true;
    }
    if (obj == null) {
      return false;
    }
    if (getClass() != obj.getClass()) {
      return false;
    }
    final Melodia other = (Melodia) obj;
    if (this.year != other.year) {
      return false;
    }
    if (!Objects.equals(this.nombre, other.nombre)) {
      return false;
    }
    return Objects.equals(this.compositor, other.compositor);
  }

  public String getNombreCancion() {
    return nombre;
  }

  public void setNombreCancion(String name) {
    this.nombre = nombre;
  }

  public String getCompositor() {
    return compositor;
  }

  public void setCompositor(String compositor) {
    this.compositor = compositor;
  }

  public int getYear() {
    return year;
  }

  public void setYear(int year) {
    this.year = year;
  }

  public void setGenero(String genero) {
    this.genero = genero;
  }

  public String getCantante() {
    return cantante;
  }

  public void setCantante(String cantante) {
    this.cantante = cantante;
  }

  public double getPrecio() {
    return precio;
  }

  public void setPrecio(double precio) {
    this.precio = precio;
  }

  public String getFormato() {
    return formato;
  }

  public void setFormato(String formato) {
    this.formato = formato;
  }

  public String getGenero() {
    return genero;
  }

  public String toString() {
    return "Melodia{\n" + "Nombre de cancion:" + nombre +
        "\nCompositor:" + compositor +
        "\nCantante:" + cantante +
        "\nAño:" + year +
        "\nGenero: " + genero +
        "\nPrecio: " + precio +
        "\nFormato:" + formato +
        "\n}";
  }

}