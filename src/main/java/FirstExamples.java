import java.util.Scanner;

public class FirstExamples {
    public static void main(String[] args) {
        //System.out.println(findFirstNumberThatDivide7And11());
        //readFromScannerUntil100();
        //noMultiply3();
        //multiply4(4);
        //guessTheNumber(38);
        //System.out.println(withoutVowel("Come on my brothers to victory"));
        //fizzBuzz();
        //plus7();
        //geometricProgression();
        //System.out.println(readIntAndSumAllNumbersToInt());
        //mystery();
        //square(7);
        //rectangle(6,3);
        //straightTriangle();
        //invertedTriangle();
        //multiplyTable1To5();
        //findProgramNumber(33);
        calculator();
        //vowelAndConsonant();
        //System.out.println(isPalindrome1("AmMmA"));
        //System.out.println(isPalindrome2("IoOkkooi"));
    }

    static int findFirstNumberThatDivide7And11() {
        int number = 0;
        for (int i = 100; i <= 1000; i++) {
            if (i % 7 == 0 && i % 11 == 0) {
                number = i;
                break;
            }
        }
        return number;
    }

    static void readFromScannerUntil100 () {
        int sumFromScanner = 0;
        int count = 0;
        Scanner scanner = new Scanner(System.in);

            for (int i = 0; i <= 100; i++) {
                int number = scanner.nextInt();
                if (number > 0 && number < 100) {
                    sumFromScanner += number;
                    count++;
                }

                if (sumFromScanner >= 100) {
                        break;
                }
                if (number >= 100) {
                    sumFromScanner = number;
                    count++;
                    break;
                }
            }

        System.out.println("Your final sum: " + sumFromScanner + " Final count: " + count);
    }

    static void noMultiply3 () {
        int missedNumbersCount = 0;

        for (int i = 1; i <= 50; i++) {
            if (i % 3 != 0) {
                System.out.println(i);
            } else {
                missedNumbersCount++;
            }
        }
        System.out.println("Missed numbers count: " + missedNumbersCount);
    }

    static void multiply4 (int num) {
        for (int i = 1; i <= 10; i++) {
            System.out.println(i + " * " + num + " = " + i*num);
        }
    }

    static void guessTheNumber (int numberForGuessInProgram) {
        Scanner scanner = new Scanner(System.in);
        int counter = 0;
        for (int i = 0; i < 10; i++) {
            int numberFromUser = scanner.nextInt();
            if (numberFromUser > 0 && numberFromUser <= 100) {
                if (numberFromUser == numberForGuessInProgram) {
                    System.out.println("You are winner! Number was: " + numberForGuessInProgram);
                    break;
                }
                System.out.println("Wrong number!");
                counter++;
                if (counter == 10) {
                    System.out.println("Remaining attempts: 0. Try later.");
                    break;
                }
            }

        }
    }

