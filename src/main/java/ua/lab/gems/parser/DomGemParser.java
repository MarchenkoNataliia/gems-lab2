package ua.lab.gems.parser;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

import javax.xml.XMLConstants;
import javax.xml.parsers.DocumentBuilderFactory;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

import ua.lab.gems.model.Gem;
import ua.lab.gems.util.XmlTags;

/** DOM-парсер: завантажує все дерево документа в пам'ять. */
public class DomGemParser extends AbstractGemParser {

    @Override
    protected List<Gem> doParse(InputStream in) throws Exception {
        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        factory.setFeature(XMLConstants.FEATURE_SECURE_PROCESSING, true);
        Document document = factory.newDocumentBuilder().parse(in);
        document.getDocumentElement().normalize();

        NodeList gemNodes = document.getElementsByTagName(XmlTags.GEM);
        List<Gem> gems = new ArrayList<>();
        for (int i = 0; i < gemNodes.getLength(); i++) {
            Element element = (Element) gemNodes.item(i);
            GemBuilder builder = new GemBuilder().id(element.getAttribute(XmlTags.ID));
            for (String tag : XmlTags.LEAF_TAGS) {
                NodeList nodes = element.getElementsByTagName(tag);
                if (nodes.getLength() > 0) {
                    builder.setField(tag, nodes.item(0).getTextContent());
                }
            }
            gems.add(builder.build());
        }
        return gems;
    }
}