package controlador;

import modelo.*;

import java.time.LocalDate;
import java.util.Optional;
import java.util.Scanner;

public class ControlBanco {
    private Banco banco;
    private Scanner sc;

    public ControlBanco() {
        banco = new Banco();
        sc = new Scanner(System.in);
    }

    public void ejecutar() {
        System.out.println("=== SISTEMA BANCARIO - BancoApp ===");

        boolean salir = false;
        while (!salir) {
            System.out.println("\n1. Crear cuenta de Ahorros");
            System.out.println("2. Crear cuenta Corriente");
            System.out.println("3. Listar cuentas");
            System.out.println("4. Consignar");
            System.out.println("5. Retirar");
            System.out.println("6. Transferir");
            System.out.println("7. Mostrar datos de cuenta");
            System.out.println("8. Salir");
            System.out.print("Seleccione opción: ");

            int opt = Integer.parseInt(sc.nextLine());
            switch (opt) {
                case 1: crearCuentaAhorros(); break;
                case 2: crearCuentaCorriente(); break;
                case 3: listarCuentas(); break;
                case 4: consignar(); break;
                case 5: retirar(); break;
                case 6: transferir(); break;
                case 7: mostrarDatosCuenta(); break;
                case 8: salir = true; break;
                default: System.out.println("Opción inválida");
            }
        }
        System.out.println("Saliendo del sistema. ¡Gracias!");
    }

    private void crearCuentaAhorros() {
        System.out.println("--- Crear Cuenta Ahorros ---");
        System.out.print("Número: "); String numero = sc.nextLine();
        System.out.print("Nombre dueño: "); String nombre = sc.nextLine();
        System.out.print("Saldo inicial: "); double saldo = Double.parseDouble(sc.nextLine());
        System.out.print("Interés anual (ej. 0.02): "); double interes = Double.parseDouble(sc.nextLine());
        CuentaAhorros ca = new CuentaAhorros(numero, nombre, LocalDate.now(), saldo, interes);
        banco.agregarCuenta(ca);
        System.out.println("Cuenta de ahorros creada.");
    }

    private void crearCuentaCorriente() {
        System.out.println("--- Crear Cuenta Corriente ---");
        System.out.print("Número: "); String numero = sc.nextLine();
        System.out.print("Nombre dueño: "); String nombre = sc.nextLine();
        System.out.print("Saldo inicial: "); double saldo = Double.parseDouble(sc.nextLine());
        System.out.print("Cupo sobregiro: "); double cupo = Double.parseDouble(sc.nextLine());
        CuentaCorriente cc = new CuentaCorriente(numero, nombre, LocalDate.now(), saldo, cupo);
        banco.agregarCuenta(cc);
        System.out.println("Cuenta corriente creada.");
    }

    private void listarCuentas() {
        System.out.println("--- Listado de cuentas ---");
        for (Cuenta c : banco.listarCuentas()) {
            System.out.println(c.mostrarDatos());
        }
    }

    private void consignar() {
        System.out.print("Número de cuenta: "); String numero = sc.nextLine();
        Optional<Cuenta> oc = banco.buscarCuentaPorNumero(numero);
        if (oc.isEmpty()) { System.out.println("Cuenta no encontrada."); return; }
        System.out.print("Valor a consignar: "); double valor = Double.parseDouble(sc.nextLine());
        System.out.print("Origen (opcional, deja vacío): "); String origen = sc.nextLine();
        if (origen == null || origen.isBlank()) {
            oc.get().consignar(valor);
        } else {
            oc.get().consignar(valor, origen);
        }
        System.out.println("Consignación realizada. Saldo actual: " + oc.get().getSaldo());
    }

    private void retirar() {
        System.out.print("Número de cuenta: "); String numero = sc.nextLine();
        Optional<Cuenta> oc = banco.buscarCuentaPorNumero(numero);
        if (oc.isEmpty()) { System.out.println("Cuenta no encontrada."); return; }
        System.out.print("Valor a retirar: "); double valor = Double.parseDouble(sc.nextLine());
        boolean ok;
        if (oc.get() instanceof CuentaCorriente) {
            // pedir motivo opcional y usar sobrecarga
            System.out.print("Motivo (opcional): "); String motivo = sc.nextLine();
            if (motivo == null || motivo.isBlank()) {
                ok = oc.get().retirar(valor);
            } else {
                ok = ((CuentaCorriente) oc.get()).retirar(valor, motivo);
            }
        } else {
            ok = oc.get().retirar(valor);
        }
        System.out.println(ok ? "Retiro exitoso. Saldo: " + oc.get().getSaldo() : "Retiro denegado. Saldo insuficiente.");
    }

    private void transferir() {
        System.out.print("Cuenta origen: "); String desde = sc.nextLine();
        System.out.print("Cuenta destino: "); String hacia = sc.nextLine();
        System.out.print("Monto: "); double monto = Double.parseDouble(sc.nextLine());
        boolean ok = banco.transferir(desde, hacia, monto);
        System.out.println(ok ? "Transferencia exitosa" : "Transferencia fallida");
    }

    private void mostrarDatosCuenta() {
        System.out.print("Número de cuenta: "); String numero = sc.nextLine();
        Optional<Cuenta> oc = banco.buscarCuentaPorNumero(numero);
        if (oc.isPresent()) {
            System.out.println(oc.get().mostrarDatos());
        } else {
            System.out.println("Cuenta no encontrada.");
        }
    }
}
