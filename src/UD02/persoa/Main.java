package UD02.persoa;

public class Main {
    static void main() {
        Persoa pepe = new Persoa("Pepe", 2002);
        Persoa maria = new Persoa("Maria", 2004);

        System.out.println(pepe.getNombre());
        System.out.println(pepe.getAñoNacimiento());

        maria.setNombre("Maria Cristina");
        System.out.println(maria.getNombre());

        Persoa juan = new Persoa();
        System.out.println(juan.getNombre() + " " + juan.getAñoNacimiento());
    }
}
