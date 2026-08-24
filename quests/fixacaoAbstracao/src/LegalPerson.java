public class LegalPerson extends Person{
    private Integer quantityEmployees;

    public LegalPerson () { super(); }

    public LegalPerson(String name, Double yearlyIncome, Integer quantityEmployees) {
        super(name, yearlyIncome);
        this.quantityEmployees = quantityEmployees;
    }

    public Integer getQuantityEmployees() {
        return quantityEmployees;
    }

    public void setQuantityEmployees(Integer quantityEmployees) {
        this.quantityEmployees = quantityEmployees;
    }

    @Override
    public double paymentTax() {
        Double totalTax;
        if (quantityEmployees > 10)
            totalTax = yearlyIncome * 0.14;
        else
            totalTax = yearlyIncome * 0.16;
        return totalTax;
    }
}
