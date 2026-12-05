package edu.pitt.se;

public class PatientDataStrategy implements DataProcessingStrategy {
    public String process(String text) {
        // Check record structure
        if (!text.contains("Name") || !text.contains("Condition")) {
            return "Invalid patient record.";
        }

        // Anonymize name (naive)
        text = text.replaceAll("Name: [A-Za-z ]+", "Name: *****");

        return "[PATIENT] " + text;
    }
}
