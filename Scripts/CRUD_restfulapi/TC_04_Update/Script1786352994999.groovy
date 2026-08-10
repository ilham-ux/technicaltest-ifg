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
import groovy.json.JsonSlurper


// Post Create
def postResponse = WS.sendRequest(
	findTestObject('Post')
)

WS.verifyResponseStatusCode(postResponse, 200)

println("POST Response:")
println(postResponse.getResponseBodyContent())

// Parse response
def postJson = new JsonSlurper().parseText(
	postResponse.getResponseBodyContent()
)

// Ambil ID dari response POST
def objectId = postJson.id

assert objectId != null

println("Object ID: " + objectId)


// Put Update
def putRequest = findTestObject(
	'Update'
)

// Masukkan ID hasil POST ke endpoint
putRequest.setRestUrl(
	"https://api.restful-api.dev/objects/${objectId}"
)

def putResponse = WS.sendRequest(putRequest)

// Validasi PUT
WS.verifyResponseStatusCode(putResponse, 200)

println("PUT Response:")
println(putResponse.getResponseBodyContent())

// Validasi Response

def putJson = new JsonSlurper().parseText(
	putResponse.getResponseBodyContent()
)

assert putJson.id == objectId
assert putJson.name == 'Apple MacBook Pro 16'
assert putJson.data.year == 2019
assert putJson.data.price == 2049.99
assert putJson.data.'CPU model' == 'Intel Core i9'
assert putJson.data.'Hard disk size' == '1 TB'
assert putJson.data.color == 'silver'

println("PUT update successful!")
