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
WebUI.setText(username, 'standard_user')
WebUI.setText(password, 'secret_sauce')
WebUI.click(loginBtn)
WebUI.delay(2)

// Pilih sort harga rendah ke tinggi pakai JavaScript
WebUI.executeJavaScript("""
    var select = document.querySelector('.product_sort_container');
    select.value = 'lohi';
    select.dispatchEvent(new Event('change'));
""", null)

WebUI.delay(2)
WebUI.verifyTextPresent('$7.99', false)
WebUI.closeBrowser()