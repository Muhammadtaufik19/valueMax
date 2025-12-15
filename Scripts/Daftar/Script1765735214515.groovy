import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.testng.keyword.TestNGBuiltinKeywords as TestNGKW
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.Keys as Keys

Mobile.startExistingApplication(GlobalVariable.aplicarionID)

Mobile.waitForElementNotPresent(findTestObject('Object Repository/Daftar/profil'), 0)

Mobile.delay(2)

Mobile.tap(findTestObject('Object Repository/Daftar/profil'), 0)


Mobile.waitForElementNotPresent(findTestObject('Object Repository/Daftar/Daftar disini'), 0)

Mobile.tap(findTestObject('Object Repository/Daftar/Daftar disini'), 0)


Mobile.waitForElementNotPresent(findTestObject('Object Repository/Daftar/Header Daftar Baru'), 0)

Mobile.delay(3)

Mobile.tap(findTestObject('Object Repository/Daftar/Email'), 0)

Mobile.setText(findTestObject('Object Repository/Daftar/Email'), GlobalVariable.emailDaftar,0)

Mobile.hideKeyboard()


Mobile.tap(findTestObject('Object Repository/Daftar/Nama Lengkap'), 0)

Mobile.setText(findTestObject('Object Repository/Daftar/Nama Lengkap'), GlobalVariable.namaLengkap,0)

Mobile.hideKeyboard()


Mobile.tap(findTestObject('Object Repository/Daftar/No Telefon'), 0)

Mobile.sendKeys(findTestObject('Object Repository/Daftar/No Telefon'), GlobalVariable.noTelefon)

Mobile.hideKeyboard()


Mobile.setText(findTestObject('Object Repository/Daftar/Password Valid'), GlobalVariable.password,0)

Mobile.hideKeyboard()


Mobile.tap(findTestObject('Object Repository/Daftar/Konfirmasi Password Valid'), 0)

Mobile.sendKeys(findTestObject('Object Repository/Daftar/Konfirmasi Password Valid'), GlobalVariable.konfirmasiPassword)

Mobile.hideKeyboard()

Mobile.takeScreenshot()



Mobile.tap(findTestObject('Object Repository/Daftar/Daftar'), 0)

Mobile.closeApplication()

