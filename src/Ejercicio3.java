import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Ejercicio3 {
    static WebDriver dr = new ChromeDriver();
    static WebDriverWait wt =  new WebDriverWait(dr, Duration.ofSeconds(15));

    public static void captura(String nombre)throws Exception{
        File carpeta = new File("evidencias_fecha");

        if (!carpeta.exists()){
            carpeta.mkdirs();
        }

        TakesScreenshot pantalla_inicio =  (TakesScreenshot) dr;

        String fecha = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy_MM_dd-HH:mm:ss"));

        File imagen = pantalla_inicio.getScreenshotAs(OutputType.FILE);
        File destino = new File("evidencias_fecha/"+nombre+fecha+".png");

        FileHandler.copy(imagen,destino);

        if (destino.exists()){
            System.out.println("la capura "+destino+" se guardo con exito");
        }
    }
    public static void main(){


        try {
            dr.get("https://www.demoblaze.com/");
            dr.manage().window().maximize();

            WebElement elemento = wt.until(ExpectedConditions.elementToBeClickable(By.linkText("Nexus 6")));

            captura("inicio_");

            elemento.click();
            wt.until(ExpectedConditions.visibilityOfElementLocated(By.className("name")));

            captura("detalle_");



        } catch (Exception e) {
            System.out.println("Error en: "+e);
            throw new RuntimeException(e);
        }finally {
            dr.quit();
        }
    }
}
