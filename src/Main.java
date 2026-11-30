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

        if (continueUsing.equals("Y") || continueUsing.equals("y")) {
            System.out.println("What do you want to do?");
            System.out.println("add(+) | subtract(-) | multiply(*) | divide(/) | count for me(count) | history(h)");


            String usrMathOp = scanner.nextLine();

            try {
                if (usrMathOp.equalsIgnoreCase("add") || usrMathOp.equals("+")) {
                    addNums(scanner);
                } else if (usrMathOp.equalsIgnoreCase("subtract") || usrMathOp.equals("-")) {
                    subtractNums(scanner);
                } else if (usrMathOp.equalsIgnoreCase("multiply") || usrMathOp.equals("*")) {
                    multiplyNums(scanner);
                } else if (usrMathOp.equalsIgnoreCase("divide") || usrMathOp.equals("/")) {
                    divideNums(scanner);
                } else if (usrMathOp.equalsIgnoreCase("count for me") || usrMathOp.equals("count")) {
                    count(scanner);
                }else if (usrMathOp.equalsIgnoreCase("history") || usrMathOp.equals("h")) {
                    viewHistory();
                }
            } catch (NumberFormatException e) {
                System.out.println("Please enter a number.");
            } catch (ArithmeticException e) {
                System.out.println(e.getMessage());
            }

        } else {
            break;
        }
    }
}

private ArrayList<String> calculations = new ArrayList<>();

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

    float sum = sum(firstNum, secondNum);

    System.out.println(firstNum + " + " + secondNum + " = " + sum);
    saveHistory(firstNum + " + " + secondNum + " = " + sum);
}

float sum(float firstNum, float secondNum) {
    return firstNum + secondNum;
}

void  multiplyNums(Scanner scanner) {
    float firstNum = getFloat(scanner, "Enter first number: ");
    float secondNum = getFloat(scanner, "Enter second number: ");

    float product = firstNum * secondNum;

    System.out.println(firstNum + " x " + secondNum + " = " + product);
    saveHistory(firstNum + " x " + secondNum + " = " + product);
}

void divideNums(Scanner scanner) {
    float dividend = getFloat(scanner, "Enter dividend: ");
    float divisor = getFloat(scanner, "Enter divisor: ");

    if (divisor == 0) {
        throw new ArithmeticException("Cannot divide by 0");
    }

    float quotient = dividend / divisor;

    System.out.println(dividend + " / " + divisor + " = " + quotient);
    saveHistory(dividend + " / " + divisor + " = " + quotient);
}

void subtractNums(Scanner scanner) {
    float minuend = getFloat(scanner, "Enter Minuend: ");
    float subtrahend = getFloat(scanner, "Enter Subtrahend: ");

    float difference = minuend - subtrahend;

    System.out.println(minuend + " - " + subtrahend + " = " + difference);
    saveHistory(minuend + " - " + subtrahend + " = " + difference);
}

void count(Scanner scanner) {
    int count = getInt(scanner, "Enter number to count to: ");
    System.out.println("Counting to " + count + ": ");

    for (int i = 0; i < count + 1; i++) {
        System.out.println(i);
    }
    saveHistory("Count: " + count);
}

void saveHistory(String calculation) {
    calculations.add(calculation);
}

void viewHistory() {
    System.out.println("History:");
    for (String calc:calculations) {
        System.out.println(calc);
    }
}