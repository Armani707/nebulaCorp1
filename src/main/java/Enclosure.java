import java.util.Arrays;

public class Enclosure {

    String name;
    int capacity;
    Animal [] animals;

    public Enclosure(String name, int capacity, Animal[] animals) {
        this.name = name;
        this.capacity = capacity;
        this.animals = animals;
    }

    public String getName() {
        return name;
    }

    public int getCapacity() {
        return capacity;
    }

    public Animal[] getAnimals() {
        return animals;
    }

    @Override
    public String toString() {
        return "Enclosure{" +
                "name='" + name + '\'' +
                ", capacity=" + capacity +
                ", animals=" + Arrays.toString(animals) +
                '}';
    }
}
