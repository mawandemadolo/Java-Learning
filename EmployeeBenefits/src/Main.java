public class Main {
    public static void main(String[] args) {
        HealthInsurance health = new HealthInsurance(
                "Premium Health", 350.00, "BlueCross");
        RetirementPlan retirement = new RetirementPlan(
                "401k Plan", 500.00, "Fidelity");

        System.out.println();
        processBenefit(health);

        System.out.println();
        processBenefit(retirement);
        
        double totalCost = health.calculateAnnualCost() + retirement.calculateAnnualCost();
        System.out.println("\nTotal Annual Benefits Cost: $" + totalCost);
    }

    public static void processBenefit(EmployeeBenefit benefit) {
        benefit.displayDetails();
        System.out.println("Annual Cost: $" + benefit.calculateAnnualCost());
    }
}