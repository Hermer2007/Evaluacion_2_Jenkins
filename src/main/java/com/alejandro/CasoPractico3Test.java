
package com.alejandro;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import java.time.Duration;

public class CasoPractico3Test {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();

        driver.get("https://webdriveruniversity.com/Actions/index.html");

        Actions actions = new Actions(driver);

        // DOUBLE CLICK
        WebElement doubleClickBtn = driver.findElement(By.id("double-click"));
        actions.doubleClick(doubleClickBtn).perform();
        System.out.println("Double Click ejecutado");

        // CLICK AND HOLD
        WebElement clickHoldBox = driver.findElement(By.id("click-box"));
        actions.clickAndHold(clickHoldBox)
                .pause(Duration.ofSeconds(2))
                .release()
                .perform();
        System.out.println("Click and Hold ejecutado");

        // DRAG AND DROP
        WebElement source = driver.findElement(By.id("draggable"));
        WebElement target = driver.findElement(By.id("droppable"));

        dragAndDrop(driver, source, target);

        System.out.println("Drag and Drop ejecutado");

        driver.quit();
    }

    // Método genérico requerido
    public static void dragAndDrop(WebDriver driver, WebElement source, WebElement target) {
        Actions actions = new Actions(driver);
        actions.dragAndDrop(source, target).perform();
    }
}
