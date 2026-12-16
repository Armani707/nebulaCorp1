package nebulaCorp;

import java.util.Arrays;

public class Station {

    private Crew[] crew;
    private TechSystem[] techSystem;

    public Station(Crew[] crew, TechSystem[] techSystem) {
        this.crew = crew;
        this.techSystem = techSystem;
    }

    public Crew[] getCrew() {
        return crew;
    }

    public TechSystem[] getTechSystem() {
        return techSystem;
    }

    @Override
    public String toString() {
        return "Station{" +
                "crew=" + Arrays.toString(crew) +
                ", techSystem=" + Arrays.toString(techSystem) +
                '}';
    }

    void addCrewToStation (Crew[] crews, Crew crew) {
        int count = 0;

        for (int i = 0; i < crews.length; i++) {
            if (crews[i] != null) {
                count++;
            }
            if (count == crews.length) {
                throw new ArrayIndexOutOfBoundsException("Места для нового члена экипажа в станции нет, ошибка");
            }
        }

        for (int i = 0; i < crews.length; i++) {
            if (crews[i] == null) {
                crews[i] = crew;
                break;
            }
        }
    }

    void addSystemToStation (TechSystem[] techSystems, TechSystem techSystem) {
        int count = 0;

        for (int i = 0; i < techSystems.length; i++) {
            if (techSystems[i] != null) {
                count++;
            }
            if (count == techSystems.length) {
                throw new ArrayIndexOutOfBoundsException("Места для новой системы в станции нет, ошибка");
            }
        }

        for (int i = 0; i < techSystems.length; i++) {
            if (techSystems[i] == null) {
                techSystems[i] = techSystem;
                break;
            }
        }
    }

    Crew findByName (String name, Crew [] crews) {
        Crew crew1 = null;
        for (int i = 0; i < crews.length; i++) {
            if (crews[i].getName().equals(name)) {
                crew1 = crews[i];
            }
        }
        return crew1;
    }

    void allInfoAboutStation (Crew [] crews, TechSystem [] techSystems) {
        for (int i = 0; i < crews.length; i++) {
            crews[i].represent();
        }
        for (int i = 0; i < techSystems.length; i++) {
            techSystems[i].representAllAboutSystem();
        }
    }

    void onAllSystemsOnStation (TechSystem [] techSystems) {
        for (int i = 0; i < techSystems.length; i++) {
            techSystems[i].on();
        }
    }

    String methodForPullRequest (String name) {
        return "SECOND PUSH AND TRY TO MERGE FROM DEV TO MAIN " + name;
    }
}
