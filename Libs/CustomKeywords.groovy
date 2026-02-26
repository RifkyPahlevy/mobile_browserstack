
/**
 * This class is generated automatically by Katalon Studio and should not be modified or deleted.
 */

import com.kms.katalon.core.testobject.TestObject

import java.lang.String


 /**
	 * Refresh browser
	 */ 
def static "login_keyword.refreshBrowser"() {
    (new login_keyword()).refreshBrowser()
}

 /**
	 * Click element
	 * @param to Katalon test object
	 */ 
def static "login_keyword.clickElement"(
    	TestObject to	) {
    (new login_keyword()).clickElement(
        	to)
}

 /**
	 * Get all rows of HTML table
	 * @param table Katalon test object represent for HTML table
	 * @param outerTagName outer tag name of TR tag, usually is TBODY
	 * @return All rows inside HTML table
	 */ 
def static "login_keyword.getHtmlTableRows"(
    	TestObject table	
     , 	String outerTagName	) {
    (new login_keyword()).getHtmlTableRows(
        	table
         , 	outerTagName)
}
