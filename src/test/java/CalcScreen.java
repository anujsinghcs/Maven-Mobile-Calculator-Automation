import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.qameta.allure.Step;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import java.time.Duration;

public class CalcScreen {

    // Digits
    @AndroidFindBy(id = Setup.PACKAGE_ID + ":id/digit_0")
    private WebElement btn0;

    @AndroidFindBy(id = Setup.PACKAGE_ID + ":id/digit_1")
    private WebElement btn1;

    @AndroidFindBy(id = Setup.PACKAGE_ID + ":id/digit_2")
    private WebElement btn2;

    @AndroidFindBy(id = Setup.PACKAGE_ID + ":id/digit_3")
    private WebElement btn3;

    @AndroidFindBy(id = Setup.PACKAGE_ID + ":id/digit_4")
    private WebElement btn4;

    @AndroidFindBy(id = Setup.PACKAGE_ID + ":id/digit_5")
    private WebElement btn5;

    @AndroidFindBy(id = Setup.PACKAGE_ID + ":id/digit_6")
    private WebElement btn6;

    @AndroidFindBy(id = Setup.PACKAGE_ID + ":id/digit_7")
    private WebElement btn7;

    @AndroidFindBy(id = Setup.PACKAGE_ID + ":id/digit_8")
    private WebElement btn8;

    @AndroidFindBy(id = Setup.PACKAGE_ID + ":id/digit_9")
    private WebElement btn9;

    // Operations
    @AndroidFindBy(id = Setup.PACKAGE_ID + ":id/op_add")
    private WebElement btnPlus;

    @AndroidFindBy(id = Setup.PACKAGE_ID + ":id/op_sub")
    private WebElement btnMinus;

    @AndroidFindBy(id = Setup.PACKAGE_ID + ":id/op_div")
    private WebElement btnDiv;

    @AndroidFindBy(id = Setup.PACKAGE_ID + ":id/op_mul")
    private WebElement btnMul;

    @AndroidFindBy(id = Setup.PACKAGE_ID + ":id/op_pct")
    private WebElement btnPercentage;

    @AndroidFindBy(id = Setup.PACKAGE_ID + ":id/eq")
    private WebElement btnEqual;

    @AndroidFindBy(id = Setup.PACKAGE_ID + ":id/clr")
    private WebElement btnClear;

    @AndroidFindBy(id = Setup.PACKAGE_ID + ":id/result_final")
    private WebElement resultFinal;

    public CalcScreen(AndroidDriver driver) {
        PageFactory.initElements(
                new AppiumFieldDecorator(driver, Duration.ofSeconds(10)),
                this
        );
    }

    // ---------------- Test Actions ----------------

    @Step("Perform addition")
    public String doSum() {
        btn7.click();
        btnPlus.click();
        btn3.click();
        btnEqual.click();
        return resultFinal.getText();
    }

    @Step("Perform subtraction")
    public String doSub() {
        btn1.click();
        btn0.click();
        btnMinus.click();
        btn4.click();
        btnEqual.click();
        return resultFinal.getText();
    }

    @Step("Perform multiplication")
    public String doMul() {
        btn5.click();
        btnMul.click();
        btn6.click();
        btnEqual.click();
        return resultFinal.getText();
    }

    @Step("Perform division")
    public String doDiv() {
        btn2.click();
        btn0.click();
        btnDiv.click();
        btn4.click();
        btnEqual.click();
        return resultFinal.getText();
    }

    public void clearCalculator() {
        btnClear.click();
    }
}