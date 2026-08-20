package no.loopacademy;

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;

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

    public void runMission() throws Exception {
        for (int i = 0; i < 5; i++) {
            TelemetryReading r = client.read();

            if ("TEMP".equals(r.type)) {
                fw.write("Temperature: " + r.value + " C at " + r.timestamp + "\n");
            } else if ("PRESSURE".equals(r.type)) {
                fw.write("Pressure: " + r.value + " kPa at " + r.timestamp + "\n");
            } else {
                fw.write("Unknown reading " + r.type + "\n");
            }

            Thread.sleep(1000);
        }
    }

    public void emergencyLog(String message) throws Exception {
        fw.write("EMERGENCY: " + message + " at " + LocalDateTime.now() + "\n");
    }
}