package model;

public class Empleado extends Persona {
    private String cargo;
    private int sueldo;

    public Empleado(String nombre, String rut, String email, Direccion direccion,
                    String cargo, int sueldo) {
        super(nombre, rut, email, direccion);
        this.cargo = cargo;
        this.sueldo = sueldo;
    }

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    public int getSueldo() {
        return sueldo;
    }

    public void setSueldo(int sueldo) {
        this.sueldo = sueldo;
    }

    @Override
    public String toString() {
        return super.toString() +
               " | Cargo: " + cargo +
               " | Sueldo: $" + sueldo;
    }
}