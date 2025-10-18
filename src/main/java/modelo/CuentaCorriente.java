package modelo;

import java.time.LocalDate;

public class CuentaCorriente extends Cuenta {
    private double cupoSobregiro; // valor máximo de sobregiro (positivo), la cuenta puede quedar hasta -cupoSobregiro

    public CuentaCorriente(String numero, String nombreDueno, LocalDate fechaApertura, double saldoInicial, double cupoSobregiro) {
        super(numero, nombreDueno, fechaApertura, saldoInicial);
        this.cupoSobregiro = cupoSobregiro;
    }

    public double getCupoSobregiro() { return cupoSobregiro; }

    // Retiro: permite sobregiro hasta cupo
    @Override
    public boolean retirar(double valor) {
        if (valor <= 0) return false;

        // permitimos que saldo quede en negativo hasta -cupoSobregiro
        double limiteNegativo = -Math.abs(cupoSobregiro);

        // estructura anidada de validación (ejemplo)
        if (saldo >= valor) {
            saldo -= valor;
            return true;
        } else {
            double disponibleConCupo = saldo + cupoSobregiro;
            if (disponibleConCupo >= valor) {
                // permitimos retirar (saldo puede ser negativo)
                saldo -= valor;
                // opcional: ajustar el cupo si quieres trackear uso
                return true;
            } else {
                return false;
            }
        }
    }

    // Sobrecarga ejemplo: retirar con motivo (permite generar comprobante)
    public boolean retirar(double valor, String motivo) {
        // podríamos registrar el motivo en un log; por ahora reutilizamos retirar(valor)
        return retirar(valor);
    }

    @Override
    public String mostrarDatos() {
        return super.mostrarDatos() + String.format(" [Corriente, CupoSobregiro=%.2f]", cupoSobregiro);
    }
}
