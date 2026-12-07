import java.util.Scanner;
/**
 * Registro de las temperaturas máximas de una semana.
 */
public class Temperaturas {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int suma = 0;
        int maxima = Integer.MIN_VALUE; //debe empezar por debajo del mínimo permitido para admitir temperaturas negativas
        int diaMaxima = 0;
        int heladas = 0;
        for (int dia = 1; dia <= 7; dia++) {
            int temp = leerEntero(sc, "Temperatura del " + nombreDia(dia) + ": ", -30, 50);
            suma += temp;
            if (temp > maxima){
                maxima = temp;
                diaMaxima = dia;    //solo se actualiza el día cuando encuentra una nueva máxima
            }
            if (esHelada(temp)) {
                heladas++;
            }
        }
        double media = calcularMedia(suma, 7);

        assert Math.abs(media - ((double) suma / 7)) < 0.0001   //aserción para el error 5
                : "La media calculada no conserva los decimales";

        System.out.printf("Media de la semana: %.1f ºC%n", media);
        System.out.println("Máxima: " + maxima + " ºC (" + nombreDia(diaMaxima) + ")");
        System.out.println("Días de helada: " + heladas);
    }
    public static String nombreDia(int dia) {
        String nombre;
        switch (dia) {
            case 1:
                nombre = "lunes";
                break;
            case 2:
                nombre = "martes";
                break;
            case 3:
                nombre = "miércoles";
                break;  //añadir un break para asignar "miércoles" y que no se ejecute el caso 4
            case 4:
                nombre = "jueves";
                break;
            case 5:
                nombre = "viernes";
                break;
            case 6:
                nombre = "sábado";
                break;
            case 7:
                nombre = "domingo";
                break;
            default:
                nombre = "desconocido";
                break;
        }
        return nombre;
    }
    public static boolean esHelada(int temp) {
        return temp <= 0;
    }
    public static double calcularMedia(int suma, int dias) {
        double media = (double) suma / dias;    //castear suma a double antes de hacer la división

        return media;
    }
    public static int leerEntero(Scanner sc, String mensaje, int min, int max) {
        int valor = min - 1;
        do {
            System.out.print(mensaje);
            try {
                valor = Integer.parseInt(sc.nextLine().trim());
                if (valor < min || valor > max) {
                    System.out.println("Debe estar entre " + min + " y " + max);
                }
            } catch (NumberFormatException e) {
                System.out.println("No es un número entero");
                valor = min - 1;
            }
        } while (valor < min || valor > max);
        return valor;
    }
}