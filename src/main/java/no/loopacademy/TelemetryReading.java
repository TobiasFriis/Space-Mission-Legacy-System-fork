package no.loopacademy;

public class TelemetryReading {
    private String type;   // "TEMP", "PRESSURE", "OXYGEN"
    private double value;
    private long timestamp;

    public TelemetryReading(String type, double value, long timestamp) {
        this.type = type;
        this.value = value;
        this.timestamp = timestamp;
    }

    public String getType() {
        return type;
    }

    public double getValue() {
        return value;
    }

    public long getTimestamp() {
        return timestamp;
    }
}
