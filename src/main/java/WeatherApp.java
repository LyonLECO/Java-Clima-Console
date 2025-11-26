import com.google.gson.Gson;

import java.util.Scanner;

public class WeatherApp {
    // Constante para la llave de la API de OpenWeatherMap.
    private static final String API_KEY = "ab4e277a8647b614c56a07f3191d1ac8";

    public static void main(String[] args) {
        // Inicializa el objeto para leer la entrada del usuario desde la consola.
        Scanner sc = new Scanner(System.in);

        System.out.println("=== APLICACION DEL CLIMA ===");
        System.out.println("Introduce el nombre de la ciudad para ver el clima: ");
        String nombreCiudad = sc.nextLine();

        // Instancia de la clase de servicio que maneja la comunicación de red.
        ServicioClima servicioClima = new ServicioClima();

        // Metodo para obtener el JSON. Si hay error, devuelve 'null'.
        String datosJson = servicioClima.obtenerClima(nombreCiudad, API_KEY);

        if (datosJson != null){
            // Analizador Gson.
            Gson gson = new Gson();
            // Convierte el JSON (String) al molde Java
            ClimaDatos climaDatos = gson.fromJson(datosJson, ClimaDatos.class);

            // Accede a los datos anidados para obtener la temperatura y el nombre.
            double temperaturaKelvin = climaDatos.main.temp; // La temperatura viene en Kelvin por defecto.
            String nombre = climaDatos.name;

            // Temperaturas Minima y Maxima
            double temperaturaMin = climaDatos.main.temp_min;
            double temperaturaMax = climaDatos.main.temp_max;

            // Convertir temperatura Kelvin a Celsius.
            double temperaturaCelsius = temperaturaKelvin - 273.15;
            double temperaturaMinCelsius = temperaturaMin - 273.15;
            double temperaturaMaxCelsius = temperaturaMax - 273.15;

            // Imprime el resultado en KELVIN.
            System.out.println("--- Resultado ---");
            System.out.println("Ciudad: " + nombre);
            System.out.println("Temperatura (K): " + temperaturaKelvin);
            System.out.println("Temperatura Minima (K): " + temperaturaMin);
            System.out.println("Temperatura Maxima (K): " + temperaturaMax);
            System.out.println("===========================================");

            // Imprime el resultado en CELSIUS.
            System.out.println("--- TEMPERATURAS EN CELSIUS ---");
            System.out.println("Ciudad: " + nombre);
            System.out.printf("Temperatura (C): %.2f%n", temperaturaCelsius);
            System.out.printf("Temperatura Minima (C): %.2f%n", temperaturaMinCelsius);
            System.out.printf("Temperatura Maxima (C): %.2f%n", temperaturaMaxCelsius);
            System.out.println("===========================================");

        } else {
            System.out.println("No se pudo obtener el clima o la ciudad es inválida.");
        }
    }
}
