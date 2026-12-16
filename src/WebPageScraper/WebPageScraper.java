package WebPageScraper;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class WebPageScraper {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int pagesCount = Integer.parseInt(scanner.nextLine().trim());
        String targetType = scanner.nextLine().trim();

        String baseUrl = "https://www.nature.com";
        HttpClient client = HttpClient.newBuilder()
                .followRedirects(HttpClient.Redirect.ALWAYS)
                .build();

        for (int page = 1; page <= pagesCount; page++) {
            Path pageDir = Path.of("Page_" + page);
            try {
                Files.createDirectories(pageDir);
            } catch (Exception e) {
                System.out.println("Error creating directory " + pageDir + ": " + e.getMessage());
                continue;
            }

            String pageUrl = "https://www.nature.com/nature/articles?sort=PubDate&year=2023&page=" + page;

            try {
                String listHtml = fetchHtml(client, pageUrl);
                Pattern articlePattern = Pattern.compile("<article[^>]*>(.*?)</article>", Pattern.DOTALL | Pattern.CASE_INSENSITIVE);
                Matcher articleMatcher = articlePattern.matcher(listHtml);

                while (articleMatcher.find()) {
                    String articleBlock = articleMatcher.group(1);

                    String type = extractArticleType(articleBlock);
                    if (!targetType.equalsIgnoreCase(type)) {
                        continue;
                    }

                    String[] linkData = extractLinkAndTitle(articleBlock);
                    if (linkData == null) {
                        continue;
                    }

                    String href = linkData[0];
                    String rawTitle = linkData[1];
                    String articleUrl = href.startsWith("http") ? href : baseUrl + href;

                    String articleHtml = fetchHtml(client, articleUrl);
                    String bodyText = extractBodyText(articleHtml);
                    if (bodyText.isEmpty()) {
                        continue;
                    }

                    String fileName = formatFileName(rawTitle) + ".txt";
                    Files.write(pageDir.resolve(fileName), bodyText.getBytes(StandardCharsets.UTF_8));
                }
            } catch (Exception e) {
                System.out.println("Error processing page " + page + ": " + e.getMessage());
            }
        }

        System.out.println("Saved all articles");
    }

    private static String fetchHtml(HttpClient client, String url) throws Exception {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .header("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/131.0.0.0 Safari/537.36")
                .header("Accept", "text/html,application/xhtml+xml,application/xml;q=0.9,*/*;q=0.8")
                .header("Accept-Language", "en-US,en;q=0.9")
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString(StandardCharsets.UTF_8));
        return response.body();
    }

    private static String extractArticleType(String html) {
        Pattern p = Pattern.compile("<span[^>]*data-test=[\"']article\\.type[\"'][^>]*>(.*?)</span>", Pattern.DOTALL | Pattern.CASE_INSENSITIVE);
        Matcher m = p.matcher(html);
        if (m.find()) {
            return cleanText(m.group(1));
        }
        return "";
    }

    private static String[] extractLinkAndTitle(String html) {
        Pattern p = Pattern.compile("<a([^>]*data-track-action=[\"']view article[\"'][^>]*)>(.*?)</a>", Pattern.DOTALL | Pattern.CASE_INSENSITIVE);
        Matcher m = p.matcher(html);
        if (m.find()) {
            String attrs = m.group(1);
            String title = cleanText(m.group(2));

            Matcher hrefMatcher = Pattern.compile("href=[\"']([^\"']+)[\"']", Pattern.CASE_INSENSITIVE).matcher(attrs);
            if (hrefMatcher.find()) {
                return new String[]{hrefMatcher.group(1), title};
            }
        }
        return null;
    }

    private static String extractBodyText(String html) {
        // Шукаємо основний блок тіла статті (class містить body або teaser)
        Pattern startDiv = Pattern.compile("<div[^>]*class=[\"'][^\"']*(?:body|teaser)[^\"']*[\"'][^>]*>", Pattern.CASE_INSENSITIVE);
        Matcher m = startDiv.matcher(html);
        if (!m.find()) {
            return "";
        }

        int start = m.end();
        int depth = 1;
        Pattern divTag = Pattern.compile("<(/?)div\\b[^>]*>", Pattern.CASE_INSENSITIVE);
        Matcher tagMatcher = divTag.matcher(html);
        tagMatcher.region(start, html.length());

        int end = html.length();
        while (tagMatcher.find()) {
            if (tagMatcher.group(1).isEmpty()) {
                depth++;
            } else {
                depth--;
                if (depth == 0) {
                    end = tagMatcher.start();
                    break;
                }
            }
        }

        String rawBody = html.substring(start, end);
        rawBody = rawBody.replaceAll("(?is)<script[^>]*>.*?</script>", " ");
        rawBody = rawBody.replaceAll("(?is)<style[^>]*>.*?</style>", " ");
        return cleanText(rawBody);
    }

    private static String cleanText(String html) {
        return html.replaceAll("<[^>]+>", " ")
                .replace("&amp;", "&")
                .replace("&quot;", "\"")
                .replace("&#39;", "'")
                .replace("&apos;", "'")
                .replace("&nbsp;", " ")
                .replace("&lt;", "<")
                .replace("&gt;", ">")
                .replaceAll("\\s+", " ")
                .trim();
    }

    private static String formatFileName(String title) {
        return title.replaceAll("[\\p{Punct}—–]", "")
                .trim()
                .replaceAll("\\s+", "_");
    }
}