package modelo;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class Banco {
    private List<Cuenta> cuentas;

    public Banco() {
        cuentas = new ArrayList<>();
    }

    public void agregarCuenta(Cuenta c) {
        cuentas.add(c);
    }

    public List<Cuenta> listarCuentas() {
        return new ArrayList<>(cuentas);
    }

    public Optional<Cuenta> buscarCuentaPorNumero(String numero) {
        return cuentas.stream()
                .filter(c -> c.getNumero().equals(numero))
                .findFirst();
    }

    // Ejemplo de operación que usa polimorfismo: transferencia entre cuentas
    public boolean transferir(String desde, String hacia, double monto) {
        Optional<Cuenta> oDesde = buscarCuentaPorNumero(desde);
        Optional<Cuenta> oHacia = buscarCuentaPorNumero(hacia);

        if (oDesde.isEmpty() || oHacia.isEmpty() || monto <= 0) return false;

        Cuenta cDesde = oDesde.get();
        Cuenta cHacia = oHacia.get();

        boolean retiroOk = cDesde.retirar(monto);
        if (retiroOk) {
            cHacia.consignar(monto);
            return true;
        } else {
            return false;
        }
    }
}
