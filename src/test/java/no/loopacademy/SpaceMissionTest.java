package no.loopacademy;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;


public class SpaceMissionTest {

    public class FileWriterMock implements FileWriterInterface {
        public String lastWritten = "";

        public void write(String str) {
            lastWritten = str;
        }
        public void close() {
            // Do nothing
        }
    }
    public class TelemetryReadingMocker extends TelemetryClient {
        public TelemetryReading reading;

        public TelemetryReadingMocker(String type, double value, long timestamp) {
            this.reading = new TelemetryReading(type, value, timestamp);
        }

        public TelemetryReading read() {
            return reading;
        }
    }

    @Test
    public void runMissionTest_testStringIsFormattedCorrectly() {
        // ASSERT
        try {
            String expectedString = "Temperature: " + 1d + " C at " + 1 + "\n";
            TelemetryClient client = new TelemetryClient();
            FileWriterMock fw = new FileWriterMock();
            TelemetryReadingMocker readingMock = new TelemetryReadingMocker("TEMP", 1, 1);
            SpaceMission mission = new SpaceMission(fw, client);

            // ACT
            mission.runMission(() -> readingMock.read());

            // ASSERT
            assertEquals(expectedString, fw.lastWritten);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
}
