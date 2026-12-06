package nebulaCorp;

import java.util.Random;

public class MoveSupply extends TechSystem{

    private int fuelLevel = new Random().nextInt(0, 100);
    private int speed = new Random().nextInt(0, 99);

    public MoveSupply(String name, Status status, int energyUsage) {
        super(name, status, energyUsage);
    }

    public int getFuelLevel() {
        return fuelLevel;
    }

    @Override
    public String toString() {
        return "MoveSupply{" +
                "fuelLevel=" + fuelLevel +
                ", speed=" + speed +
                '}';
    }

    void speedUp (int finalSpeedToUp) {
        if (getFuelLevel() == 0) {
            throw new IllegalStateException("изначально нет топлива, ошибка!");
        }

        System.out.println("До повышения скорости, запас топлива: " + getFuelLevel());
        System.out.println("До повышения скорости, скорость: " + speed);
        if (finalSpeedToUp <= speed) {
            throw new IllegalStateException("Запрашиваемая вами скорость меньше или равна нынешней, ошибка! Сейчас ваша скорость: " + speed + ", а вы хотите поднять до " + finalSpeedToUp + "!");
        }
        int speedDiff = finalSpeedToUp - speed;
        int newFuelLevel;
        if (speedDiff <= 50) {
            newFuelLevel = getFuelLevel() - 10;
        } else {
            newFuelLevel = getFuelLevel() - 30;
        }
        if (newFuelLevel < 0) {
            throw new IllegalStateException("Не хватает топлива.");
        }
        System.out.println("После повышения скорости запас топлива: " + newFuelLevel);
        System.out.println("После повышения скорости, скорость: " + finalSpeedToUp);
    }
}


