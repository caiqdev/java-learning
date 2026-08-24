public class NaturalPerson extends Person{
    private Double healthExpenses;

    public NaturalPerson () { super(); }

    public NaturalPerson(String name, Double yearlyIncome, Double healthExpenses) {
        super(name, yearlyIncome);
        this.healthExpenses = healthExpenses;
    }

    public Double getHealthExpenses() {
        return healthExpenses;
    }

    public void setHealthExpenses(Double healthExpenses) {
        this.healthExpenses = healthExpenses;
    }

    @Override
    public Double getYearlyIncome() {
        return yearlyIncome;
    }

    public double paymentTax() {
        Double totalTax;
        if (yearlyIncome < 20000.00)
            totalTax = yearlyIncome * 0.15;
        else
            totalTax = yearlyIncome * 0.25;
        return totalTax - healthExpenses * 0.5;
    }
}
