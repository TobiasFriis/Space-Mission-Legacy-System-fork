package no.loopacademy;

public class Main {
    public static void main(String[] args) {



        try {
            SpaceMission mission = new SpaceMission();
            mission.runMission(() -> mission.getClient().read());
            mission.emergencyLog("oxygen leak detected");
        } catch (Exception e) {
            e.printStackTrace();    
        }




    }
}