package no.loopacademy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.PrintStream;
import org.junit.jupiter.api.Test;

public class SpaceMissionTest {

    @Test
    public void runMission_telemetryReadingAndSpaceMissionWithMockTelemetryClient_OutputWithValueOneAndTimestampOneAndTypeTemp() {
        TelemetryReading tr = new TelemetryReading();
        tr.type = "TEMP";
        tr.value = 1d;
        tr.timestamp = 1;

        String expectedOutput = "Temperature: 1.0 C at 1\n";

        SpaceMission sm = new SpaceMission(new TelemetryClientMock());

        class MockWriter implements CustomWriter {

            private String output;

            public void write(String s) throws IOException {
                this.output = s;
            }

            public String getOutput() {
                return this.output;
            }
        }

        MockWriter mw = new MockWriter();

        sm.runMission(mw);

        String actual = mw.getOutput();
        assertEquals(expectedOutput, actual);
    }

    @Test
    public void telemetryClientConnect_telemetryClientAndByteArrayOutputStream_valueFromConfigFile() {
        ByteArrayOutputStream byteOut = new ByteArrayOutputStream();
        PrintStream ps = System.out;
        System.setOut(new PrintStream(byteOut));

        String expectedOutput =
            "Connecting to telemetry at spacecraft://localhost:9000\n";

        try {
            new TelemetryClient();
        } finally {
            System.setOut(ps);
        }

        assertEquals(expectedOutput, byteOut.toString());
    }
}
