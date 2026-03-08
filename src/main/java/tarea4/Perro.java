package tarea4;

/**
 * Clase Perro, extiende Mamifero.
 */
public class Perro extends Mamifero {

    /** raza del perro */
    String raza;

    public Perro() {
    }

    /**
     * Constructor con nombre
     * @param nombre nombre del perro
     */
    public Perro(String nombre) {
        super(nombre);
    }

    @Override
    void dormir() {
        System.out.println("El perro debe dormir en funcion del ejercicio que realiza");
    }

    void ladrar() {
        System.out.println("Es una labor social de guarda");
    }

    void gruñir() {
        System.out.println("Es un sonido ronco y sostenido");
    }

    @Override
    void relacionar(Animal p) {
        System.out.println("Con el perro: " + p.getNombre());
    }

    /**
     * Muestra los datos del perro
     * @return cadena con el nombre
     */
    public String toString() {
        return "Perro: " + getNombre();
    }
}