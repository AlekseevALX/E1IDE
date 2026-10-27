package com.e1ide;

import org.w3c.dom.*;
import org.xml.sax.SAXException;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

public class Buttons {

    public static ArrayList<Button> buttons = new ArrayList<>();

    public static void addButtonInList(Button button){
        buttons.add(button);
    }

    public static void findButtons() throws ParserConfigurationException, IOException, SAXException {
        String docactionspath = MainClass.getUserSettingsMap().get("docPath").concat("\\DocumentActions.xml");

        DocumentBuilderFactory documentBuilderFactory = DocumentBuilderFactory.newInstance();
        DocumentBuilder documentBuilder = documentBuilderFactory.newDocumentBuilder();

        File file = new File(docactionspath);
        Document document = documentBuilder.parse(file);
        Element nodeList = document.getDocumentElement();
        NodeList buttons = nodeList.getChildNodes();


        for (int i = 0; i < buttons.getLength(); i++) {
            Node node = buttons.item(1);
            if (node.getNodeName().equals("Location")) {
                readButtonsFromLocation(node);
            }
        }
        int a = 3; //D-D
    }

    public static void readButtonsFromLocation(Node nodeLocation) {
        NodeList nodeList = nodeLocation.getChildNodes();
        for (int i = 0; i < nodeList.getLength(); i++) {
            Node nodeButton = nodeList.item(i);

            if (nodeButton.getNodeName().equals("Button")) {

                Button button = new Button();

                NamedNodeMap attr = nodeButton.getAttributes();

                for (int j = 0; j < attr.getLength(); j++) {

                    if (attr.item(j).getNodeName().equals("name")) {
                        button.setName(attr.item(j).getNodeValue());
                    }
                }
                Buttons.addButtonInList(button);
            }

        }
    }
}
