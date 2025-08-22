package demo;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import java.time.Duration;
import java.util.List;
import java.util.logging.Level;

import demo.utils.ExcelDataProvider;
// import io.github.bonigarcia.wdm.WebDriverManager;
import demo.wrappers.Wrappers;

public class TestCases extends ExcelDataProvider { // Lets us read the data
        ChromeDriver driver;

        /*
         * TODO: Write your tests here with testng @Test annotation.
         * Follow `testCase01` `testCase02`... format or what is provided in
         * instructions
         */
        @Test(priority = 1)
        public void testCase01() {
                driver.get("https://www.youtube.com/");
                Wrappers.hold(5000);
                Wrappers.ClickPress(driver.findElement(By.xpath("//a[text()='About']")), driver);
                Wrappers.waitforLoad("//h1[contains(text(),'About YouTube')]", driver);
                Assert.assertTrue(Wrappers.checkCurrentUrl(driver, "about"));
                //Printing title of Youtube page
                System.out.println(driver.findElement(By.xpath("//section[@class='ytabout__content']")).getText().trim());
             


        }

        @Test(priority = 2)
        public void testCase02() {
                driver.get("https://www.youtube.com/");
                Wrappers.hold(5000);
                SoftAssert sAssert = new SoftAssert();
                Wrappers.ClickPress(driver.findElement(By.xpath("//a[@title='Movies']")), driver);
                
                //checking Navigation to Movies page
                Wrappers.waitforLoad("//span[text()='Movies']", driver);
                sAssert.assertTrue(driver.findElement(By.xpath("//span[text()='Movies']")).isDisplayed(),"Navigation failed to Movies page");
                sAssert.assertTrue(Wrappers.checkCurrentUrl(driver,"ogUCKAU%3D")," Incorrect URL for Movies page");
                //right arrow for top selling

                while (driver.findElement(By.xpath("//div[@id='right-arrow']/ytd-button-renderer")).isDisplayed()) {
                        Wrappers.ClickPress(
                                        driver.findElement(By.xpath("//div[@id='right-arrow']/ytd-button-renderer")),
                                        driver);
                }
                    
                 //checking if Movie is Mature u
                
                sAssert.assertTrue(Wrappers.checkRatings(
                                "//span[text()='Top selling']/ancestor::div[@id='dismissible']/child::div[@id='contents']//div[@id='scroll-outer-container']//ytd-grid-movie-renderer[last()]", driver),
                                "Movie is not Mature");
                //child - //span[contains(@class,'grid-movie-renderer-metadata')]
                sAssert.assertTrue(Wrappers.checkCategoryMovie(
                                "//span[text()='Top selling']/ancestor::div[@id='dismissible']/child::div[@id='contents']//div[@id='scroll-outer-container']//ytd-grid-movie-renderer[last()]", driver),
                                "Movie does not have Comedy, Animation, Drama category");

                sAssert.assertAll();
        }

        @Test(priority = 3)
        public void testCase03() {
                driver.get("https://www.youtube.com/");
                Wrappers.hold(5000);
                SoftAssert sAssert = new SoftAssert();
                //clicking on Music tab
                Wrappers.ClickPress(driver.findElement(By.xpath("//a[@title='Music']")), driver);
                Wrappers.waitforLoad("//yt-formatted-string[@id='title' and text()='Music']",driver);
                //checking Navigation to Music Page
             
                 sAssert.assertTrue(driver.findElement(By.xpath("//yt-formatted-string[@id='title' and text()='Music']")).isDisplayed());
                sAssert.assertTrue(Wrappers.checkCurrentUrl(driver, "UC-9-kyTW8ZkZNDHQJ6FgpwQ"),
                                "Navigation failed to Music page");
              
                //printing the name of Music and songs lists
                Wrappers.printName("(//div[@id='contents' and @class='style-scope ytd-rich-shelf-renderer'])[1]//ytd-rich-item-renderer[not(@hidden)]",driver);
                sAssert.assertTrue(Wrappers.countSongs(
                                "(//div[@id='contents' and @class='style-scope ytd-rich-shelf-renderer'])[1]//ytd-rich-item-renderer[not(@hidden)]",
                                driver), "Songs count is less than 50");
                sAssert.assertAll();
        }

        @Test(priority = 4)
        public void testCase04() {
                driver.get("https://www.youtube.com/");
                Wrappers.hold(5000);
                SoftAssert sAssert = new SoftAssert();
                Wrappers.ClickPress(driver.findElement(By.xpath("//a[@title='News']")), driver);
                sAssert.assertTrue(Wrappers.checkCurrentUrl(driver,"UCYfdidRxbB8Qhf0Nx7ioOYw"),"Navigation failed to News page");
               //waiting for news page loading
                Wrappers.waitforLoad(
                                "//span[text()='Latest news posts']",
                                driver);
                //printing news title                                
                Wrappers.printTitles(
                                "//span[text()='Latest news posts']/ancestor::div[@id='rich-shelf-header-container']/following-sibling::div[@id='contents-container']//ytd-rich-item-renderer[not(@hidden)]",
                                driver);
                Wrappers.printLikesNews(
                                "//span[text()='Latest news posts']/ancestor::div[@id='rich-shelf-header-container']/following-sibling::div[@id='contents-container']//ytd-rich-item-renderer[not(@hidden)]",
                                driver);

        }

        /*
         * Do not change the provided methods unless necessary, they will help in
         * automation and assessment
         */
        @BeforeTest
        public void startBrowser() {
                System.setProperty("java.util.logging.config.file", "logging.properties");

                // NOT NEEDED FOR SELENIUM MANAGER
                // WebDriverManager.chromedriver().timeout(30).setup();

                ChromeOptions options = new ChromeOptions();
                LoggingPreferences logs = new LoggingPreferences();

                logs.enable(LogType.BROWSER, Level.ALL);
                logs.enable(LogType.DRIVER, Level.ALL);
                options.setCapability("goog:loggingPrefs", logs);
                options.addArguments("--remote-allow-origins=*");

                System.setProperty(ChromeDriverService.CHROME_DRIVER_LOG_PROPERTY, "build/chromedriver.log");

                driver = new ChromeDriver(options);

                driver.manage().window().maximize();
        }

        @AfterTest
        public void endTest() {
                driver.close();
                driver.quit();

        }
}