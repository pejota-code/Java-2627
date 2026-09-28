package UD01.Monitoreo;

import java.util.Random;

public class Sensor1 {
    public static void main(String[] args) throws InterruptedException {
        Random rand = new Random();
        int tmax = 30, tmin = 15, Atemp = 0;
        int tempMax = 10, tempMin = 40, tempSuma = 0, tempMedia;

        int hmax = 70, hmin = 30, Ahum = 0;
        int humMax = 20, humMin = 90, humSuma = 0, humMedia = 0;

        int Apres = 0;
        int lecturas = 0;
        String presencia;
        int tempAlarmas = 0, humAlarmas = 0, presAlarmas = 0;

        final int LECTURAS_ANOMALAS = 3;
        final int SENSIBILIDAD = 5000;
        while (true) {
            lecturas++;

            int temp = rand.nextInt(10, 41);
            int hum = rand.nextInt(20, 91);
            int pres = rand.nextInt(0, 2);

            //Temperatura
            if (temp > tempMax) tempMax = temp;
            if (temp < tempMin) tempMin = temp;
            tempSuma += temp;
            tempMedia = tempSuma / lecturas;
            if (temp > tmax || temp < tmin) {
                Atemp++;
            } else {
                Atemp = 0;
            }
            if (Atemp == LECTURAS_ANOMALAS) {
                System.out.println("¡Alarma! Sensor de temperatura activado");
                Atemp = 0;
                tempAlarmas++;
            }

            //Humedad
            if (hum > humMax) humMax = hum;
            if (hum < humMin) humMin = hum;
            humSuma += hum;
            humMedia = humSuma / lecturas;
            if (hum > hmax || hum < hmin) {
                Ahum++;
            } else {
                Ahum = 0;
            }
            if (Ahum == LECTURAS_ANOMALAS) {
                System.out.println("¡Alarma! Sensor de humedad activado");
                Ahum = 0;
                humAlarmas++;
            }

            //Presencia
            if (pres > 0) {
                presencia = "SI";
                Apres++;
            } else {
                presencia = "NO";
                Apres = 0;
            }
            if (Apres == LECTURAS_ANOMALAS) {
                System.out.println("Alarma! Sensor de presencia activado");
                Apres = 0;
                presAlarmas++;
            }

            System.out.println("Sistema de monitoreo de sensores y alarmas");
            System.out.println("Lecturas actuales");
            System.out.println("\t- Temperatura: " + temp + "ºC");
            System.out.println("\t- Humedad: " + hum + "%");
            System.out.println("\t- Presencia: " + presencia);

            System.out.println("Estadísticas");
            System.out.println("\t- Temperatura: Máximo = " + tempMax + "ºC, Mínimo = " + tempMin + "ºC, Promedio = " + tempMedia + "ºC");
            System.out.println("\t- Humedad: Máximo = " + humMax + "%, Mínimo = " + humMin + "%, Promedio = " + humMedia + "%");

            System.out.println("Total Alarmas Generadas:");
            System.out.println("\t- Temperatura: " + tempAlarmas);
            System.out.println("\t- Humedad: " + humAlarmas);
            System.out.println("\t- Presencia: " + presAlarmas);
            Thread.sleep(SENSIBILIDAD);
        }
    }
}
