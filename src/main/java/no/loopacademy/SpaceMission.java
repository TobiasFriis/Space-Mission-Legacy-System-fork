package no.loopacademy;

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.function.Function;
import java.util.function.Supplier;

public class SpaceMission {
    private TelemetryClient client;
    private FileWriterInterface fw;

    public SpaceMission() throws Exception {
        this.client = new TelemetryClient();
        this.fw = new CustomFileWriter(Config.logFile, true);
    }

    public SpaceMission(FileWriterInterface fw, TelemetryClient client) throws Exception {
        this.client = client;
        this.fw = fw;
    }

    public void runMission(Supplier<TelemetryReading> clientReader) throws Exception {
        for (int i = 0; i < 5; i++) {
            TelemetryReading r = clientReader.get();

            if ("TEMP".equals(r.getType())) {
                fw.write("Temperature: " + r.getValue() + " C at " + r.getTimestamp() + "\n");
            } else if ("PRESSURE".equals(r.getType())) {
                fw.write("Pressure: " + r.getValue() + " kPa at " + r.getTimestamp() + "\n");
            } else {
                fw.write("Unknown reading " + r.getType() + "\n");
            }


            Thread.sleep(1000);
        }
        fw.close();
    }

    public void emergencyLog(String message) throws Exception {
        fw.write("EMERGENCY: " + message + " at " + LocalDateTime.now() + "\n");
    }

    public TelemetryClient getClient() {
        return client;
    }
}