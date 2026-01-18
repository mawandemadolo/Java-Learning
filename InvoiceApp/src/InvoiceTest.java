import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class InvoiceTest {

    @Test
    void calculateSubtotal() {
        System.out.println("Testing calculateSubtotal...");
        
        // Normal case
        Invoice invoice = new Invoice("INV-001", 10, 25.0, 8.0);
        double result = invoice.calculateSubtotal();
        System.out.println("Normal case: 10 * 25.0 = " + result);
        assertEquals(250.0, result, 0.01);
        
        // Zero quantity
        Invoice zeroQty = new Invoice("INV-002", 0, 25.0, 8.0);
        result = zeroQty.calculateSubtotal();
        System.out.println("Zero quantity: 0 * 25.0 = " + result);
        assertEquals(0.0, result, 0.01);
        
        // Zero price
        Invoice zeroPrice = new Invoice("INV-003", 10, 0.0, 8.0);
        result = zeroPrice.calculateSubtotal();
        System.out.println("Zero price: 10 * 0.0 = " + result);
        assertEquals(0.0, result, 0.01);
        
        // Large numbers
        Invoice large = new Invoice("INV-004", 1000, 999.99, 8.0);
        result = large.calculateSubtotal();
        System.out.println("Large numbers: 1000 * 999.99 = " + result);
        assertEquals(999990.0, result, 0.01);
        
        System.out.println("calculateSubtotal tests passed!\n");
    }

    @Test
    void calculateTax() {
        System.out.println("Testing calculateTax...");
        
        Invoice invoice = new Invoice("INV-001", 10, 25.0, 8.0);
        invoice.calculateSubtotal(); // Must calculate subtotal first
        double result = invoice.calculateTax();
        System.out.println("Normal tax: 250.0 * 8% = " + result);
        assertEquals(20.0, result, 0.01);
        
        // Zero tax rate
        Invoice zeroTax = new Invoice("INV-002", 10, 25.0, 0.0);
        zeroTax.calculateSubtotal();
        result = zeroTax.calculateTax();
        System.out.println("Zero tax rate: 250.0 * 0% = " + result);
        assertEquals(0.0, result, 0.01);
        
        // High tax rate
        Invoice highTax = new Invoice("INV-003", 10, 25.0, 25.0);
        highTax.calculateSubtotal();
        result = highTax.calculateTax();
        System.out.println("High tax rate: 250.0 * 25% = " + result);
        assertEquals(62.5, result, 0.01);
        
        System.out.println("calculateTax tests passed!\n");
    }

    @Test
    void calculateTotal() {
        System.out.println("Testing calculateTotal...");
        
        Invoice invoice = new Invoice("INV-001", 10, 25.0, 8.0);
        invoice.calculateSubtotal();
        double result = invoice.calculateTotal();
        System.out.println("Normal total: 250.0 + 20.0 = " + result);
        assertEquals(270.0, result, 0.01);
        
        // Zero tax
        Invoice zeroTax = new Invoice("INV-002", 10, 25.0, 0.0);
        zeroTax.calculateSubtotal();
        result = zeroTax.calculateTotal();
        System.out.println("Zero tax total: 250.0 + 0.0 = " + result);
        assertEquals(250.0, result, 0.01);
        
        // Zero subtotal
        Invoice zeroSubtotal = new Invoice("INV-003", 0, 25.0, 8.0);
        zeroSubtotal.calculateSubtotal();
        result = zeroSubtotal.calculateTotal();
        System.out.println("Zero subtotal: 0.0 + 0.0 = " + result);
        assertEquals(0.0, result, 0.01);
        
        System.out.println("calculateTotal tests passed!\n");
    }

    @Test
    void calculateDiscount() {
        System.out.println("Testing calculateDiscount...");
        
        Invoice invoice = new Invoice("INV-001", 10, 25.0, 8.0);
        invoice.calculateSubtotal();
        
        // Qualifies for discount
        double result = invoice.calculateDiscount(5, 10.0);
        System.out.println("Qualifies for discount: 250.0 * 10% = " + result);
        assertEquals(25.0, result, 0.01);
        
        // Doesn't qualify for discount
        Invoice smallOrder = new Invoice("INV-002", 3, 25.0, 8.0);
        smallOrder.calculateSubtotal();
        result = smallOrder.calculateDiscount(5, 10.0);
        System.out.println("Doesn't qualify: quantity 3 < threshold 5 = " + result);
        assertEquals(0.0, result, 0.01);
        
        // Exactly at threshold
        Invoice exactThreshold = new Invoice("INV-003", 5, 25.0, 8.0);
        exactThreshold.calculateSubtotal();
        result = exactThreshold.calculateDiscount(5, 10.0);
        System.out.println("Exact threshold: quantity 5 = threshold 5 = " + result);
        assertEquals(12.5, result, 0.01);
        
        // Zero discount percent
        result = invoice.calculateDiscount(5, 0.0);
        System.out.println("Zero discount percent: 250.0 * 0% = " + result);
        assertEquals(0.0, result, 0.01);
        
        System.out.println("calculateDiscount tests passed!\n");
    }

    @Test
    void calculateFinalAmount() {
        System.out.println("Testing calculateFinalAmount...");
        
        // With discount
        Invoice invoice = new Invoice("INV-001", 10, 25.0, 8.0);
        double result = invoice.calculateFinalAmount(5, 10.0);
        System.out.println("With discount: 270.0 - 25.0 = " + result);
        assertEquals(245.0, result, 0.01);
        
        // Without discount
        Invoice smallOrder = new Invoice("INV-002", 3, 25.0, 8.0);
        result = smallOrder.calculateFinalAmount(5, 10.0);
        System.out.println("Without discount: 81.0 - 0.0 = " + result);
        assertEquals(81.0, result, 0.01);
        
        // Zero everything
        Invoice zeroOrder = new Invoice("INV-003", 0, 0.0, 0.0);
        result = zeroOrder.calculateFinalAmount(5, 10.0);
        System.out.println("Zero order: 0.0 - 0.0 = " + result);
        assertEquals(0.0, result, 0.01);
        
        // Large discount
        Invoice largeDiscount = new Invoice("INV-004", 100, 10.0, 5.0);
        result = largeDiscount.calculateFinalAmount(10, 50.0);
        System.out.println("Large discount: 1050.0 - 500.0 = " + result);
        assertEquals(550.0, result, 0.01);
        
        System.out.println("calculateFinalAmount tests passed!\n");
    }

    @Test
    void main() {
        System.out.println("Testing main method execution...");
        
        // Test that main method runs without exceptions
        assertDoesNotThrow(() -> {
            Invoice.main(new String[]{});
        });
        
        System.out.println("Main method test passed!\n");
    }
}