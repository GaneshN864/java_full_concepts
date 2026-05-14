package XML;

import java.io.File;
import java.io.IOException;

import javax.xml.XMLConstants;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.validation.Schema;
import javax.xml.validation.SchemaFactory;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.xml.sax.SAXException;

public class ReadXml {
	public static void main(String[] args) throws ParserConfigurationException, SAXException, IOException {
		// load the file
		File file = new File("src/XML/practiceXML.xml");

		// Schema loading
		// 1.create schema factory for XSD
		SchemaFactory schemaFactory = SchemaFactory.newInstance(XMLConstants.W3C_XML_SCHEMA_NS_URI);

		// 2. load XSD Schema
		Schema schema = schemaFactory.newSchema(new File("src/XML/practiceXSD.xsd"));

		// DocumentBuilderFactory
		DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
		factory.setSchema(schema);

		// create DocumentBuilder
		DocumentBuilder builder = factory.newDocumentBuilder();

		// parse XML and create Document
		Document document = builder.parse(file);

		// normalize the XML structure
		document.getDocumentElement().normalize();

		// get root element
		Element employeesEmployee = document.getDocumentElement();
		System.out.println("Root Element: " + employeesEmployee.getNodeName());

		// read Elements
		Element employeeEmployee = (Element) employeesEmployee.getElementsByTagName("employee").item(0);
		for (int i = 0; i <= 1; i++) {
			String name = employeesEmployee.getElementsByTagName("name").item(i).getTextContent();

			String age = employeesEmployee.getElementsByTagName("age").item(i).getTextContent();

			String dept = employeesEmployee.getElementsByTagName("department").item(i).getTextContent();

			System.out.println("name: " + name + " age: " + age + " dept: " + dept);
		}

	}

}
