import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.testobject.ConditionType

TestObject username = new TestObject('username')
username.addProperty('id', ConditionType.EQUALS, 'user-name')

TestObject password = new TestObject('password')
password.addProperty('id', ConditionType.EQUALS, 'password')

TestObject loginBtn = new TestObject('loginBtn')
loginBtn.addProperty('id', ConditionType.EQUALS, 'login-button')

WebUI.openBrowser('https://www.saucedemo.com')
WebUI.delay(2)
WebUI.setText(username, 'salah123')
WebUI.setText(password, 'salah123')
WebUI.click(loginBtn)
WebUI.delay(1)
WebUI.verifyTextPresent('Username and password do not match', false)
WebUI.closeBrowser()