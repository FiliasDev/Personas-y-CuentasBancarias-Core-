package clases;

public class Persona {

    // Atributos

    public String nombre;
    public int edad;

        // Constructor

        public Persona(String nombre, int edad) {
            this.edad = edad;
            this.nombre = nombre;
    }

    // Getters y Setters

    public String getNombrePersona() {
    return nombre;
}

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    //Método
    
    public void despliegaInformacion() {
        System.out.println("");
        System.out.println("Datos de la persona:");
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad);
    }
}
