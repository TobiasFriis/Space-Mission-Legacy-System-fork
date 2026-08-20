package no.loopacademy;

import java.util.Random;

public class TelemetryClient implements ClientReaderInterface {
    public TelemetryClient() {
        connect(Config.telemetryEndpoint);
    }

    private void connect(String endpoint) {
        System.out.println("Connecting to telemetry at " + endpoint);
    }

    public TelemetryReading read() {
        Random r = new Random();
        String type = r.nextBoolean() ? "TEMP" : "PRESSURE";
        double value = r.nextDouble() * 100;
        long timestamp = System.currentTimeMillis();
        return new TelemetryReading(type, value, timestamp);
    }
}