package UD01.Bucles;

public class UD01_T3 {
    public static void main(String[] args) {
        int i = 0;
        System.out.println("Calculando multiplos de 5 con do-while...");
        do {
            if (i%5==0){
                System.out.println("-"+i);
            }
            i++;
        } while (i < 101);
    }
}
