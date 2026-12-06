public class Animal {

    private String name;
    private String species;
    private int age;
    private double weight;
    private boolean isHealthy;

    public Animal(String name, String species, int age, double weight, boolean isHealthy) {
        this.name = name;
        this.species = species;
        this.age = age;
        this.weight = weight;
        this.isHealthy = isHealthy;
    }

    public String getName() {
        return name;
    }

    public String getSpecies() {
        return species;
    }

    public int getAge() {
        return age;
    }

    public double getWeight() {
        return weight;
    }

    public boolean isHealthy() {
        return isHealthy;
    }

    @Override
    public String toString() {
        return "Animal{" +
                "name='" + name + '\'' +
                ", species='" + species + '\'' +
                ", age=" + age +
                ", weight=" + weight +
                ", isHealthy=" + isHealthy +
                '}';
    }
}
