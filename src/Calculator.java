import java.util.ArrayList;

public class Calculator {
    private ArrayList<String> calculations = new ArrayList<>();

    public float add(float firstNum, float secondNum) {
        float sum = firstNum + secondNum;
        saveHistory(firstNum + " + " + secondNum + " = " + sum);
        return sum;
    }

    public float divide(float dividend, float divisor) {
        if (divisor == 0) {
            throw new ArithmeticException("Cannot divide by 0");
        }
        float quotient = dividend / divisor;
        saveHistory(dividend + " / " + divisor + " = " + quotient);
        return quotient;
    }

    public float multiply(float firstNum, float secondNum) {
        float product = firstNum * secondNum;
        saveHistory(firstNum + " x " + secondNum + " = " + product);
        return product;
    }

    public float subtract(float minuend, float subtrahend) {
        float difference = minuend - subtrahend;
        saveHistory(minuend + " - " + subtrahend + " = " + difference);
        return difference;
    }

    public ArrayList<Integer> count(int count) {
        ArrayList<Integer> numbers = new ArrayList<>();

        for (int i = 0; i < count + 1; i++) {
            numbers.add(i);
        }
        saveHistory("Count: " + count);

        return numbers;
    }

    private void saveHistory(String calculation) {
        calculations.add(calculation);
    }

    public ArrayList<String> getHistory() {
        return calculations;
    }
}
