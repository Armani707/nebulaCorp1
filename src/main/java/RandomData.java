import java.util.Random;

public record RandomData(String description) {

    public static int randomDataGenerator () {
        return new Random().nextInt(-1000, 1000);
    }

    public static String randomOperationGenerator () {
        String [] operations = new String[] {"+", "-", "*", "/"};
        return operations[numberOfOperation(operations)];
    }

    private static int numberOfOperation (String [] operations) {
        return new Random().nextInt(0, operations.length - 1);
    }

}



/*
final class RandomData2 {
    private final String description;

    public RandomData2(String description) {
        this.description = description;
    }

    @Override
    public String toString() {
        return "RandomData2{" +
                "description='" + description + '\'' +
                '}';
    }
}*/
