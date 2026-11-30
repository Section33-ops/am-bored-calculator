//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.Scanner;
import java.util.ArrayList;

void main() {
    Scanner scanner = new Scanner(System.in);
    //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
    // to see how IntelliJ IDEA suggests fixing it.
    System.out.println("Hello and welcome to the best calculator!");

    while (true) {
        System.out.println("Do you want to continue? Y/N");
        String continueUsing = scanner.nextLine();

        if (continueUsing.equalsIgnoreCase("y")) {
            System.out.println("What do you want to do?");
            System.out.println("add(+) | subtract(-) | multiply(*) | divide(/) | count for me(count) | history(h)");


            String usrMathOp = scanner.nextLine();

            try {
                switch (usrMathOp.toLowerCase()) {
                    case "add", "+" -> addNums(scanner);
                    case "subtract", "-" -> subtractNums(scanner);
                    case "multiply", "*" -> multiplyNums(scanner);
                    case "divide", "/" -> divideNums(scanner);
                    case "count for me", "count" -> count(scanner);
                    case "history", "h" -> viewHistory();
                    default -> System.out.println("Invalid operation, please try again.");
                }
            } catch (ArithmeticException e) {
                System.out.println(e.getMessage());
            }
        } else {
            break;
        }
    }
}

Calculator calc = new Calculator();

float getFloat(Scanner scanner, String prompt){
    while (true) {
        System.out.println(prompt);
        try {
            return Float.parseFloat(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Please enter a number.");
        }
    }

}

int getInt(Scanner scanner, String prompt) {
    while (true) {
        System.out.println(prompt);
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Please enter a number.");
        }
    }

}

void addNums(Scanner scanner) {
    float firstNum = getFloat(scanner, "Enter first number: ");
    float secondNum = getFloat(scanner, "Enter second number: ");

    float sum = calc.add(firstNum, secondNum);

    System.out.println(firstNum + " + " + secondNum + " = " + sum);
}

void  multiplyNums(Scanner scanner) {
    float firstNum = getFloat(scanner, "Enter first number: ");
    float secondNum = getFloat(scanner, "Enter second number: ");

    float product = calc.multiply(firstNum, secondNum);

    System.out.println(firstNum + " x " + secondNum + " = " + product);
}

void divideNums(Scanner scanner) {
    float dividend = getFloat(scanner, "Enter dividend: ");
    float divisor = getFloat(scanner, "Enter divisor: ");

    float quotient = calc.divide(dividend, divisor);

    System.out.println(dividend + " / " + divisor + " = " + quotient);
}

void subtractNums(Scanner scanner) {
    float minuend = getFloat(scanner, "Enter Minuend: ");
    float subtrahend = getFloat(scanner, "Enter Subtrahend: ");

    float difference = calc.subtract(minuend, subtrahend);

    System.out.println(minuend + " - " + subtrahend + " = " + difference);
}

void count(Scanner scanner) {
    int count = getInt(scanner, "Enter number to count to: ");
    System.out.println("Counting to " + count);
    ArrayList<Integer> numbers = calc.count(count);
    for (int num:numbers) {
        System.out.println("Count: " + num);
    }
}

void viewHistory() {
    System.out.println("History:");
    ArrayList<String> calculations = calc.getHistory();
    if (calculations.isEmpty()){
        System.out.println("No calculations yet.");
    }
    for (String calc:calculations) {
        System.out.println(calc);
    }
}