package ua.lab.gems.model;

/**
 * Візуальні параметри каменя.
 *
 * @param color        колір
 * @param transparency прозорість у відсотках (0-100)
 * @param faces        кількість граней (4-15)
 */
public record VisualParameters(String color, int transparency, int faces) {
}