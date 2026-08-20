package no.loopacademy;

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;

public class SpaceMission {

    private TelemetryClientInterface client;

    public SpaceMission(TelemetryClientInterface client) {
        this.client = client;
    }

    public void runMission(CustomWriter fw) {
        try {
            for (int i = 0; i < 5; i++) {
                TelemetryReading r = client.read();
                if ("TEMP".equals(r.type)) {
                    fw.write(
                        "Temperature: " +
                            r.value +
                            " C at " +
                            r.timestamp +
                            "\n"
                    );
                } else if ("PRESSURE".equals(r.type)) {
                    fw.write(
                        "Pressure: " + r.value + " kPa at " + r.timestamp + "\n"
                    );
                } else {
                    fw.write("Unknown reading " + r.type + "\n");
                }

                Thread.sleep(1000);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void emergencyLog(String message) {
        try (FileWriter fw = new FileWriter(Config.logFile, true)) {
            fw.write(
                "EMERGENCY: " + message + " at " + LocalDateTime.now() + "\n"
            );
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
