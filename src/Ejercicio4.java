import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.io.FileWriter;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Ejercicio4 {
    public static void main()throws Exception{
        WebDriver dr = new ChromeDriver();
        WebDriverWait wt = new WebDriverWait(dr, Duration.ofSeconds(15));

        File carpeta = new File("Registros");
        if(!carpeta.exists()){
            carpeta.mkdirs();
        }
        File archivo2 = new File("Registros/prueba_busqueda.log");
        FileWriter archivo = new FileWriter(archivo2);

        try {


            dr.get("https://automationexercise.com/products");
            dr.manage().window().maximize();

            archivo.write(LocalDateTime.now()+" Pagina de producto abierta\n");

            WebElement campoBusqueda = wt.until(ExpectedConditions.elementToBeClickable(By.id("search_product")));

            campoBusqueda.sendKeys("jean");

            archivo.write(LocalDateTime.now()+"el valor a buscar es: "+campoBusqueda.getAttribute("value")+"\n");

            wt.until(ExpectedConditions.elementToBeClickable(By.id("submit_search"))).click();

            wt.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/section[2]/div/div/div[2]/div/div[2]")));
            archivo.write(LocalDateTime.now()+" Se encontraron los resultados esperados\n");

            archivo.write(LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy_MM_dd-HH:mm:ss"))+" Se ha finalizado la prueba\n");

            System.out.println("el archivo esta en " + archivo2);

        } catch (Exception e) {
            System.out.println("el error es: "+e);
            throw new RuntimeException(e);
        }finally {
            archivo.close();
            dr.quit();
        }
    }
}
