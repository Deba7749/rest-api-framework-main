package org.op_ra.verifications;

import org.testng.asserts.SoftAssert;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.InputSource;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import java.io.StringReader;

import static org.op_ra.enums.LogType.ERROR;
import static org.op_ra.reports.FrameworkLogger.log;

public class XMLVerifications {


    /**
     *  This method loop the list of elements returned by API
     *
     */
    public static void valueIsPresentInXmlResponse(SoftAssert softAssert, String xmlString, String objectName, String attributeName,
                                                   String expectedValue){
        try {
            // Parse the XML string
            Document document = getDocumentInterface(xmlString);
            document.getDocumentElement().normalize();

            // Get the root element
            Element root = document.getDocumentElement();

            // Example: Get all elements
            NodeList itemList = root.getElementsByTagName(objectName);

            // Iterate through the items
            for (int i = 0; i < itemList.getLength(); i++) {
                Node node = itemList.item(i);

                if (node.getNodeType() == Node.ELEMENT_NODE) {
                    Element element = (Element) node;

                    // Extract data from XML elements
                    String actualElementValue = getElementValue(element, attributeName);
                    softAssert.assertTrue(actualElementValue.toLowerCase().contains(expectedValue.toLowerCase()),
                            "Expected value: " + expectedValue + " is not present in element. Actual value: " + actualElementValue);
                }
            }
        } catch(Exception e) {
            log(ERROR, "There was an error when parsing the XML from the API response. Error: " + e);
        }
    }

    private static Document getDocumentInterface(String xmlString) {
        try {
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            DocumentBuilder builder = factory.newDocumentBuilder();

            return builder.parse(new InputSource(new StringReader(xmlString)));
        }catch (Exception e) {
            throw new RuntimeException("Failed to parse XML content", e);
        }
    }

    /**
     * Helper method to get text content of a tag
     */
    private static String getElementValue(Element parent, String tagName) {
        NodeList nodeList = parent.getElementsByTagName(tagName);
        if (nodeList.getLength() > 0) {
            Element element = (Element) nodeList.item(0);
            return element.getTextContent();
        }
        return "";
    }

    public static void listOfElementIsEmpty(String xmlString, String objectListName) {
        try {
            Document document = getDocumentInterface(xmlString);
            NodeList list = document.getElementsByTagName(objectListName);

            if (!(list.getLength() > 0 && !list.item(0).hasChildNodes())) {
                throw new AssertionError("List of elements is not empty.");
            }
        } catch(Exception e) {
            log(ERROR, "There was a problem getting the list of elements from XML string. Error: " + e);
        }
    }
}
