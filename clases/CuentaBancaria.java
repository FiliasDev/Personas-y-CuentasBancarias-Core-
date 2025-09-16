package clases;
import java.util.ArrayList;
import java.util.Random;

public class CuentaBancaria {

    // Atributos
    
    public double saldo;
    public Persona titular;
    public int numeroCuenta;
    public static ArrayList<CuentaBancaria> listaDeCuentasBancarias = new ArrayList<>();

    // Constructor

    public CuentaBancaria(double saldo, Persona titular) {
        this.saldo = saldo;
        this.titular = titular;
        this.numeroCuenta = new Random().nextInt(900000) + 100000; // 100000 - 999999
        listaDeCuentasBancarias.add(this);
    }


    // G E T T E R S   Y   S E T T E R S

    // Getter Saldo

    public double getSaldo(){
        return saldo;
    }

    // Setter

    public void setSaldo(double saldo) {
    this.saldo = saldo;
}

    // Getter Titular

    public Persona getTitular(){
        return titular;
    }

    // Setter

    public void setTitular(Persona titular) {
    this.titular = titular;
}

    // Getter NumeroCuenta

    public int getNumeroCuenta(){
        return numeroCuenta;
    }

    // Setter

    public void setNumeroCuenta(int numeroCuenta) {
    this.numeroCuenta = numeroCuenta;
    }

    // Depositar(double monto): Añade el monto especificado al saldo de la cuenta.
    public void depositar(double monto) {
        if (monto > 0) {
            this.saldo += monto;
            System.out.println("Depósito de: $" + monto + ". Saldo actual de: $" + saldo);
        } else {
            System.out.println("Debes depositar un valor mayor a $0 :/ .");
        }
    }

    public void retirar(double monto) {
        if (monto < saldo){
            this.saldo -= monto;
            System.out.println("Retiro de $" + monto + ". Saldo actual es: $" + saldo);
        }
        else{
            System.out.println("Saldo actual es: $" + saldo + ". Por lo tanto, no se puede retirar el monto solicitado de: $" + monto + " :/ ");
        }
    }

    @Override
    public String toString() {
        System.out.println(" ");
        return "Titular de Cuenta: " + titular.getNombrePersona() + ", Saldo: " + saldo;
    }

    public void imprimeInformacionDeTodasLasCuentas() {
    System.out.println(listaDeCuentasBancarias);
    }
}