package no.loopacademy;

import java.io.FileWriter;

public class CustomFileWriter implements FileWriterInterface {
    FileWriter fw;
    CustomFileWriter(String filePath, boolean append) throws Exception {
        this.fw = new FileWriter(filePath, append);
    }
    
    public void write(String str) {
        try {
            fw.write(str);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void close() {
        try {
            fw.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
}
