package main.java;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class MyfirstJavaCode {

        public static void main(String[] args) throws InterruptedException {
        // 1. Chrome
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://selenium.dev");
        Thread.sleep(2000);
        System.out.println(driver.getTitle());
        driver.quit();

        // 2. Edge
        driver = new EdgeDriver();
        driver.manage().window().maximize();
        driver.get("https://seleniumhq.org");
        Thread.sleep(2000);
        System.out.println(driver.getTitle());
        driver.quit();
    }
}