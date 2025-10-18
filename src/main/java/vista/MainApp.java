package vista;

import controlador.ControlBanco;

public class MainApp {
    public static void main(String[] args) {
        ControlBanco control = new ControlBanco();
        control.ejecutar();
    }
}
