import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class MainForZoo {

    Animal animal1 = new Animal("Croc", "crocodile", 7, 112.3, true);
    Animal animal2 = new Animal("Dogo", "dog", 3, 17, true);
    Animal animal3 = new Animal("Cati", "cat", 8, 5.88, false);
    Animal animal4 = new Animal("Cowo", "cow", 2, 312.3, true);
    Animal animal5 = new Animal("Shipi", "sheep", 15, 71, true);
    Animal animal6 = new Animal("Beari", "bear", 11, 199.3, false);
    Animal animal7 = new Animal("Frogi", "frog", 1, 0.5, false);
    Animal animal8 = new Animal("Piggi", "pig", 2, 140, true);
    Animal animal9 = new Animal("Sniki", "snake", 12, 101, false);
    Animal animal10 = new Animal("Maus", "mouse", 15, 3, true);
    Animal animal11 = new Animal("tutti", "turtle", 111, 136, true);
    Animal animal12 = new Animal("misi", "mouse", 1, 0.7, true);

    Animal[] peaceAnimals = new Animal[]{animal1, animal2};
    Animal[] warAnimals = new Animal[]{animal3, animal4, animal5};
    Animal[] idkAnimals = new Animal[]{animal6, animal7, animal8, animal9};
    Animal[] friendAnimals = new Animal[]{animal10, animal11, animal12};

    Enclosure enclosure1 = new Enclosure("Peace enclosure", 2, peaceAnimals);
    Enclosure enclosure2 = new Enclosure("War enclosure", 3, warAnimals);
    Enclosure enclosure3 = new Enclosure("I dont know enclosure", 10, idkAnimals);
    Enclosure enclosure4 = new Enclosure("Friens animals", 3, friendAnimals);

    Enclosure[] allEnclosures = new Enclosure[]{enclosure1, enclosure2, enclosure3, enclosure4};

    Zoo zoo = new Zoo("Erevan Zoo", allEnclosures);

    static MainForZoo mainForZoo = new MainForZoo();

    public static void main(String[] args) {
        //mainForZoo.allInfoAboutZoo();
        //mainForZoo.mostOldAnimal();
        //mainForZoo.mostHeavyAnimal();
        //System.out.println(mainForZoo.allCountOfAnimals());
        //mainForZoo.healthyAndNotAnimals();
        //mainForZoo.enclosureWithMostAnimals();
        //mainForZoo.enclosureWithMoreAnimalsThan80Percent();
        //System.out.println(mainForZoo.averageAgeOfAnimals());
        //mainForZoo.findAnimalBySpecies("mouse");
        //System.out.println(mainForZoo.enclosureWithMostUnhealthyAnimals());
        System.out.println(mainForZoo.enclosureWithMostAverageAge());
    }

    void allInfoAboutZoo() {
        System.out.println(zoo.getName());
        for (int i = 0; i < allEnclosures.length; i++) {
            for (int j = 0; j < allEnclosures[i].getAnimals().length; j++) {
                System.out.println(allEnclosures[i].getName() + " " + allEnclosures[i].getCapacity() + " " + allEnclosures[i].getAnimals()[j].getName() + " " + allEnclosures[i].getAnimals()[j].getAge() + " " + allEnclosures[i].getAnimals()[j].getSpecies() + " " + allEnclosures[i].getAnimals()[j].getWeight() + " " + allEnclosures[i].getAnimals()[j].isHealthy());
            }
        }
    }

    void mostOldAnimal() {
        int oldest = 0;

        for (int i = 0; i < allEnclosures.length; i++) {
            for (int j = 0; j < allEnclosures[i].getAnimals().length; j++) {
                if (allEnclosures[i].getAnimals()[j].getAge() > oldest) {
                    oldest = allEnclosures[i].getAnimals()[j].getAge();
                }
            }
        }
        for (int i = 0; i < allEnclosures.length; i++) {
            for (int j = 0; j < allEnclosures[i].getAnimals().length; j++) {
                if (allEnclosures[i].getAnimals()[j].getAge() == oldest) {
                    System.out.println(allEnclosures[i].getAnimals()[j].getName() + " " + allEnclosures[i].getAnimals()[j].getAge() + " " + allEnclosures[i].getAnimals()[j].getWeight() + " " + allEnclosures[i].getAnimals()[j].isHealthy() + " " + allEnclosures[i].getAnimals()[j].getSpecies());
                }
            }
        }
    }

    void mostHeavyAnimal() {
        double heaviest = 0;

        for (int i = 0; i < allEnclosures.length; i++) {
            for (int j = 0; j < allEnclosures[i].getAnimals().length; j++) {
                if (allEnclosures[i].getAnimals()[j].getWeight() > heaviest) {
                    heaviest = allEnclosures[i].getAnimals()[j].getWeight();
                }
            }
        }
        for (int i = 0; i < allEnclosures.length; i++) {
            for (int j = 0; j < allEnclosures[i].getAnimals().length; j++) {
                if (allEnclosures[i].getAnimals()[j].getWeight() == heaviest) {
                    System.out.println(allEnclosures[i].getAnimals()[j].getName() + " " + allEnclosures[i].getAnimals()[j].getAge() + " " + allEnclosures[i].getAnimals()[j].getWeight() + " " + allEnclosures[i].getAnimals()[j].isHealthy() + " " + allEnclosures[i].getAnimals()[j].getSpecies());
                }
            }
        }
    }

    int allCountOfAnimals () {
        int count = 0;

        for (int i = 0; i < allEnclosures.length; i++) {
            for (int j = 0; j < allEnclosures[i].getAnimals().length; j++) {
                count++;
            }
        }
        return count;
    }

    void healthyAndNotAnimals () {
        int healthy = 0;
        int notHealthy = 0;
        for (int i = 0; i < allEnclosures.length; i++) {
            for (int j = 0; j < allEnclosures[i].getAnimals().length; j++) {
                if (allEnclosures[i].getAnimals()[j].isHealthy()) {
                    healthy++;
                } else {
                    notHealthy++;
                }
            }
        }
        System.out.println("Healthy: " + healthy + "\nNot healthy: " + notHealthy);
    }


    void enclosureWithMostAnimals () {
        int cap = 0;
        for (Enclosure enclosure: allEnclosures) {
            if (enclosure.capacity > cap) {
                cap = enclosure.capacity;
            }
        }

        for (Enclosure enclosure: allEnclosures) {
            if (enclosure.capacity == cap) {
                System.out.println(enclosure.getName() + " " + enclosure.getCapacity());
            }
        }
    }

    void enclosureWithMoreAnimalsThan80Percent () {
        double percentage = 0.8;
        for (Enclosure allEnclosure : allEnclosures) {
            if (allEnclosure.getAnimals().length / allEnclosure.getCapacity() > percentage) {
                System.out.println(allEnclosure.getName() + " Enclosure with more Than 80%!");
            }
        }
    }

    double averageAgeOfAnimals () {
        int sumAge = 0;
        int countOfAnimals = 0;
        for (int i = 0; i < allEnclosures.length; i++) {
            for (int j = 0; j < allEnclosures[i].getAnimals().length; j++) {
                sumAge += allEnclosures[i].getAnimals()[j].getAge();
                countOfAnimals++;
            }
        }
        return (double) sumAge/countOfAnimals;
    }

    void findAnimalBySpecies (String species) {
        for (int i = 0; i < allEnclosures.length; i++) {
            for (int j = 0; j < allEnclosures[i].getAnimals().length; j++) {
                if (allEnclosures[i].getAnimals()[j].getSpecies().equals(species)) {
                    System.out.println(allEnclosures[i].getAnimals()[j].getName() + " " + allEnclosures[i].getAnimals()[j].getAge() + " " + allEnclosures[i].getAnimals()[j].getWeight() + " " + allEnclosures[i].getAnimals()[j].getSpecies());
                }
            }
        }
    }

    int enclosureWithMostUnhealthyAnimals () {
        int [] unhealthyAnimalsInZoo = new int[allEnclosures.length];
        int countUnhealthyInEnclosure = 0;
        for (int i = 0; i < allEnclosures.length; i++) {
            for (int j = 0; j < allEnclosures[i].getAnimals().length; j++) {
                if (!allEnclosures[i].getAnimals()[j].isHealthy()) {
                    countUnhealthyInEnclosure++;
                }
            }
            unhealthyAnimalsInZoo[i] = countUnhealthyInEnclosure;
            countUnhealthyInEnclosure = 0;
        }

        int mostUnhealthyEnclosureCountOfAnimals = 0;
        for (int count: unhealthyAnimalsInZoo) {
            if (count > mostUnhealthyEnclosureCountOfAnimals) {
                mostUnhealthyEnclosureCountOfAnimals = count;
            }
        }

        return mostUnhealthyEnclosureCountOfAnimals;
    }

    Enclosure enclosureWithMostAverageAge() {
        HashMap <Enclosure, Double> averageAges = new HashMap<>();
        double sumAgeOfEnclosure = 0;
        double avgAgeOfEnclosure;
        for (int i = 0; i < zoo.enclosures.length; i++) {
            for (int j = 0; j < zoo.enclosures[i].getAnimals().length; j++) {
                sumAgeOfEnclosure +=  zoo.enclosures[i].getAnimals()[j].getAge();
            }
            avgAgeOfEnclosure = sumAgeOfEnclosure/zoo.enclosures[i].getAnimals().length;
            averageAges.put(zoo.getEnclosures()[i], avgAgeOfEnclosure);
            sumAgeOfEnclosure = 0;
            avgAgeOfEnclosure = 0;
        }

        double mostAvgAge = 0;

        for (Map.Entry<Enclosure, Double> entry : averageAges.entrySet()) {
            if (entry.getValue() > mostAvgAge) {
                mostAvgAge = entry.getValue();
            }

        }

        Enclosure enclos = null;
        for (Map.Entry<Enclosure, Double> entry : averageAges.entrySet()) {
            if (entry.getValue() == mostAvgAge) {
                enclos = entry.getKey();
            }

        }
        return enclos;
    }
}
