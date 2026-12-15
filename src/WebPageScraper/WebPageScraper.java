package WebPageScraper;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class WebPageScraper {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Input the URL: ");
        String url = scanner.nextLine().trim();

        // Перевірка, що це саме сторінка фільму/серіалу на IMDb
        if (!url.matches("^https?://(www\\.)?imdb\\.com/title/tt\\d+/?.*$")) {
            System.out.println("Invalid movie page!");
            return;
        }

        try {
            HttpClient client = HttpClient.newBuilder()
                    .followRedirects(HttpClient.Redirect.ALWAYS)
                    .build();

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .header("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/131.0.0.0 Safari/537.36")
                    .header("Accept", "text/html,application/xhtml+xml,application/xml;q=0.9,image/webp,*/*;q=0.8")
                    .header("Accept-Language", "en-US,en;q=0.9")
                    .build();

            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString(StandardCharsets.UTF_8));
            String html = response.body();

            // Витягуємо назву та опис зі сторінки
            String title = extractTitle(html);
            String description = extractDescription(html);

            if (title == null || title.isEmpty() || description == null || description.isEmpty()) {
                System.out.println("Invalid movie page!");
                return;
            }

            // Прибираємо суфікс " - IMDb" та рік у дужках за потреби, як у прикладі
            String cleanTitle = title.replaceAll("\\s*-\\s*IMDb$", "")
                    .replaceAll("\\s*\\(\\d{4}[^)]*\\)$", "")
                    .trim();

            Map<String, String> movieInfo = new LinkedHashMap<>();
            movieInfo.put("title", cleanTitle);
            movieInfo.put("description", description.trim());

            System.out.println(movieInfo.get("title") + ": " + movieInfo.get("description"));

        } catch (Exception e) {
            System.out.println("Invalid movie page!");
        }
    }

    private static String extractTitle(String html) {
        // 1. Пробуємо тег <title>
        Matcher titleMatcher = Pattern.compile("<title[^>]*>(.*?)</title>", Pattern.DOTALL | Pattern.CASE_INSENSITIVE).matcher(html);
        if (titleMatcher.find()) {
            String rawTitle = decodeHtml(titleMatcher.group(1)).trim();
            if (!rawTitle.isEmpty() && !rawTitle.equalsIgnoreCase("IMDb")) {
                return rawTitle;
            }
        }

        // 2. Резервний варіант: og:title
        String ogTitle = extractMetaContent(html, "property", "og:title");
        if (ogTitle != null && !ogTitle.isEmpty()) {
            return ogTitle;
        }

        return null;
    }

    private static String extractDescription(String html) {
        // 1. Основний спосіб за умовою: <meta name="description" content="...">
        String metaDesc = extractMetaContent(html, "name", "description");
        if (metaDesc != null && !metaDesc.isEmpty()) {
            return metaDesc;
        }

        // 2. Резервний варіант: <meta property="og:description" content="...">
        String ogDesc = extractMetaContent(html, "property", "og:description");
        if (ogDesc != null && !ogDesc.isEmpty()) {
            return ogDesc;
        }

        return null;
    }

    private static String extractMetaContent(String html, String attrName, String attrValue) {
        // Підтримує обидва порядки атрибутів: <meta name="description" content="..."> та <meta content="..." name="description">
        Pattern p1 = Pattern.compile(
                "<meta\\s+[^>]*?" + attrName + "\\s*=\\s*[\"']" + Pattern.quote(attrValue) + "[\"'][^>]*?content\\s*=\\s*([\"'])(.*?)\\1",
                Pattern.DOTALL | Pattern.CASE_INSENSITIVE
        );
        Matcher m1 = p1.matcher(html);
        if (m1.find()) {
            return decodeHtml(m1.group(2));
        }

        Pattern p2 = Pattern.compile(
                "<meta\\s+[^>]*?content\\s*=\\s*([\"'])(.*?)\\1[^>]*?" + attrName + "\\s*=\\s*[\"']" + Pattern.quote(attrValue) + "[\"']",
                Pattern.DOTALL | Pattern.CASE_INSENSITIVE
        );
        Matcher m2 = p2.matcher(html);
        if (m2.find()) {
            return decodeHtml(m2.group(2));
        }

        return null;
    }

    private static String decodeHtml(String text) {
        return text.replace("&amp;", "&")
                .replace("&quot;", "\"")
                .replace("&#39;", "'")
                .replace("&apos;", "'")
                .replace("&lt;", "<")
                .replace("&gt;", ">")
                .replaceAll("\\s+", " ")
                .trim();
    }
}