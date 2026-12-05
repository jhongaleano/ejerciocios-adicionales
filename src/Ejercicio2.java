import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.time.Duration;

public class Ejercicio2 {

    static WebDriver dr = new ChromeDriver();
    static WebDriverWait wt =  new WebDriverWait(dr, Duration.ofSeconds(15));

    public static void captura(String nombre, WebElement elemento)throws Exception{
        File carpeta = new File("capturas_componentes.");

        if (!carpeta.exists()){
            carpeta.mkdirs();
        }

        File imagen = elemento.getScreenshotAs(OutputType.FILE);
        File destino = new File("capturas_componentes./"+nombre+".png");

        FileHandler.copy(imagen,destino);

        if (destino.exists()){
            System.out.println("la capura "+destino+" se guardo con exito");
        }
    }

    public static void main(){
        try {
            dr.get("https://automationexercise.com/products");
            dr.manage().window().maximize();

            wt.until(ExpectedConditions.visibilityOfElementLocated(By.className("row")));

            WebElement elemento = wt.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/section[2]/div/div/div[2]/div/div[3]")));

            ((JavascriptExecutor)dr).executeScript("arguments[0].scrollIntoView();",elemento);

            captura("tarjeta_producto",elemento);

            WebElement campoBusqueda = wt.until(ExpectedConditions.elementToBeClickable(By.id("search_product")));

            captura("campo_busqueda",campoBusqueda);
        } catch (Exception e) {
            System.out.println("error en: "+e);
            throw new RuntimeException(e);
        }finally {
            dr.quit();
        }
    }
}
