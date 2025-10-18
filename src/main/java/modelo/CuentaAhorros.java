package modelo;

import java.time.LocalDate;

public class CuentaAhorros extends Cuenta {
    private double interesAnual; // ej. 0.02 = 2%

    public CuentaAhorros(String numero, String nombreDueno, LocalDate fechaApertura, double saldoInicial, double interesAnual) {
        super(numero, nombreDueno, fechaApertura, saldoInicial);
        this.interesAnual = interesAnual;
    }

    public double getInteresAnual() { return interesAnual; }

    // Retiro: solo si hay saldo suficiente
    @Override
    public boolean retirar(double valor) {
        if (valor <= 0) return false;
        if (saldo >= valor) {
            saldo -= valor;
            return true;
        }
        return false;
    }

    // Sobrecarga: calcularInteres() y calcularInteres(meses)
    public double calcularInteres() {
        return saldo * interesAnual;
    }

    public double calcularInteres(int meses) {
        if (meses <= 0) return 0;
        double tasaMensual = interesAnual / 12.0;
        double interes = saldo * tasaMensual * meses;
        return interes;
    }

    @Override
    public String mostrarDatos() {
        return super.mostrarDatos() + String.format(" [Ahorros, Interés anual=%.4f]", interesAnual);
    }
}
