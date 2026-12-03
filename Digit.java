class Digits {
    private int[] digitList;
    private int count;

    public Digits(int num) {
        digitList = new int[10];
        count = 0;

        if (num < 0) {
            num = -num;
        }

        if (num == 0) {
            digitList[0] = 0;
            count = 1;
        }

        while (num > 0) {
            int digit = num % 10;
            for (int i = count; i > 0; i--) {
                digitList[i] = digitList[i - 1];
            }
            digitList[0] = digit;
            count++;
            num /= 10;
        }
    }

    public int getDigitCount() {
        return count;
    }

    public int getDigit(int index) {
        if (index < 0 || index >= count) {
            return -1;
        }
        return digitList[index];
    }

    public boolean containsDigit(int target) {
        for (int i = 0; i < count; i++) {
            if (digitList[i] == target) {
                return true;
            }
        }
        return false;
    }

    public boolean isStrictlyIncreasing() {
        for (int i = 0; i < count - 1; i++) {
            if (digitList[i] >= digitList[i + 1]) {
                return false;
            }
        }
        return true;
    }

    public void printDigits() {
        for (int i = 0; i < count; i++) {
            System.out.print(digitList[i]);
            if (i < count - 1) {
                System.out.print(" ");
            }
        }
        System.out.println();
    }
}

public class Digit{
    public static void main(String[] args) {
        Digits d1 = new Digits(1357);
        d1.printDigits();
        System.out.println("Count: " + d1.getDigitCount());
        System.out.println("First digit: " + d1.getDigit(0));
        System.out.println("Has 5: " + d1.containsDigit(5));
        System.out.println("Strictly increasing: " + d1.isStrictlyIncreasing());

        Digits d2 = new Digits(0);
        d2.printDigits();
    }
}
