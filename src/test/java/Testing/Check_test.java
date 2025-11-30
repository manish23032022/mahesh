package Testing;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Check_test {
    public static void main(String[] args) throws InterruptedException {
        // 2️⃣ Initialize browser
        WebDriver driver = new ChromeDriver();

        // 3️⃣ Maximize window
        driver.manage().window().maximize();

        // 4️⃣ Open the application (hardcoded URL)
        driver.get("https://pprod-6etms.goindigo.in/ITMS/web_tempLandingpage.get");

        // Optional: print title to confirm
        System.out.println("Page Title: " + driver.getTitle());

        // 5️⃣ Locate username field using XPath and send keys
        WebElement username = driver.findElement(By.xpath("//input[@name='userName']"));
        username.sendKeys("Admin");

        // 6️⃣ Locate password field using XPath and send keys
        WebElement password = driver.findElement(By.xpath("//input[@name='password']"));
        password.sendKeys("Indigo@123");

        // 7️⃣ Locate login button using XPath and click
        WebElement loginBtn = driver.findElement(By.xpath("//input[@value='Login']"));
        loginBtn.click();

        // Optional: print confirmation
       System.out.println("Login attempted successfully.");

       Thread.sleep(5000);
       driver.findElement(By.xpath("//span[text()='Grading & Assessment']")).click();
       Thread.sleep(5000);
       driver.findElement(By.xpath("//span[@class='site-menu-title' and contains(.,'SLF History')]")).click();
       
       Thread.sleep(5000);
      WebElement addBtn = driver.findElement(By.xpath("//button[@class='btn btn-add']"));
      addBtn.click();
      Thread.sleep(5000);
      
      WebElement traineeName = driver.findElement(By.xpath("//input[@id='formName']"));
      traineeName.sendKeys("11245");
      
      
      Actions act=new Actions(driver);
      Thread.sleep(5000);
      act.sendKeys(Keys.ARROW_DOWN).perform();
      Thread.sleep(5000);
      // Press ENTER
      act.sendKeys(Keys.ENTER).perform();
      Thread.sleep(5000);

        // 8️⃣ Close browser (optional)
         driver.quit();
    }
}