    static String withoutVowel (String str) {
        String finalStringWithoutVowels = "";
        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) != 'a' && str.charAt(i) != 'e' && str.charAt(i) != 'i' && str.charAt(i) != 'o' && str.charAt(i) != 'u'
            && str.charAt(i) != 'A' && str.charAt(i) != 'E' && str.charAt(i) != 'I' && str.charAt(i) != 'O' && str.charAt(i) != 'U') {
                finalStringWithoutVowels += str.charAt(i);
            }
        }
        return finalStringWithoutVowels;
    }

    static void fizzBuzz () {
        for (int i = 0; i < 100; i++) {

            if (i % 7 != 0) {
                System.out.println(i);
            }
            if (i == 77) {
                break;
            }
        }
    }

    static void plus7 () {
        for (int i = 0; i < 98; i++) {
            System.out.print(i+7 + " ");
            i = i+6;
        }
    }

    static void geometricProgression () {
        System.out.print("1 ");
        for (int i = 1; i < 500; i++) {
            System.out.print( i * 2+ " ");
            i = i * 2 - 1;
        }
    }

    static int readIntAndSumAllNumbersToInt () {
        Scanner scanner = new Scanner(System.in);

        int sum = 0;
        int numberFromUser = scanner.nextInt();
        for (int i = 0; i <= numberFromUser; i++) {
            sum+=i;
        }
        return sum;
    }

    static void mystery () {
        Scanner scanner = new Scanner(System.in);
        boolean isEnd = false;

        for (int i = 0; i < 3; i++) {
            String word = scanner.nextLine();
            switch (word) {
            case "Троллейбус" -> {
                System.out.println("Правильно!");
                isEnd = true;

            }
            case "Сдаюсь" -> {
                System.out.println("Правильный ответ: троллейбус");
                isEnd = true;
            }
                default -> {
                if (i != 2) {
                    System.out.println("Подумай еще");
                } else {
                    System.out.println("Не угадал! Попыток не осталось!");
                }
                }
            }
            if(isEnd == true) {
                break;
            }
        }
    }

    static void square (int numberOfStars) {
        if (numberOfStars == 1){
            System.out.println("*");
        } else {
            for (int i = 0; i < numberOfStars; i++) {
                for (int j = 0; j < numberOfStars; j++) {
                    System.out.print("*");
                }
                System.out.println();
            }
        }
    }

    static void rectangle (int height, int width) {

        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }

    static void straightTriangle () {
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }


    static void invertedTriangle () {
        for (int i = 0; i < 5; i++) {
            for (int j = 5; j > i ; j--) {
                System.out.print("*");
            }
            System.out.println();
        }
    }

    static void multiplyTable1To5 () {
        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= 10; j++) {
                System.out.print(i*j+" ");
            }
            System.out.println();
        }
    }


    static void findProgramNumber (int programNumber) {
        Scanner scanner = new Scanner(System.in);

        for (int i = 0; i < 7; i++) {
            int userNumber = scanner.nextInt();
            if (userNumber == programNumber) {
                System.out.println("Победа!");
                break;
            }
            if (userNumber > 0 && userNumber <= 100) {
                if (userNumber > programNumber) {
                    System.out.println("Ты ввел больше.");
                } else {
                    System.out.println("Ты ввел меньше");
                }
            } else {
                System.out.println("Введите число от 0 до 100!");
            }
            if (i==6) {
                System.out.println("Попыток не осталось!");
            }
        }
    }

    //public static final Scanner scanner = new Scanner(System.in);
    public static final ArithmeticOperation arithmeticOperation = new ArithmeticOperation();
    static void calculator () {
        try {

                //String expression = scanner.nextLine();

                /*if (Support.isExit(expression)) {
                    break;
                }*/
                /*String[] expressionContent = expression.split(" ");
                int num1 = Integer.parseInt(expressionContent[0]);
                String operator = expressionContent[1];
                int num2 = Integer.parseInt(expressionContent[2]);*/

                final int num1 = RandomData.randomDataGenerator();
                final String operator = RandomData.randomOperationGenerator();
                final int num2 = RandomData.randomDataGenerator();

            System.out.printf("%d %d", num1, num2);
            System.out.println(operator);
                switch (operator) {
                    case "+" -> arithmeticOperation.sum(num1, num2);
                    case "-" -> arithmeticOperation.subtract(num1, num2);
                    case "*" -> arithmeticOperation.multiply(num1, num2);
                    case "/" -> arithmeticOperation.divide(num1, num2);
                }

        } catch (NumberFormatException ex) {
            System.out.println("Вы ввели не числовые значения!");
        }
    }



    static void vowelAndConsonant () {
        Scanner scanner = new Scanner(System.in);
        int vowelCount = 0;
        int consonantCount = 0;

        for (int i = 0; i < 100; i++) {
            String word = scanner.nextLine();
            if (word.equals("")) {
                break;
            }
            for (int j = 0; j < word.length(); j++) {
                if (word.charAt(j) == 'a' || word.charAt(j) == 'e' || word.charAt(j) == 'i' || word.charAt(j) == 'o' || word.charAt(j) == 'u'
                        || word.charAt(j) == 'A' || word.charAt(j) == 'E' || word.charAt(j) == 'I' || word.charAt(j) == 'O' || word.charAt(j) == 'U') {
                    vowelCount++;
                }
                else {
                    consonantCount++;
                }
            }
            System.out.println("Гласные буквы: " + vowelCount + " Согласные буквы: " + consonantCount);
            vowelCount=0;
            consonantCount=0;
        }
    }

    static boolean isPalindrome1 (String word) {
        String wordLowerCase = word.toLowerCase();
        StringBuilder sb = new StringBuilder(wordLowerCase).reverse();
        String reversedWord = sb.toString().toLowerCase();
        if (reversedWord.equals(wordLowerCase)) {
            return true;
        }
        return false;
    }

    static boolean isPalindrome2 (String word) {
        int count = 0;
        for (int i = 0; i < word.length(); i++) {
            if (word.toLowerCase().charAt(i) == word.toLowerCase().charAt(word.length()-i-1)) {
                count++;
                if (count == word.length()) {
                    return true;
                }
            }
        }
        return false;
    }
}
