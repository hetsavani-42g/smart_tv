package com.gears42.printertest;

import java.io.StringWriter;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;

import org.w3c.dom.Document;
import org.w3c.dom.Element;

public class XmlUtility {
	public static Document createNewDocument() {
		try {
			final DocumentBuilderFactory docFactory = DocumentBuilderFactory.newInstance();
			final DocumentBuilder docBuilder = docFactory.newDocumentBuilder();

			return docBuilder.newDocument();
		} catch (final Exception e) {
			System.out.println(e);
		}
		return null;
	}
	
	public static Element addTextNode(final Document doc, final Element parent, final String nodeName,
			final String nodeValue) {
		final Element firstname = doc.createElement(nodeName);
		firstname.appendChild(doc.createTextNode(nodeValue));
		parent.appendChild(firstname);
		return firstname;
	}
	
	public static String docToString(final Document doc) {
		try {
			final TransformerFactory transformerFactory = TransformerFactory.newInstance();
			final Transformer transformer = transformerFactory.newTransformer();
			final DOMSource source = new DOMSource(doc);
			final StringWriter writer = new StringWriter();
			final StreamResult result = new StreamResult(writer);
			transformer.transform(source, result);
			return writer.toString();
		} catch (final Exception e) {
			System.out.println(e);
		}
		return null;
	}

}
