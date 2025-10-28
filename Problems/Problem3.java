class Calculator {

    int multiply(int a, int b) {
        return a * b;
    }

    int multiply(int a, int b, int c) {
        return a * b * c;
    }
}

class AdvancedCalculator extends Calculator {
    @Override
    int multiply(int a, int b) {
        return a * b;
    }
}

public class Problem3 {

    public static void main(String[] args) {
        AdvancedCalculator AdvancedC = new AdvancedCalculator();
        System.out.println(AdvancedC.multiply(4, 3));
        System.out.println(AdvancedC.multiply(3, 4, 5));
    }
}