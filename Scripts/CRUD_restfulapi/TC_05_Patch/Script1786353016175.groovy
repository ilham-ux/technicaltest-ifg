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
import static com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords.*
import groovy.json.JsonSlurper

// Post Create
def postResponse = WS.sendRequest(
	findTestObject('Post')
	)

WS.verifyResponseStatusCode(postResponse, 200)

println("POST Response:")

println(postResponse.getResponseBodyContent())

// Parse response
def postJson = new JsonSlurper().parseText(postResponse.getResponseBodyContent())

// Ambil ID hasil POST
def objectId = postJson.id

assert objectId != null

println('Created Object ID: ' + objectId)

// Patch Update
def patchRequest = findTestObject('Update Patch')

// Masukkan ID hasil POST ke endpoint
patchRequest.setRestUrl("https://api.restful-api.dev/objects/$objectId")

def patchResponse = WS.sendRequest(patchRequest)

WS.verifyResponseStatusCode(patchResponse, 200)

println('PATCH Response:')

println(patchResponse.getResponseBodyContent())

// Validasi Response
def patchJson = new JsonSlurper().parseText(patchResponse.getResponseBodyContent()
	)
assert patchJson.name == 'Apple MacBook Pro 167'
assert patchJson.data.year == 2019
assert patchJson.data.price == 1849.99
assert patchJson.data.'CPU model' == 'Intel Core i9'
assert patchJson.data.'Hard disk size' == '1 TB'
assert patchJson.updatedAt != null

println('PATCH update successful!')


