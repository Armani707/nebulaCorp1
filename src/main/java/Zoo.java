public class Zoo {

    String name;
    Enclosure [] enclosures;

    public Zoo(String name, Enclosure[] enclosures) {
        this.name = name;
        this.enclosures = enclosures;
    }

    public String getName() {
        return name;
    }

    public Enclosure[] getEnclosures() {
        return enclosures;
    }
}
