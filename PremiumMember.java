public class PremiumMember extends GymMember {
    // Attributes specific to PremiumMember
    private final double premiumCharge;
    private String personalTrainer;
    private boolean isFullPayment;
    private double paidAmount;
    private double discountAmount;
    private GymMember selectedMember;


    // Constructor
    public PremiumMember(int id, String name, String location, String phone, String email, String gender, String DOB, String membershipStartDate, String personalTrainer) {
        // Call superclass constructor
        super(id, name, location, phone, email, gender, DOB, membershipStartDate);
        
        // Initialize specific attributes
        this.premiumCharge = 50000.0;
        this.personalTrainer = personalTrainer;
        this.isFullPayment = false;
        this.paidAmount = 0.0;
        this.discountAmount = 0.0;
    }

    // Accessor methods
    public double getPremiumCharge() { return premiumCharge; }
    public String getPersonalTrainer() { return personalTrainer; }
    public boolean isFullPayment() { return isFullPayment; }
    public double getPaidAmount() { return paidAmount; }
    public double getDiscountAmount() { return discountAmount; }

    // Implement markAttendance method
    @Override
    public void markAttendance() {
        this.attendance++;
        this.loyaltyPoints += 10; 
    }

    // Method to pay due amount
    public String payDueAmount(double payment) {
        if (this.isFullPayment) {
            return "Full payment has already been made.";
        }

        // Calculate total paid amount
        double totalPaid = this.paidAmount + payment;

        // Check if payment exceeds premium charge
        if (totalPaid > premiumCharge) {
            return "Payment amount exceeds premium charge.";
        }

        // Update paid amount
        this.paidAmount = totalPaid;

        // Calculate remaining amount
        double remainingAmount = premiumCharge - this.paidAmount;

        // Check if full payment is made
        if (this.paidAmount == premiumCharge) {
            this.isFullPayment = true;
        }

        return String.format("Payment successful. Remaining amount: %.2f", remainingAmount);
    }

    // Method to calculate discount
    public String calculateDiscount() {
        // Only calculate discount if full payment is made
        if (this.isFullPayment) {
            this.discountAmount = premiumCharge * 0.1; 
            return String.format("Discount calculated. Amount: %.2f", this.discountAmount);
        }
        
        return "Full payment required to calculate discount.";
    }

    // Method to revert premium member
    public void revertPremiumMember() {
        // Call parent reset method
        super.resetMember();

        // Reset specific attributes
        this.personalTrainer = "";
        this.isFullPayment = false;
        this.paidAmount = 0.0;
        this.discountAmount = 0.0;
    }

    // Override display method to include additional details
    @Override
    public void display() {
        // Call parent display method
        super.display();

        // Display additional details
        System.out.println("Personal Trainer: " + personalTrainer);
        System.out.println("Paid Amount: " + paidAmount);
        System.out.println("Full Payment: " + isFullPayment);

        // Calculate and display remaining amount
        double remainingAmount = premiumCharge - paidAmount;
        System.out.println("Remaining Amount: " + remainingAmount);

        // Display discount if full payment is made
        if (isFullPayment) {
            System.out.println("Discount Amount: " + discountAmount);
        }
    }
}