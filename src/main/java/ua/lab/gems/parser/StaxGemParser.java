package ua.lab.gems.parser;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

import javax.xml.stream.XMLInputFactory;
import javax.xml.stream.XMLStreamConstants;
import javax.xml.stream.XMLStreamReader;

import ua.lab.gems.model.Gem;
import ua.lab.gems.util.XmlTags;

/** StAX-парсер: "потягнути" події з потоку самостійно (pull-модель). */
public class StaxGemParser extends AbstractGemParser {

    @Override
    protected List<Gem> doParse(InputStream in) throws Exception {
        XMLInputFactory factory = XMLInputFactory.newInstance();
        factory.setProperty(XMLInputFactory.SUPPORT_DTD, false);
        factory.setProperty(XMLInputFactory.IS_SUPPORTING_EXTERNAL_ENTITIES, false);

        List<Gem> gems = new ArrayList<>();
        StringBuilder text = new StringBuilder();
        GemBuilder builder = null;
        XMLStreamReader reader = factory.createXMLStreamReader(in);
        try {
            while (reader.hasNext()) {
                switch (reader.next()) {
                    case XMLStreamConstants.START_ELEMENT -> {
                        text.setLength(0);
                        if (XmlTags.GEM.equals(reader.getLocalName())) {
                            builder = new GemBuilder().id(reader.getAttributeValue(null, XmlTags.ID));
                        }
                    }
                    case XMLStreamConstants.CHARACTERS -> text.append(reader.getText());
                    case XMLStreamConstants.END_ELEMENT -> {
                        String tag = reader.getLocalName();
                        if (XmlTags.GEM.equals(tag)) {
                            gems.add(builder.build());
                            builder = null;
                        } else if (builder != null) {
                            builder.setField(tag, text.toString());
                        }
                    }
                    default -> { }
                }
            }
        } finally {
            reader.close();
        }
        return gems;
    }
}