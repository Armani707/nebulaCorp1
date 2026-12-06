package nebulaCorp;

/**
 * Член экипажа
 */
public class Crew {
    private String name;
    private Rank rank;
    private Profession profession;


    void represent () {
        System.out.println(name + " " + "(" + rank + ")");
    }

    public Crew(String name, Rank rank, Profession profession) {
        this.name = name;
        this.rank = rank;
        this.profession = profession;
    }

    public String getName() {
        return name;
    }

    public Rank getRank() {
        return rank;
    }

    public Profession getProfession() {
        return profession;
    }

    @Override
    public String toString() {
        return "Crew{" +
                "name='" + name + '\'' +
                ", rank=" + rank +
                ", profession=" + profession +
                '}';
    }
}

