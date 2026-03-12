import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.testobject.ConditionType
import com.kms.katalon.core.webui.driver.DriverFactory
import org.openqa.selenium.WebDriver
import org.openqa.selenium.JavascriptExecutor

TestObject byXpath(String xpath) {
    TestObject to = new TestObject()
    to.addProperty("xpath", ConditionType.EQUALS, xpath)
    return to
}

WebUI.openBrowser('')
WebUI.maximizeWindow()
WebUI.navigateToUrl('https://www.saucedemo.com/')

WebUI.waitForElementVisible(byXpath("//input[@id='user-name']"), 10)
WebUI.setText(byXpath("//input[@id='user-name']"), "standard_user")
WebUI.setEncryptedText(byXpath("//input[@id='password']"), "qcu24s4901FyWDTwXGr6XA==")
WebUI.click(byXpath("//input[@id='login-button']"))

WebUI.waitForPageLoad(10)
WebUI.delay(3)

WebDriver driver = DriverFactory.getWebDriver()
JavascriptExecutor js = (JavascriptExecutor) driver

js.executeScript(
    "document.getElementById('react-burger-menu-btn').click();"
)

WebUI.delay(3)

js.executeScript(
    "document.getElementById('logout_sidebar_link').click();"
)

WebUI.waitForElementVisible(byXpath("//input[@id='user-name']"), 10)

WebUI.delay(3)
WebUI.closeBrowser()
