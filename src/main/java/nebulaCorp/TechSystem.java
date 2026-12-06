package nebulaCorp;

public abstract class TechSystem {

    private String name;
    private Status status;
    private int energyUsage;

    public TechSystem(String name, Status status, int energyUsage) {
        this.name = name;
        this.status = status;
        this.energyUsage = energyUsage;

        if (status == Status.ONLINE) {
            throw new IllegalArgumentException("Статус должен быть выключен");
        }
    }

    void on () {
        if (status == Status.ONLINE) {
            throw new IllegalArgumentException("Повторное включение запрещено");
        }
        status = Status.ONLINE;
    }

    void off () {
        status = Status.OFFLINE;
    }

    void representStatus () {
        System.out.println(status.name());
    }

    void representAllAboutSystem () {
        System.out.println(name + " " + status.name() + " " + energyUsage);
    }


}
