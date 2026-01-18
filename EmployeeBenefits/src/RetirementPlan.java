public class RetirementPlan implements EmployeeBenefit {
    private String planName;
    private double monthlyContribution;
    private String fundManager;

    public RetirementPlan(String planName, double monthlyContribution, String fundManager) {
        this.planName = planName;
        this.monthlyContribution = monthlyContribution;
        this.fundManager = fundManager;
    }

    @Override
    public void displayDetails() {
        System.out.println("Retirement Plan: " + planName);
        System.out.println("Monthly Contribution: $" + monthlyContribution);
        System.out.println("Fund Manager: " + fundManager);
    }

    @Override
    public double calculateAnnualCost() {
        return monthlyContribution * 12;
    }
}

