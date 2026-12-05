package edu.pitt.se;

public class PhysicianNotesStrategy implements DataProcessingStrategy {
    public String process(String text) {
        text = text.replace(" uhm", "");
        text = text.replace(" basically", "");

        // Expand on abbreviations
        text = text.replace("pt", "patient");
        text = text.replace("bp", "blood pressure");

        return "[NOTES] " + text;
    }
}
