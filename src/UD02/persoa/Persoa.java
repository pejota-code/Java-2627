package UD02.persoa;

public class Persoa {
    private String nombre;
    private int añoNacimiento;


    public Persoa() {
        this.nombre = "desconocido";
        this.añoNacimiento = -1;
    }

    public Persoa(String nombre, int añoNacimiento) {
        this.nombre = nombre;
        this.añoNacimiento = añoNacimiento;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getAñoNacimiento() {
        return añoNacimiento;
    }

    public void setAñoNacimiento(int añoNacimiento) {
        this.añoNacimiento = añoNacimiento;
    }
}
