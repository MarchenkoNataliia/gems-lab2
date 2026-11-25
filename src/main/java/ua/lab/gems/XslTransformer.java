package ua.lab.gems;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.logging.Logger;

import javax.xml.transform.OutputKeys;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.stream.StreamResult;
import javax.xml.transform.stream.StreamSource;

import ua.lab.gems.util.AppLogger;

/** XSL-перетворення XML у XML зі зміненою структурою. */
public class XslTransformer {

    private static final Logger LOG = AppLogger.get(XslTransformer.class);

    public void transform(Path xmlFile, Path xslFile, Path outputFile) throws TransformerException, IOException {
        Path parent = outputFile.toAbsolutePath().getParent();
        if (parent != null) {
            Files.createDirectories(parent);
        }
        Transformer transformer = TransformerFactory.newInstance()
                .newTransformer(new StreamSource(xslFile.toFile()));
        transformer.setOutputProperty(OutputKeys.ENCODING, "UTF-8");
        transformer.setOutputProperty(OutputKeys.INDENT, "yes");
        // Пишемо в байтовий потік, щоб кодування було саме UTF-8
        try (OutputStream out = Files.newOutputStream(outputFile)) {
            transformer.transform(new StreamSource(xmlFile.toFile()), new StreamResult(out));
        }
        LOG.info(() -> "Результат XSL-перетворення збережено в " + outputFile);
    }
}