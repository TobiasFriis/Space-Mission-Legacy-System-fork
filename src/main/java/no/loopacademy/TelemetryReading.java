package no.loopacademy;

public class TelemetryReading {
    public String type;   // "TEMP", "PRESSURE", "OXYGEN"
    public double value;
    public long timestamp;

    public TelemetryReading() {
    }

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
