import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class BrowserLaunch {
    public static void main(String[] args) {
        // Automatically resolves and starts ChromeDriver
        WebDriver chromeDriver = new ChromeDriver();
        chromeDriver.get("https://selenium.dev");
        chromeDriver.quit();

        // Automatically resolves and starts EdgeDriver
        WebDriver edgeDriver = new EdgeDriver();
        edgeDriver.get("https://selenium.dev");
        edgeDriver.quit();
    }
}