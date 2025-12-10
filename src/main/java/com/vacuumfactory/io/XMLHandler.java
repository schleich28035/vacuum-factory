package com.vacuumfactory.io;

import com.vacuumfactory.model.VacuumCleaner;
import com.vacuumfactory.storage.AbstractStorage;
import org.w3c.dom.*;
import javax.xml.parsers.*;
import javax.xml.transform.*;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * Класс для работы с XML файлами (DOM)
 */
public class XMLHandler {
    private SimpleDateFormat dateFormat = new SimpleDateFormat("dd.MM.yyyy");
    private DocumentBuilderFactory factory;
    private TransformerFactory transformerFactory;

    public XMLHandler() {
        factory = DocumentBuilderFactory.newInstance();
        transformerFactory = TransformerFactory.newInstance();
    }

    /**
     * Чтение из XML файла
     */
    public void readFromXML(String filename, AbstractStorage storage) {
        try {
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document doc = builder.parse(new File(filename));
            doc.getDocumentElement().normalize();

            NodeList nodeList = doc.getElementsByTagName("vacuum");

            for (int i = 0; i < nodeList.getLength(); i++) {
                Node node = nodeList.item(i);
                if (node.getNodeType() == Node.ELEMENT_NODE) {
                    Element element = (Element) node;
                    VacuumCleaner vacuum = parseElement(element);
                    if (vacuum.validate()) {
                        storage.add(vacuum);
                    }
                }
            }

            System.out.println("Загружено из XML: " + storage.size() + " записей");
        } catch (Exception e) {
            System.err.println("Ошибка чтения XML: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * Парсинг элемента XML в объект
     */
    private VacuumCleaner parseElement(Element element) throws Exception {
        VacuumCleaner vacuum = new VacuumCleaner();

        vacuum.setId(Integer.parseInt(getElementText(element, "id")));
        vacuum.setType(getElementText(element, "type"));
        vacuum.setModel(getElementText(element, "model"));
        vacuum.setPowerWatts(Integer.parseInt(getElementText(element, "powerWatts")));
        vacuum.setDustCapacityLiters(Double.parseDouble(getElementText(element, "dustCapacity")));
        vacuum.setFilterType(getElementText(element, "filterType"));
        vacuum.setRobotic(Boolean.parseBoolean(getElementText(element, "isRobotic")));
        vacuum.setWeight(Double.parseDouble(getElementText(element, "weight")));

        String dateStr = getElementText(element, "manufactureDate");
        if (!dateStr.isEmpty()) {
            vacuum.setManufactureDate(dateFormat.parse(dateStr));
        }

        vacuum.setPrice(Double.parseDouble(getElementText(element, "price")));

        return vacuum;
    }

    /**
     * Получение текста элемента
     */
    private String getElementText(Element parent, String tagName) {
        NodeList nodeList = parent.getElementsByTagName(tagName);
        if (nodeList.getLength() > 0) {
            return nodeList.item(0).getTextContent();
        }
        return "";
    }

    /**
     * Запись в XML файл
     */
    public void writeToXML(String filename, AbstractStorage storage) {
        try {
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document doc = builder.newDocument();

            // Корневой элемент
            Element rootElement = doc.createElement("vacuums");
            doc.appendChild(rootElement);

            // Добавление элементов
            for (VacuumCleaner vacuum : storage.getAll()) {
                Element vacuumElement = createVacuumElement(doc, vacuum);
                rootElement.appendChild(vacuumElement);
            }

            // Запись в файл
            Transformer transformer = transformerFactory.newTransformer();
            transformer.setOutputProperty(OutputKeys.INDENT, "yes");
            transformer.setOutputProperty("{http://xml.apache.org/xslt}indent-amount", "2");

            DOMSource source = new DOMSource(doc);
            StreamResult result = new StreamResult(new File(filename));
            transformer.transform(source, result);

            System.out.println("Сохранено в XML: " + storage.size() + " записей");
        } catch (Exception e) {
            System.err.println("Ошибка записи XML: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * Создание элемента для пылесоса
     */
    private Element createVacuumElement(Document doc, VacuumCleaner vacuum) {
        Element element = doc.createElement("vacuum");

        element.appendChild(createTextElement(doc, "id", String.valueOf(vacuum.getId())));
        element.appendChild(createTextElement(doc, "type", vacuum.getType()));
        element.appendChild(createTextElement(doc, "model", vacuum.getModel()));
        element.appendChild(createTextElement(doc, "powerWatts", String.valueOf(vacuum.getPowerWatts())));
        element.appendChild(createTextElement(doc, "dustCapacity", String.valueOf(vacuum.getDustCapacityLiters())));
        element.appendChild(createTextElement(doc, "filterType", vacuum.getFilterType()));
        element.appendChild(createTextElement(doc, "isRobotic", String.valueOf(vacuum.isRobotic())));
        element.appendChild(createTextElement(doc, "weight", String.valueOf(vacuum.getWeight())));

        if (vacuum.getManufactureDate() != null) {
            element.appendChild(createTextElement(doc, "manufactureDate",
                    dateFormat.format(vacuum.getManufactureDate())));
        }

        element.appendChild(createTextElement(doc, "price", String.valueOf(vacuum.getPrice())));

        return element;
    }

    /**
     * Создание текстового элемента
     */
    private Element createTextElement(Document doc, String name, String value) {
        Element element = doc.createElement(name);
        element.appendChild(doc.createTextNode(value));
        return element;
    }
}
