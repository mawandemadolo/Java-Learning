public class HealthInsurance implements EmployeeBenefit {
    private String planName;
    private double monthlyCost;
    private String provider;

    public HealthInsurance(String planName, double monthlyCost, String provider) {
        this.planName = planName;
        this.monthlyCost = monthlyCost;
        this.provider = provider;
    }

    @Override
    public void displayDetails() {
        System.out.println("Health Insurance Plan: " + planName);
        System.out.println("Monthly Cost: $" + monthlyCost);
        System.out.println("Provider: " + provider);
    }

    @Override
    public double calculateAnnualCost() {
        return monthlyCost * 12;
    }
}
