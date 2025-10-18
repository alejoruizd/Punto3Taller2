package modelo;

import java.time.LocalDate;

public abstract class Cuenta {
    protected String numero;
    protected String nombreDueno;
    protected LocalDate fechaApertura;
    protected double saldo;

    public Cuenta(String numero, String nombreDueno, LocalDate fechaApertura, double saldoInicial) {
        this.numero = numero;
        this.nombreDueno = nombreDueno;
        this.fechaApertura = fechaApertura;
        this.saldo = saldoInicial;
    }

    // Getters
    public String getNumero() { return numero; }
    public String getNombreDueno() { return nombreDueno; }
    public LocalDate getFechaApertura() { return fechaApertura; }
    public double getSaldo() { return saldo; }

    // Consignaciones: sobrecarga (1) consignar simple
    public void consignar(double valor) {
        if (valor > 0) {
            saldo += valor;
        }
    }

    // Consignaciones: sobrecarga (2) consignar con origen (ej. "sucursal", "transferencia")
    // Estructura anidada incluida como requisito (if dentro de if)
    public void consignar(double valor, String origen) {
        if (valor > 0) {
            if (origen == null || origen.isEmpty()) {
                // si no se especifica origen, tratamos como consignación normal
                saldo += valor;
            } else {
                // ejemplo simple: si la consignación viene de "transferencia" aplicamos comisión 0
                if (origen.equalsIgnoreCase("transferencia")) {
                    saldo += valor; // sin comisión para transferencia interna
                } else {
                    // otras fuentes: se agrega el valor completo (podrías imputar reglas aquí)
                    saldo += valor;
                }
            }
        }
    }

    // Mostrar datos (común)
    public String mostrarDatos() {
        return String.format("Cuenta[%s] - Titular: %s - Apertura: %s - Saldo: %.2f",
                numero, nombreDueno, fechaApertura.toString(), saldo);
    }

    // Retirar: cada subclase define su comportamiento (sobrescritura)
    public abstract boolean retirar(double valor);

    @Override
    public String toString() {
        return mostrarDatos();
    }
}
