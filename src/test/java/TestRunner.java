import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;

public class TestRunner extends Setup {

    private CalcScreen calcScreen;

    @Test(priority = 1, description = "Sum of 2 numbers")
    public void doSum() {
        calcScreen = new CalcScreen(driver);

        String sum = calcScreen.doSum();
        System.out.println("Sum result: " + sum);

        Assert.assertEquals(sum, "10");
    }

    @Test(priority = 2, description = "Subtraction of 2 numbers")
    public void doSub() {
        calcScreen = new CalcScreen(driver);

        String sub = calcScreen.doSub();
        System.out.println("Subtraction result: " + sub);

        Assert.assertEquals(sub, "6");
    }

    @Test(priority = 3, description = "Multiplication of 2 numbers")
    public void doMul() {
        calcScreen = new CalcScreen(driver);

        String mul = calcScreen.doMul();
        System.out.println("Multiplication result: " + mul);

        Assert.assertEquals(mul, "30");
    }

    @Test(priority = 4, description = "Division of 2 numbers")
    public void doDiv() {
        calcScreen = new CalcScreen(driver);

        String div = calcScreen.doDiv();
        System.out.println("Division result: " + div);

        Assert.assertEquals(div, "5");
    }

    @AfterMethod
    public void clearScreen() {
        if (driver != null) {
            calcScreen = new CalcScreen(driver);
            calcScreen.clearCalculator();
        }
    }
}