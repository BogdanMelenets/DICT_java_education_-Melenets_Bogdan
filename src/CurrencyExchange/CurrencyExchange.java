package CurrencyExchange;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Scanner;

public class CurrencyExchange {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in).useLocale(Locale.US);

        // Зчитуємо кількість mycoins (зберігаємо у вигляді рядка для точного відображення у виводі)
        String input = scanner.next().trim();
        double mycoins = Double.parseDouble(input);

        // Зберігаємо курси валют у LinkedHashMap, щоб зберегти порядок виведення
        Map<String, Double> rates = new LinkedHashMap<>();
        rates.put("ARS", 0.82);
        rates.put("HNL", 0.17);
        rates.put("AUD", 1.9622);
        rates.put("MAD", 0.208);

        for (Map.Entry<String, Double> entry : rates.entrySet()) {
            String currency = entry.getKey();
            double rate = entry.getValue();

            // Округлюємо до 2 знаків після коми та прибираємо зайві нулі в кінці (наприклад, 0.60 -> 0.6)
            BigDecimal result = BigDecimal.valueOf(mycoins * rate)
                    .setScale(2, RoundingMode.HALF_UP)
                    .stripTrailingZeros();

            System.out.println("I will get " + result.toPlainString() + " " + currency + " from the sale of " + input + " mycoins.");
        }
    }
}