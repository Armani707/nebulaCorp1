public class ArithmeticOperation implements Operationable {


    @Override
    public int sum(int a, int b) {
        int c = a+b;
        System.out.println(c);
        return c;
    }

    @Override
    public int divide(int a, int b) {
        if (b == 0) {
            throw new ArithmeticException("Делить на 0 нельзя");
        }
        int c = a/b;
        System.out.println(c);
        return c;
    }

    @Override
    public int multiply(int a, int b) {
        int c = a*b;
        System.out.println(c);
        return c;
    }

    @Override
    public int subtract(int a, int b) {
        int c = a-b;
        System.out.println(c);
        return c;
    }
}
