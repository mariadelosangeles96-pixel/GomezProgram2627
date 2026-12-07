import java.util.Scanner;
/**
 * Programa para registrar y analizar las temperaturas máximas
 * de los siete días de una semana.
 *
 * Calcula la temperatura media, la máxima y el número de días
 * con temperaturas iguales o inferiores a cero.
 *
 * @author María Gómez
 * @version 1.0
 */
public class Temperaturas {
    /**
     * Ejecuta el programa, solicita las temperaturas y muestra
     * los resultados del análisis semanal.
     *
     * @param args argumentos recibidos desde la línea de comandos
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        assert nombreDia(3).equals("miércoles")
                : "El día 3 debe ser miércoles";

        assert esHelada(0)
                : "Una temperatura de 0 ºC debe contar como helada";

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

    /**
     * Devuelve el nombre del día de la semana correspondiente
     * al número recibido.
     *
     * @param dia número del día (1 para lunes y 7 para domingo)
     * @return nombre del día o "desconocido" si el número no es válido
     */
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

    /**
     * Comprueba si una temperatura se considera día de helada.
     *
     * @param temp temperatura que se quiere comprobar
     * @return true si la temperatura es menor o igual que cero
     */
    public static boolean esHelada(int temp) {
        return temp <= 0;
    }

    /**
     * Calcula la media de las temperaturas registradas.
     *
     * @param suma suma de todas las temperaturas
     * @param dias número de días utilizados en el cálculo
     * @return temperatura media con decimales
     */
    public static double calcularMedia(int suma, int dias) {
        double media = (double) suma / dias;    //castear suma a double antes de hacer la división

        return media;
    }

    /**
     * Solicita un número entero y comprueba que esté dentro
     * del intervalo permitido.
     *
     * @param sc scanner utilizado para leer la entrada
     * @param mensaje texto que se muestra al solicitar el dato
     * @param min valor mínimo permitido
     * @param max valor máximo permitido
     * @return número entero validado
     */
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