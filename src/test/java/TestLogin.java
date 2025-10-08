import junit.framework.Assert;
import org.openqa.selenium.By;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;

public class TestLogin extends BaseClass{


@Test
    public void testLoginValidCredentials() throws InterruptedException {
    setupDriver();
    driver.findElement(By.id("user-name'")).sendKeys("standard_user");
    driver.findElement(By.id("password")).sendKeys("user_password");
    driver.findElement(By.xpath("//input[@id='login-button']")).click();

    Assert.assertEquals(driver.getTitle(),"Swag Labs");

}


    public void testLoginWithInvalidCredentials() throws InterruptedException {
    setupDriver();

        driver.findElement(By.id("user-name'")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("user_password");
        driver.findElement(By.xpath("//input[@id='login-button']")).click();

        Assert.assertEquals(driver.findElement(By.xpath("/h3[@data-test='error']")).getText(),"Epic sadface: Username and password do not match any user in this service");


    }


    @AfterMethod
        public void tearDown(){
        driver.quit();

    }



}
