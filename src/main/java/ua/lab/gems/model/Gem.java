package ua.lab.gems.model;

import java.util.Locale;

/**
 * Дорогоцінний або напівдорогоцінний камінь.
 *
 * @param id               унікальний ідентифікатор (атрибут id)
 * @param name             назва
 * @param preciousness     коштовність
 * @param origin           місце видобутку
 * @param visualParameters візуальні параметри
 * @param value            вага в каратах
 */
public record Gem(String id, String name, Preciousness preciousness, String origin,
                  VisualParameters visualParameters, double value) {

    @Override
    public String toString() {
        return String.format(Locale.ROOT, "%-3s %-9s | %-17s | %-10s | %-10s прозорість %3d%%, граней %2d | %5.2f кар.",
                id, name, preciousness.getXmlValue(), origin,
                visualParameters.color(), visualParameters.transparency(),
                visualParameters.faces(), value);
    }
}