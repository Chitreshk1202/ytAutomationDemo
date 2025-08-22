package demo.wrappers;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.List;

public class Wrappers {

    public static void ClickPress(WebElement obj, ChromeDriver driver) {

        Actions action =  new Actions(driver);
      action.moveToElement(obj);      
      obj.click();
        
        // JavascriptExecutor js = (JavascriptExecutor) driver;
        // js.executeScript("arguments[0].click();", obj);

    }

    public static void EnterKeys(WebElement obj, String value) {
        try {
            obj.clear();
            obj.sendKeys(value);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void hold(int milliseconds) {

        try {
            Thread.sleep(milliseconds);
        } catch (InterruptedException e) {

            e.printStackTrace();
        }

    }

    public static void waitforLoad(String path, ChromeDriver driver) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(path)));
    }

    public static Boolean checkCurrentUrl(ChromeDriver driver, String ExpUrl) {
        String actualUrl = driver.getCurrentUrl();
        if (actualUrl.contains(ExpUrl)) {
            return true;
        } else {
            return false;
        }
    }
    

    public static Boolean checkRatings(String path, ChromeDriver driver) {
        WebElement movieTitles = driver.findElement(By.xpath(path));
        // WebElement lastRating = movieTitles.get(movieTitles.size() - 1);
        String rating = movieTitles.findElement(By.xpath(
                ".//div[contains(@class,'badge-style-type-simple')]/p"))
                .getText().trim();
        System.out.println(rating);
        if (rating.equals("A")) {
            return true;
        } else {
            return false;
        }

    }

    public static Boolean checkCategoryMovie(String path, ChromeDriver driver) {
        List<WebElement> movieTitles = driver.findElements(By.xpath(path));
        WebElement lastCategory = movieTitles.get(movieTitles.size() - 1);
        String category = lastCategory
                .findElement(
                        By.xpath(".//span[contains(@class,'grid-movie-renderer-metadata')]"))
                .getText().trim();
        System.out.println(category);
        if (category.contains("Comedy") || category.contains("Animation") || category.contains("Drama")) {
            return true;
        } else {
            return false;
        }

    }

    public static void printName(String path, ChromeDriver driver) {
        List<WebElement> title = driver.findElements(By.xpath(path));
        WebElement lastTitleWeb = title.get(title.size() - 1);
        String lastTitle = lastTitleWeb
                .findElement(By.xpath(
                        ".//span[@class='yt-core-attributed-string yt-core-attributed-string--white-space-pre-wrap']"))
                .getText().trim();
        System.out.println(lastTitle);
    }

    public static Boolean countSongs(String path, ChromeDriver driver) {

        List<WebElement> title = driver.findElements(By.xpath(path));
        WebElement lastTitleWeb = title.get(title.size() - 1);
        String songCountString = lastTitleWeb.findElement(By.xpath(".//div[@class='badge-shape-wiz__text']")).getText()
                .trim();
        Integer songCount = Integer.parseInt(songCountString.replaceAll("\\D", ""));
        System.out.println(songCount);
        if (songCount <= 50) {
            return true;
        } else {
            return false;
        }

    }

    public static void printTitles(String path, ChromeDriver driver){
        List<WebElement> title = driver.findElements(By.xpath(path));
        for (WebElement titleWebe : title) {
            WebElement titles =titleWebe.findElement(By.xpath(".//yt-formatted-string[@id='home-content-text']"));
            System.out.println(titles.getText().trim());

            
        }
    }

    public static long NumericValueConvert(String val){
        val = val.trim().toUpperCase();

        char lastChar = val.charAt(val.length()-1);
        int multiplier = 1;
        switch (lastChar) {
            case 'K':
            multiplier = 1000;                
                break;
            case 'M':
            multiplier = 1000000;  
                break;
            case 'B':
            multiplier = 1000000000;
                break; 
               
        
            default:
            if(Character.isDigit(lastChar)){
                return Long.parseLong(val);
            }
            throw new IllegalArgumentException("Incorrect Format: " +val);
            
            
        }
        String numericPart = val.substring(0, val.length()-1);
        double number = Double.parseDouble(numericPart);

        return(long)(number * multiplier);
    }

    public static void printLikesNews(String path, ChromeDriver driver){
        List<WebElement> title = driver.findElements(By.xpath(path));
        long total =0;
        for (WebElement titleWebe : title) {
            if(titleWebe.findElement(By.xpath(".//span[@id='vote-count-middle']")).isDisplayed()){
                String numberValue = titleWebe.findElement(By.xpath(".//span[@id='vote-count-middle']")).getText().trim();               
                total = total + NumericValueConvert(numberValue);
              
           //     System.out.println("Likes count : " + titleWebe.findElement(By.xpath(".//span[@id='vote-count-middle']")).getText().trim());
            }else{
                total = total + 0;
            }  
         }
        System.out.println(total);



    }

}
