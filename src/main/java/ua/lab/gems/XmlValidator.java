package ua.lab.gems;

import java.io.IOException;
import java.nio.file.Path;
import java.util.logging.Logger;

import javax.xml.XMLConstants;
import javax.xml.transform.stream.StreamSource;
import javax.xml.validation.Schema;
import javax.xml.validation.SchemaFactory;

import org.xml.sax.SAXException;

import ua.lab.gems.util.AppLogger;

/** Валідація XML-документа за XSD-схемою. */
public class XmlValidator {

    private static final Logger LOG = AppLogger.get(XmlValidator.class);

    public boolean isValid(Path xmlFile, Path xsdFile) {
        try {
            SchemaFactory factory = SchemaFactory.newInstance(XMLConstants.W3C_XML_SCHEMA_NS_URI);
            Schema schema = factory.newSchema(xsdFile.toFile());
            schema.newValidator().validate(new StreamSource(xmlFile.toFile()));
            LOG.info(() -> "Файл " + xmlFile + " ВАЛІДНИЙ відносно " + xsdFile);
            return true;
        } catch (SAXException e) {
            LOG.warning("Файл " + xmlFile + " НЕвалідний: " + e.getMessage());
            return false;
        } catch (IOException e) {
            LOG.severe("Не вдалося прочитати файл: " + e.getMessage());
            return false;
        }
    }
}