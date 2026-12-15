package CurrencyExchange;

import org.json.JSONObject;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Locale;
import java.util.Scanner;

public class CurrencyExchange {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in).useLocale(Locale.US);

        String baseCurrency = scanner.nextLine().trim().toLowerCase();
        String targetCurrency = scanner.nextLine().trim().toLowerCase();
        double amount = scanner.nextDouble();

        String url = "http://www.floatrates.com/daily/" + baseCurrency + ".json";
        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        JSONObject jsonObject = new JSONObject(response.body());

        // Дістаємо поле "rate" для цільової валюти та множимо на суму
        double rate = jsonObject.getJSONObject(targetCurrency).getDouble("rate");
        System.out.println(amount * rate);
    }
}