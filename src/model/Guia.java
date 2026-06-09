package model;

public class Guia extends Persona {
    private String especialidad;

    public Guia(String rut, String nombre, Direccion direccion, String especialidad) {
        super(rut, nombre, direccion);
        this.especialidad = especialidad;
    }

    public String getEspecialidad() { return especialidad; }
    public void setEspecialidad(String especialidad) { this.especialidad = especialidad; }

    @Override
    public String toString() {
        return "[GUÍA] " + super.toString() + " | Especialidad: " + especialidad;
    }
}