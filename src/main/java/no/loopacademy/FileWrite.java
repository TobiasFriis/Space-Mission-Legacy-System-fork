package no.loopacademy;

import java.io.FileWriter;
import java.io.IOException;

public class FileWrite implements CustomWriter {

    private FileWriter fw;

    public FileWrite(String file, boolean append) throws IOException {
        this.fw = new FileWriter(file, append);
    }

    public void write(String s) throws IOException {
        fw.write(s);
    }

    public void close() throws IOException {
        fw.close();
    }
}
