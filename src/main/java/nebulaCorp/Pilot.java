package nebulaCorp;

public class Pilot extends Profession{
    @Override
    public void pay() {
        System.out.println("payed 20000");
    }

    @Override
    void duty() {
        System.out.println("do pilot");
    }
}
