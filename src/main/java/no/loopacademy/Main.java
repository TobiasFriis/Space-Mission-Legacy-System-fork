package no.loopacademy;

import java.io.IOException;

public class Main {

    public static void main(String[] args) {
        try {
            SpaceMission mission = new SpaceMission(new TelemetryClient());
            FileWrite writer = new FileWrite(Config.logFile, true);
            mission.runMission(writer);
            writer.close();

            mission.emergencyLog("oxygen leak detected");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
