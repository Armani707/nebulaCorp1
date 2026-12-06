package nebulaCorp;

import java.util.Random;

public class LifeSupply extends TechSystem{

    private int oxygenLevel = new Random().nextInt(0, 100);
    private static final int MIN_LEVEL = 5;

    public LifeSupply(String name, Status status, int energyUsage) {
        super(name, status, energyUsage);
    }

    public int getOxygenLevel() {
        return oxygenLevel;
    }

    @Override
    public String toString() {
        return "LifeSupply{" +
                "oxygenLevel=" + oxygenLevel +
                '}';
    }

    void oxygenConsumption () {
        int wastedOxygen = new Random().nextInt(0, oxygenLevel);
        int remainder = oxygenLevel - wastedOxygen;
        System.out.println(remainder);
        if (remainder <= MIN_LEVEL) {
            throw new RuntimeException("Остаток воздуха равен: " + remainder);
        }
    }
}
