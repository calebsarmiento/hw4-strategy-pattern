package edu.pitt.se;

public class AppointmentScheduleStrategy implements DataProcessingStrategy {
    public String process(String text) {
        // Normalize time (simulated, naive way)
        text = text.replace("9am", "09:00");
        text = text.replace("10am", "10:00");
        text = text.replace("2pm", "14:00");
        text = text.replace("3pm", "15:00");

        return "[SCHEDULE] " + text;
    }
}
