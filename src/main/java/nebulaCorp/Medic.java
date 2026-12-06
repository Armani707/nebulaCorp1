package nebulaCorp;

public class Medic extends Profession{

    @Override
    void duty() {
        System.out.println("do Medic");
    }


    @Override
    public void pay() {
        System.out.println("payed 30000");
    }


}
