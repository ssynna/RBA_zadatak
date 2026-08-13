package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import java.io.File;

public class wikiSearchTest {

    public static void main(String[] args) throws Exception {

        WebDriver driver = new ChromeDriver();

        // Open Wikipedia API
        driver.get(
                "https://en.wikipedia.org/w/rest.php/v1/search/page?q=Raiffeisen&limit=10"
        );

        // Get JSON response
        String json = driver.findElement(By.tagName("body")).getText();

        driver.quit();

        // Get pages from JSON
        String pages = json.substring(
                json.indexOf("[") + 1,
                json.lastIndexOf("]")
        );

        // Create XML document
        Document document = DocumentBuilderFactory
                .newInstance()
                .newDocumentBuilder()
                .newDocument();

        Element results = document.createElement("results");
        document.appendChild(results);

        // Get all results
        String[] resultList = pages.split("\\},\\s*\\{");

        for (String result : resultList) {

            Element page = document.createElement("page");
            results.appendChild(page);

            String id = getValue(result, "id");
            String key = getValue(result, "key");
            String title = getValue(result, "title");

            Element idElement = document.createElement("id");
            idElement.setTextContent(id);
            page.appendChild(idElement);

            Element keyElement = document.createElement("key");
            keyElement.setTextContent(key);
            page.appendChild(keyElement);

            Element titleElement = document.createElement("title");
            titleElement.setTextContent(title);
            page.appendChild(titleElement);
        }

        // Save XML
        Transformer transformer =
                TransformerFactory
                        .newInstance()
                        .newTransformer();

        transformer.transform(
                new DOMSource(document),
                new StreamResult(
                        new File("wikipedia-results.xml")
                )
        );

        System.out.println("JSON converted to XML.");
    }

    private static String getValue(
            String json,
            String name) {

        String search = "\"" + name + "\":";

        int start = json.indexOf(search);

        if (start == -1) {
            return "";
        }

        start = start + search.length();

        while (json.charAt(start) == ' ') {
            start++;
        }

        if (json.charAt(start) == '"') {

            start++;

            int end = json.indexOf("\"", start);

            return json.substring(start, end);
        }

        int end = json.indexOf(",", start);

        if (end == -1) {
            end = json.indexOf("}", start);
        }

        return json.substring(start, end);
    }
}