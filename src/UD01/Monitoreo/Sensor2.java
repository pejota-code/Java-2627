package UD01.Monitoreo;

import java.util.Random;
import java.util.Scanner;

public class Sensor2 {
    public static void main(String[] args) throws InterruptedException {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        final String AZUL = "\u001b[34m";
        final String ROJO = "\u001b[31m";
        final String VERDE = "\u001b[32m";
        final String RESET = "\u001B[0m";

        final int LECTURAS_ANOMALAS = 3;
        final int SENSIBILIDAD = 2000;

        int tmax = 30, tmin = 15, Atemp = 0;
        int tempMax = 10, tempMin = 40, tempSuma = 0, tempMedia;

        int hmax = 70, hmin = 30, Ahum = 0;
        int humMax = 20, humMin = 90, humSuma = 0, humMedia = 0;

        int Apres = 0;
        int lecturas = 0;
        String presencia;
        int tempAlarmas = 0, humAlarmas = 0, presAlarmas = 0;
        int opcion = -1;

        lecturas++;

        int temp = rand.nextInt(10, 41);
        int hum = rand.nextInt(20, 91);
        int pres = rand.nextInt(0, 2);

        if (temp > tempMax) tempMax = temp;
        if (temp < tempMin) tempMin = temp;
        tempSuma += temp;
        tempMedia = tempSuma / lecturas;

        if (hum > humMax) humMax = hum;
        if (hum < humMin) humMin = hum;
        humSuma += hum;
        humMedia = humSuma / lecturas;

        if (pres > 0) {
            presencia = ROJO + "SI";
        } else {
            presencia = VERDE + "NO";
        }

        while (opcion != 0) {
            System.out.println(AZUL + "Sistema de monitoreo de sensores y alarmas" + RESET);
            System.out.println(AZUL + "\tLecturas Actuales" + RESET);

            if (temp > tmax || temp < tmin) {
                System.out.println("\t\t- Temperatura: " + ROJO + temp + ROJO + "ºC" + RESET);
            } else {
                System.out.println("\t\t- Temperatura: " + VERDE + temp + VERDE + "ºC" + RESET);
            }
            if (hum > hmax || hum < hmin) {
                System.out.println("\t\t- Humedad: " + ROJO + hum + ROJO + "%" + RESET);
            } else {
                System.out.println("\t\t- Humedad: " + VERDE + hum + VERDE + "%" + RESET);
            }
            System.out.println("\t\t- Presencia: " + presencia + RESET);
            System.out.println(AZUL + "\t1.- Nueva lectura" + RESET);
            System.out.println(AZUL + "\t2.- Iniciar monitorizacion" + RESET);
            System.out.println(AZUL + "\t0.- Salir" + RESET);
            System.out.print(AZUL + "\n\tElije opción:" + RESET);
            opcion = sc.nextInt();

            if (opcion == 1) {
                lecturas++;
                temp = rand.nextInt(10, 41);
                hum = rand.nextInt(20, 91);
                pres = rand.nextInt(0, 2);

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
                    System.out.println(ROJO + "¡Alarma! Sensor de temperatura activado" + RESET);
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
                    System.out.println(ROJO + "¡Alarma! Sensor de humedad activado" + RESET);
                    Ahum = 0;
                    humAlarmas++;
                }

                //Presencia
                if (pres > 0) {
                    presencia = ROJO + "SI";
                    Apres++;
                } else {
                    presencia = VERDE + "NO";
                    Apres = 0;
                }
                if (Apres == LECTURAS_ANOMALAS) {
                    System.out.println(ROJO + "Alarma! Sensor de presencia activado" + RESET);
                    Apres = 0;
                    presAlarmas++;
                }
                System.out.println(AZUL + "Sistema de monitoreo de sensores y alarmas" + RESET);
                System.out.println(AZUL + "\tLecturas Actuales" + RESET);

                if (temp > tmax || temp < tmin) {
                    System.out.println("\t\t- Temperatura: " + ROJO + temp + ROJO + "ºC" + RESET);
                } else {
                    System.out.println("\t\t- Temperatura: " + VERDE + temp + VERDE + "ºC" + RESET);
                }
                if (hum > hmax || hum < hmin) {
                    System.out.println("\t\t- Humedad: " + ROJO + hum + ROJO + "%" + RESET);
                } else {
                    System.out.println("\t\t- Humedad: " + VERDE + hum + VERDE + "%" + RESET);
                }
                System.out.println("\t\t- Presencia: " + presencia + RESET);

                System.out.println(AZUL + "Estadísticas" + RESET);
                System.out.println("\t- Temperatura: Máximo = " + tempMax + "ºC, Mínimo = " + tempMin + "ºC, Promedio = " + tempMedia + "ºC");
                System.out.println("\t- Humedad: Máximo = " + humMax + "%, Mínimo = " + humMin + "%, Promedio = " + humMedia + "%");

                System.out.println(AZUL + "Total Alarmas Generadas:" + RESET);
                System.out.println("\t- Temperatura: " + tempAlarmas);
                System.out.println("\t- Humedad: " + humAlarmas);
                System.out.println("\t- Presencia: " + presAlarmas);

            } else if (opcion == 2) {
                while (true) {
                    lecturas++;
                    temp = rand.nextInt(10, 41);
                    hum = rand.nextInt(20, 91);
                    pres = rand.nextInt(0, 2);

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
                        System.out.println(ROJO + "¡Alarma! Sensor de temperatura activado" + RESET);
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
                        System.out.println(ROJO + "¡Alarma! Sensor de humedad activado" + RESET);
                        Ahum = 0;
                        humAlarmas++;
                    }

                    //Presencia
                    if (pres > 0) {
                        presencia = ROJO + "SI";
                        Apres++;
                    } else {
                        presencia = VERDE + "NO";
                        Apres = 0;
                    }
                    if (Apres == LECTURAS_ANOMALAS) {
                        System.out.println(ROJO + "Alarma! Sensor de presencia activado" + RESET);
                        Apres = 0;
                        presAlarmas++;
                    }
                    System.out.println(AZUL + "Sistema de monitoreo de sensores y alarmas" + RESET);
                    System.out.println(AZUL + "\tLecturas Actuales" + RESET);

                    if (temp > tmax || temp < tmin) {
                        System.out.println("\t\t- Temperatura: " + ROJO + temp + ROJO + "ºC" + RESET);
                    } else {
                        System.out.println("\t\t- Temperatura: " + VERDE + temp + VERDE + "ºC" + RESET);
                    }
                    if (hum > hmax || hum < hmin) {
                        System.out.println("\t\t- Humedad: " + ROJO + hum + ROJO + "%" + RESET);
                    } else {
                        System.out.println("\t\t- Humedad: " + VERDE + hum + VERDE + "%" + RESET);
                    }
                    System.out.println("\t\t- Presencia: " + presencia + RESET);

                    System.out.println(AZUL + "Estadísticas" + RESET);
                    System.out.println("\t- Temperatura: Máximo = " + tempMax + "ºC, Mínimo = " + tempMin + "ºC, Promedio = " + tempMedia + "ºC");
                    System.out.println("\t- Humedad: Máximo = " + humMax + "%, Mínimo = " + humMin + "%, Promedio = " + humMedia + "%");

                    System.out.println(AZUL + "Total Alarmas Generadas:" + RESET);
                    System.out.println("\t- Temperatura: " + tempAlarmas);
                    System.out.println("\t- Humedad: " + humAlarmas);
                    System.out.println("\t- Presencia: " + presAlarmas);
                    Thread.sleep(SENSIBILIDAD);
                }
            } else if (opcion == 0) {
                System.out.println("Saliendo del programa...");
            } else {
                System.out.println("Error, opcion invalida");
            }
        }
    }
}
