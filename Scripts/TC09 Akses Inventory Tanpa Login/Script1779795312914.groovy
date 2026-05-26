import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

WebUI.openBrowser('https://www.saucedemo.com/inventory.html')
WebUI.delay(2)
WebUI.verifyTextPresent('You can only access', false)
WebUI.closeBrowser()