package app;

import model.Direccion;
import model.Persona;
import model.Empleado;

public class Main {
    public static void main(String[] args) {

        // Creamos direcciones (composición: se usarán dentro de las personas)
        Direccion dir1 = new Direccion("Av. Lago", "123", "Llanquihue");
        Direccion dir2 = new Direccion("Calle Volcan", "456", "Puerto Varas");
        Direccion dir3 = new Direccion("Pasaje Los Robles", "789", "Frutillar");

        // Creamos una Persona normal (cliente)
        Persona cliente = new Persona("Camila Soto", "18.456.789-0",
                "camila.soto@correo.cl", dir1);

        // Creamos dos Empleados (heredan de Persona)
        Empleado guia = new Empleado("Diego Perez", "16.234.567-8",
                "diego.perez@llanquihuetour.cl", dir2, "Guia Turistico", 750000);

        Empleado operador = new Empleado("Valentina Rios", "17.345.678-9",
                "valentina.rios@llanquihuetour.cl", dir3, "Operador Logistico", 820000);

        // Mostramos los objetos por consola usando toString()
        System.out.println("=== Personas registradas en Llanquihue Tour ===");
        System.out.println("CLIENTE  -> " + cliente);
        System.out.println("EMPLEADO -> " + guia);
        System.out.println("EMPLEADO -> " + operador);
    }
}