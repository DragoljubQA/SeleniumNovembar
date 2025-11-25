import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.ArrayList;

public class Zadatak2 {
    public static void main(String[] args) {

        //Zadatak 2
//Otvoriti browser i jos 5 tabova
//Na svakom tabu otvoriti URL po zelji
//Zatvoriti sve tabove osim onog gde je otvoren Google

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.navigate().to("https://www.google.com/");

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.open()");
        js.executeScript("window.open()");
        js.executeScript("window.open()");
        js.executeScript("window.open()");
        js.executeScript("window.open()");

        ArrayList<String> listaTabova = new ArrayList<>(driver.getWindowHandles());
        driver.switchTo().window(listaTabova.get(1));
        driver.navigate().to("https://www.google.com");
        driver.switchTo().window(listaTabova.get(2));
        driver.navigate().to("https://www.linkedin.com");
        driver.switchTo().window(listaTabova.get(3));
        driver.navigate().to("https://www.joberty.com");
        driver.switchTo().window(listaTabova.get(4));
        driver.navigate().to("https://www.stackoverflow.com");
        driver.switchTo().window(listaTabova.get(5));
        driver.navigate().to("https://www.browserstack.com");

        // Na ovaj ispod nacin zatvaramo sve tabove osim prvog otvorenog
        // Ali nama zadatak glasi da ostavimo tabove na kojima je Google
        // Ovaj deo koda radi samo u slucaju kada imamo Google samo na prvom tabu

        /*driver.close();
        driver.switchTo().window(listaTabova.get(4));
        driver.close();
        driver.switchTo().window(listaTabova.get(3));
        driver.close();
        driver.switchTo().window(listaTabova.get(2));
        driver.close();
        driver.switchTo().window(listaTabova.get(1));
        driver.close();*/

        // Zelimo da napravimo proveru pre zatvaranja tabova
        // Zelimo da prodjemo kroz svaki tab, proverimo koji je URL
        // i zatvorimo ako nije Google

        // Otvoricemo petlju koja ce da se izvrsi onoliko puta koliko imamo otvorenih tabova
        for (int i = 0; i < listaTabova.size(); i++) {
            // Zatim zelimo da otvaramo redom tabove pocevsi od prvog, odnosno indexa 0
            driver.switchTo().window(listaTabova.get(i));

            //Sada vrsimo proveru da li je URL za Google, ako nije onda cemo zatvoriti tab
            if (!driver.getCurrentUrl().equals("https://www.google.com/")) {
                driver.close();
            }

            // Napomena: Kod provere URL-a obavezno dodati '/' na kraju jer kada program dohvati URL
            // on ce da ga procita sa sve simbolom / na kraju
            // Sta ce se desiti ako napisemo https://www.google.com ? Onda ce da zatvori i taj tab
            // jer je driver taj URL procitao kao https://www.google.com/
        }

    }
}
