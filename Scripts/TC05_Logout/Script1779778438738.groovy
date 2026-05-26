import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.testobject.ConditionType

TestObject username = new TestObject('username')
username.addProperty('id', ConditionType.EQUALS, 'user-name')

TestObject password = new TestObject('password')
password.addProperty('id', ConditionType.EQUALS, 'password')

TestObject loginBtn = new TestObject('loginBtn')
loginBtn.addProperty('id', ConditionType.EQUALS, 'login-button')

TestObject burgerMenu = new TestObject('burgerMenu')
burgerMenu.addProperty('id', ConditionType.EQUALS, 'react-burger-menu-btn')

TestObject logoutBtn = new TestObject('logoutBtn')
logoutBtn.addProperty('id', ConditionType.EQUALS, 'logout_sidebar_link')

WebUI.openBrowser('https://www.saucedemo.com')
WebUI.delay(2)
WebUI.setText(username, 'standard_user')
WebUI.setText(password, 'secret_sauce')
WebUI.click(loginBtn)
WebUI.delay(2)
WebUI.click(burgerMenu)
WebUI.delay(3)
WebUI.executeJavaScript("document.getElementById('logout_sidebar_link').click()", null)
WebUI.verifyTextPresent('Accepted usernames are', false)
WebUI.closeBrowser()