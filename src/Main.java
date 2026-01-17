import java.util.Scanner;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class Main {

    public static void main(String[] args) {

        try {
            HttpClient client = HttpClient.newHttpClient();
            String url = "https://v6.exchangerate-api.com/v6/7d00b560039ce159ece2feb9/latest/USD";

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .GET()
                    .build();


            HttpResponse<String> response =
                    client.send(request,HttpResponse.BodyHandlers.ofString());

            JsonObject jsonObject = JsonParser.parseString(response.body()).getAsJsonObject();

            JsonObject conversion_rates = jsonObject.getAsJsonObject("conversion_rates");

            Scanner scanner = new Scanner(System.in);
            System.out.println("\nSelecciona la moneda destino");
            System.out.println("ARS - Peso Argentino");
            System.out.println("BOB - Peso Boliviano");
            System.out.println("BRL - Real Brasileño");
            System.out.println("CLP - Peso Chileno");
            System.out.println("COP - Peso Colombiano");
            System.out.println("Ingrese codigo de Moneda");

            String monedaFinal = scanner.nextLine().toUpperCase();

            if (!conversion_rates.has(monedaFinal)) {
                System.out.println("Moneda no valida");
                return;
            }
            System.out.println("Ingrese monto en Dolares");
            double dolares = scanner.nextDouble();

            double tasaFinal = conversion_rates.get(monedaFinal).getAsDouble();

            double resultadoFinal = convertir(dolares, tasaFinal);

            System.out.println("\nResultado Final:");
            System.out.println(dolares + "USD = " + resultadoFinal + " " + monedaFinal);


        } catch (Exception e) {
            System.out.println("api fallo");
            throw new RuntimeException(e);
        }

    }

    public static double convertir(double dolares, double tasaFinal) {
        return dolares * tasaFinal;
    }

}
