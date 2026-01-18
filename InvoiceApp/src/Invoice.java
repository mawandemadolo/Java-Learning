public class Invoice {
    // Properties
    private String invoiceNumber;
    private double subtotal;
    private double taxRate;
    private int quantity;
    private double unitPrice;

    // Constructor
    public Invoice(String invoiceNumber, int quantity, double unitPrice, double taxRate) {
        this.invoiceNumber = invoiceNumber;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
        this.taxRate = taxRate;
        this.subtotal = 0.0;
    }

    // Method 1: Calculate subtotal (quantity × unit price)
    public double calculateSubtotal() {
        this.subtotal = quantity * unitPrice;
        return this.subtotal;
    }

    // Method 2: Calculate tax amount based on subtotal
    public double calculateTax() {
        double taxAmount = this.subtotal * (taxRate / 100);
        return taxAmount;
    }

    // Method 3: Calculate total amount (subtotal + tax)
    public double calculateTotal() {
        double tax = calculateTax();
        double total = this.subtotal + tax;
        return total;
    }

    // Method 4: Calculate discount if quantity exceeds threshold
    public double calculateDiscount(int discountThreshold, double discountPercent) {
        if (quantity >= discountThreshold) {
            return this.subtotal * (discountPercent / 100);
        }
        return 0.0;
    }

    // Method 5: Calculate final amount after discount
    public double calculateFinalAmount(int discountThreshold, double discountPercent) {
        calculateSubtotal();
        double discount = calculateDiscount(discountThreshold, discountPercent);
        double total = calculateTotal();
        double finalAmount = total - discount;
        return finalAmount;
    }

    // Main method to demonstrate usage
    public static void main(String[] args) {
        // Create an invoice: 10 items at $25 each, with 8% tax
        Invoice invoice = new Invoice("INV-001", 10, 25.0, 8.0);

        System.out.println("Invoice Number: " + invoice.invoiceNumber);
        System.out.println("Quantity: " + invoice.quantity);
        System.out.println("Unit Price: $" + invoice.unitPrice);
        System.out.println();

        System.out.println("Subtotal: $" + invoice.calculateSubtotal());
        System.out.println("Tax (8%): $" + invoice.calculateTax());
        System.out.println("Total: $" + invoice.calculateTotal());
        System.out.println();

        // Apply 10% discount if buying 5 or more items
        System.out.println("Discount: $" + invoice.calculateDiscount(5, 10));
        System.out.println("Final Amount: $" + invoice.calculateFinalAmount(5, 10));
    }
}