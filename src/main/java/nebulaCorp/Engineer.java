package nebulaCorp;

public class Engineer extends Profession {


    @Override
    void duty() {
        System.out.println("do engineer");
    }


    @Override
    public void pay() {
        System.out.println("payed 10000");
    }
}
