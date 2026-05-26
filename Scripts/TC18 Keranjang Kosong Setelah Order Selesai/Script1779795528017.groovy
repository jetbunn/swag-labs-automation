import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.testobject.ConditionType

TestObject username = new TestObject('username')
username.addProperty('id', ConditionType.EQUALS, 'user-name')

TestObject password = new TestObject('password')
password.addProperty('id', ConditionType.EQUALS, 'password')

TestObject loginBtn = new TestObject('loginBtn')
loginBtn.addProperty('id', ConditionType.EQUALS, 'login-button')

TestObject addToCart = new TestObject('addToCart')
addToCart.addProperty('id', ConditionType.EQUALS, 'add-to-cart-sauce-labs-backpack')

TestObject cartIcon = new TestObject('cartIcon')
cartIcon.addProperty('css', ConditionType.EQUALS, '.shopping_cart_link')

TestObject checkoutBtn = new TestObject('checkoutBtn')
checkoutBtn.addProperty('id', ConditionType.EQUALS, 'checkout')

TestObject firstname = new TestObject('firstname')
firstname.addProperty('id', ConditionType.EQUALS, 'first-name')

TestObject lastname = new TestObject('lastname')
lastname.addProperty('id', ConditionType.EQUALS, 'last-name')

TestObject zipcode = new TestObject('zipcode')
zipcode.addProperty('id', ConditionType.EQUALS, 'postal-code')

TestObject continueBtn = new TestObject('continueBtn')
continueBtn.addProperty('id', ConditionType.EQUALS, 'continue')

TestObject finishBtn = new TestObject('finishBtn')
finishBtn.addProperty('id', ConditionType.EQUALS, 'finish')

TestObject backHomeBtn = new TestObject('backHomeBtn')
backHomeBtn.addProperty('id', ConditionType.EQUALS, 'back-to-products')

TestObject cartBadge = new TestObject('cartBadge')
cartBadge.addProperty('css', ConditionType.EQUALS, '.shopping_cart_badge')

WebUI.openBrowser('https://www.saucedemo.com')
WebUI.delay(2)
WebUI.setText(username, 'standard_user')
WebUI.setText(password, 'secret_sauce')
WebUI.click(loginBtn)
WebUI.delay(2)
WebUI.click(addToCart)
WebUI.click(cartIcon)
WebUI.delay(1)
WebUI.click(checkoutBtn)
WebUI.delay(1)
WebUI.setText(firstname, 'Budi')
WebUI.setText(lastname, 'Santoso')
WebUI.setText(zipcode, '12345')
WebUI.click(continueBtn)
WebUI.delay(1)
WebUI.click(finishBtn)
WebUI.delay(1)
WebUI.click(backHomeBtn)
WebUI.delay(1)
WebUI.verifyElementNotPresent(cartBadge, 3)
WebUI.closeBrowser()