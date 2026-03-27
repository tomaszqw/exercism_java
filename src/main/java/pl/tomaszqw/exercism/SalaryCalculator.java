package pl.tomaszqw.exercism;

public class SalaryCalculator {
    private static final double BASE_SALARY = 1000.00;
    private static final double MAXIMUM_SALARY = 2000.00;

    private static final double FULL_RATE = 1.0;
    private static final double REDUCED_RATE = 0.85;

    public double salaryMultiplier(int daysSkipped) {
        return daysSkipped < 5 ? FULL_RATE : REDUCED_RATE;
    }

    public int bonusMultiplier(int productsSold) {
        return productsSold >= 20 ? 13 : 10;
    }

    public double bonusForProductsSold(int productsSold) {
        return productsSold * bonusMultiplier(productsSold);
    }

    public double finalSalary(int daysSkipped, int productsSold) {
        double base = BASE_SALARY * salaryMultiplier(daysSkipped);
        double bonus = bonusForProductsSold(productsSold);
        double finalSalary = base + bonus;

        return finalSalary < MAXIMUM_SALARY ? finalSalary : MAXIMUM_SALARY;
    }
}
