import clases.Persona;
import clases.CuentaBancaria;

public class Aplicación {
    public static void main(String[] args) {
    // Crear al menos tres instancias de Persona
    Persona persona1 = new Persona("Dagoberto", 62);
    Persona persona2 = new Persona("Clary", 18);
    Persona persona3 = new Persona("Santiago", 30);

    // Mostrar su información
    persona1.despliegaInformacion();
    persona2.despliegaInformacion();
    persona3.despliegaInformacion();

    // Crea al menos tres instancias de la clase CuentaBancaria, asociando cada una con una persona creada previamente.
    CuentaBancaria Cuenta1 = new CuentaBancaria(500000, persona1);
    CuentaBancaria Cuenta2 = new CuentaBancaria(300000, persona2);
    CuentaBancaria Cuenta3 = new CuentaBancaria(200000, persona3);

    System.out.println(Cuenta1);
    System.out.println(Cuenta2);
    System.out.println(Cuenta3);

    // Hacer depósitos y retiros
    Cuenta2.depositar(500);
    Cuenta2.depositar(0);   
    Cuenta1.retirar(200);
    Cuenta1.retirar(10000000);
    Cuenta1.retirar(0);

    System.out.println(CuentaBancaria.listaDeCuentasBancarias);
}
}