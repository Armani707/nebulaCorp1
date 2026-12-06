import java.util.Arrays;

public class Just {

    public static void main(String[] args) {

        fibonachi(2);
    }

    static void fibonachi (int count) {
        if (count == 1) {
            System.out.println(0);
            return;
        }

        int [] fibArray = new int[count];
        fibArray[0] = 0;
        fibArray[1] = 1;

        for (int i = 2; i < count; i++) {
            fibArray[i] = fibArray[i-1] + fibArray[i-2];
        }

        System.out.println(Arrays.toString(fibArray));
    }
}
