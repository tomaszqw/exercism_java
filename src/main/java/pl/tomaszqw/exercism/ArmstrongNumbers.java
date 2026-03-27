package pl.tomaszqw.exercism;

public class ArmstrongNumbers {

    boolean isArmstrongNumber(int numberToCheck) {
        int originalNumber = numberToCheck;
        int sumOfPoweredDigits = 0;
        int numberOfDigits = numberOfDigits(originalNumber);

        while (numberToCheck != 0) {
            sumOfPoweredDigits += (int) Math.pow(numberToCheck % 10, numberOfDigits);
            numberToCheck = numberToCheck / 10;
        }

        return sumOfPoweredDigits == originalNumber;
    }

//    boolean isArmstrongNumber(int numberToCheck) {
//        int sumOfPoweredDigits = 0;
//        int numberOfDigits = numberOfDigits(numberToCheck);
//        int originalNumber = numberToCheck;
//
//        for (int i = numberOfDigits; i > 0; i--) {
//            sumOfPoweredDigits += (int) Math.pow(numberToCheck % 10, numberOfDigits);
//            numberToCheck = numberToCheck / 10;
//        }
//
//        return sumOfPoweredDigits == originalNumber;
//    }

    private static int numberOfDigits(int numberToCheck) {
        return String.valueOf(Math.abs(numberToCheck)).length();
    }

}
