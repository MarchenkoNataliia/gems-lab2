package ua.lab.gems.parser;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

import javax.xml.XMLConstants;
import javax.xml.parsers.SAXParserFactory;

import org.xml.sax.Attributes;
import org.xml.sax.helpers.DefaultHandler;

import ua.lab.gems.model.Gem;
import ua.lab.gems.util.XmlTags;

/** SAX-парсер: подієвий, читає файл послідовно. */
public class SaxGemParser extends AbstractGemParser {

    @Override
    protected List<Gem> doParse(InputStream in) throws Exception {
        SAXParserFactory factory = SAXParserFactory.newInstance();
        factory.setFeature(XMLConstants.FEATURE_SECURE_PROCESSING, true);
        GemHandler handler = new GemHandler();
        factory.newSAXParser().parse(in, handler);
        return handler.gems;
    }

    private static final class GemHandler extends DefaultHandler {
        private final List<Gem> gems = new ArrayList<>();
        private final StringBuilder text = new StringBuilder();
        private GemBuilder builder;

        @Override
        public void startElement(String uri, String localName, String qName, Attributes attributes) {
            text.setLength(0);
            if (XmlTags.GEM.equals(qName)) {
                builder = new GemBuilder().id(attributes.getValue(XmlTags.ID));
            }
        }

        @Override
        public void characters(char[] ch, int start, int length) {
            text.append(ch, start, length);
        }

        @Override
        public void endElement(String uri, String localName, String qName) {
            if (XmlTags.GEM.equals(qName)) {
                gems.add(builder.build());
                builder = null;
            } else if (builder != null) {
                builder.setField(qName, text.toString());
            }
        }
    }
}