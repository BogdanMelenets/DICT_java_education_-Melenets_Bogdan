package CurrencyExchange;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class CurrencyExchange {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in).useLocale(Locale.US);
        HttpClient client = HttpClient.newBuilder()
                .followRedirects(HttpClient.Redirect.ALWAYS)
                .build();

        // 1. Зчитуємо вихідну валюту
        String baseCurrency = scanner.nextLine().trim().toLowerCase();

        // 2-3. Завантажуємо JSON-рядок та кешуємо USD і EUR
        Map<String, Double> cache = new HashMap<>();
        String initialJson = fetchRatesJson(client, baseCurrency);

        Double usdRate = extractRate(initialJson, "usd");
        if (usdRate != null) {
            cache.put("usd", usdRate);
        }

        Double eurRate = extractRate(initialJson, "eur");
        if (eurRate != null) {
            cache.put("eur", eurRate);
        }

        // 4-10. Цикл обміну валют
        while (true) {
            if (!scanner.hasNextLine()) {
                break;
            }
            String targetCurrencyInput = scanner.nextLine().trim();
            if (targetCurrencyInput.isEmpty()) {
                break;
            }

            String targetCurrency = targetCurrencyInput.toLowerCase();
            double amount = Double.parseDouble(scanner.nextLine().trim());

            System.out.println("Checking the cache...");

            double rate;
            if (cache.containsKey(targetCurrency)) {
                System.out.println("It is in the cache!");
                rate = cache.get(targetCurrency);
            } else {
                System.out.println("Sorry, but it is not in the cache!");
                String json = fetchRatesJson(client, baseCurrency);
                Double fetchedRate = extractRate(json, targetCurrency);
                if (fetchedRate == null) {
                    System.out.println("Currency not found.");
                    continue;
                }
                rate = fetchedRate;
                cache.put(targetCurrency, rate);
            }

            BigDecimal receivedAmount = BigDecimal.valueOf(amount * rate)
                    .setScale(2, RoundingMode.HALF_UP)
                    .stripTrailingZeros();

            System.out.println("You received " + receivedAmount.toPlainString() + " " + targetCurrency.toUpperCase() + ".");
        }
    }

    private static String fetchRatesJson(HttpClient client, String currencyCode) throws Exception {
        String url = "https://www.floatrates.com/daily/" + currencyCode + ".json";
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .header("User-Agent", "Mozilla/5.0")
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        return response.body();
    }

    // Дістає значення поля "rate" для потрібної валюти напряму з JSON-рядка без сторонніх бібліотек
    private static Double extractRate(String json, String targetCurrency) {
        String regex = "\"" + Pattern.quote(targetCurrency.toLowerCase()) + "\"\\s*:\\s*\\{[^}]*?\"rate\"\\s*:\\s*([0-9.eE+-]+)";
        Matcher matcher = Pattern.compile(regex).matcher(json);
        if (matcher.find()) {
            return Double.parseDouble(matcher.group(1));
        }
        return null;
    }
}