package WebPageScraper;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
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

        try {
            HttpClient client = HttpClient.newBuilder()
                    .followRedirects(HttpClient.Redirect.ALWAYS)
                    .build();

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .header("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/131.0.0.0 Safari/537.36")
                    .header("Accept", "text/html,application/xhtml+xml,application/xml;q=0.9,*/*;q=0.8")
                    .header("Accept-Language", "en-US,en;q=0.9")
                    .build();

            // Отримуємо відповідь у вигляді сирих байтів (Етап 2)
            HttpResponse<byte[]> response = client.send(request, HttpResponse.BodyHandlers.ofByteArray());
            int statusCode = response.statusCode();

            if (statusCode != 200) {
                System.out.println("The URL returned " + statusCode + "!");
                return;
            }

            // Якщо це сторінка IMDb — виконуємо логіку Етапу 1 (парсинг фільму)
            if (url.contains("imdb.com")) {
                if (!url.matches("^https?://(www\\.)?imdb\\.com/title/tt\\d+/?.*$")) {
                    System.out.println("Invalid movie page!");
                    return;
                }

                String html = new String(response.body(), StandardCharsets.UTF_8);
                String title = extractTitle(html);
                String description = extractDescription(html);

                if (title == null || title.isEmpty() || description == null || description.isEmpty()) {
                    System.out.println("Invalid movie page!");
                    return;
                }

                String cleanTitle = title.replaceAll("\\s*-\\s*IMDb$", "")
                        .replaceAll("\\s*\\(\\d{4}[^)]*\\)$", "")
                        .trim();

                Map<String, String> movieInfo = new LinkedHashMap<>();
                movieInfo.put("title", cleanTitle);
                movieInfo.put("description", description.trim());

                System.out.println(movieInfo.get("title") + ": " + movieInfo.get("description"));
            } else {
                // Для інших сайтів — зберігаємо вихідний код сторінки у source.html у бінарному режимі (Етап 2)
                Files.write(Path.of("source.html"), response.body());
                System.out.println("Content saved.");
            }

        } catch (Exception e) {
            System.out.println("Invalid movie page!");
        }
    }

    private static String extractTitle(String html) {
        Matcher titleMatcher = Pattern.compile("<title[^>]*>(.*?)</title>", Pattern.DOTALL | Pattern.CASE_INSENSITIVE).matcher(html);
        if (titleMatcher.find()) {
            String rawTitle = decodeHtml(titleMatcher.group(1)).trim();
            if (!rawTitle.isEmpty() && !rawTitle.equalsIgnoreCase("IMDb")) {
                return rawTitle;
            }
        }
        return extractMetaContent(html, "property", "og:title");
    }

    private static String extractDescription(String html) {
        String metaDesc = extractMetaContent(html, "name", "description");
        if (metaDesc != null && !metaDesc.isEmpty()) {
            return metaDesc;
        }
        return extractMetaContent(html, "property", "og:description");
    }

    private static String extractMetaContent(String html, String attrName, String attrValue) {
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