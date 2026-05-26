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
WebUI.setText(username, 'locked_out_user')
WebUI.setText(password, 'secret_sauce')
WebUI.click(loginBtn)
WebUI.delay(2)
WebUI.verifyTextPresent('Sorry, this user has been locked out', false)
WebUI.closeBrowser()