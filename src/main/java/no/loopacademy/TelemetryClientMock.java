package no.loopacademy;

public class TelemetryClientMock implements TelemetryClientInterface {

    public TelemetryReading read() {
        TelemetryReading tr = new TelemetryReading();
        tr.type = "TEMP";
        tr.value = 1;
        tr.timestamp = 1;
        return tr;
    }
}
