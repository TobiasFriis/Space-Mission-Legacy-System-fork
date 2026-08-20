package no.loopacademy;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;


public class SpaceMissionTest {

    public class FileWriterMock implements FileWriterInterface {
        public String lastWritten = "";

        public void write(String str) {
            lastWritten = str;
        }
    }

    @Test
    public void runMissionTest_testStringIsFormattedCorrectly() {
        // ASSERT
        try {
            String expectedString = "Temperature: " + 1 + " C at " + 1 + "\n";
            TelemetryClient client = new TelemetryClient();
            FileWriterMock fw = new FileWriterMock();
            SpaceMission mission = new SpaceMission(fw, client);

            // ACT
            mission.runMission();

            // ASSERT
            assertEquals(expectedString, fw.lastWritten);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    

}
