public class RegularMember extends GymMember {
    // Private attributes specific to RegularMember
    private final int attendanceLimit;
    private boolean isEligibleForUpgrade;
    private String removalReason;
    private String referralSource;
    private String plan;
    private double price;

    // Constructor
    public RegularMember(int id, String name, String location, String phone, 
                            String email, String gender, String DOB, 
                            String membershipStartDate, String referralSource) {
        // Call superclass constructor
        super(id, name, location, phone, email, gender, DOB, membershipStartDate);
        
        // Initialize specific attributes
        this.isEligibleForUpgrade = false;
        this.attendanceLimit = 30;
        this.plan = "basic";
        this.price = 6500.0;
        this.removalReason = "";
        this.referralSource = referralSource;
    }

    // Accessor methods
    public int getAttendanceLimit() { return attendanceLimit; }
    public boolean isEligibleForUpgrade() { return isEligibleForUpgrade; }
    public String getRemovalReason() { return removalReason; }
    public String getReferralSource() { return referralSource; }
    public String getPlan() { return plan; }
    public double getPrice() { return price; }

    // Implement markAttendance method
    @Override
    public void markAttendance() {
        this.attendance++;
        this.loyaltyPoints += 5;
        
        // Check if eligible for upgrade
        if (this.attendance >= attendanceLimit) {
            this.isEligibleForUpgrade = true;
        }
    }

    // Method to get plan price
    public double getPlanPrice(String selectedPlan) {
        switch (selectedPlan.toLowerCase()) {
            case "basic":
                return 6500.0;
            case "standard":
                return 12500.0;
            case "deluxe":
                return 18500.0;
            default:
                return -1; // Invalid plan
        }
    }

    // Method to upgrade plan
    public String upgradePlan(String newPlan) {
        // Check if current plan is same as new plan
        if (this.plan.equalsIgnoreCase(newPlan)) {
            return "You are already subscribed to " + newPlan + " plan.";
        }

        // Get price for new plan
        double newPrice = getPlanPrice(newPlan);

        // Validate plan
        if (newPrice == -1) {
            return "Invalid plan selected.";
        }

        // Check upgrade eligibility
        if (!isEligibleForUpgrade) {
            return "Not eligible for plan upgrade.";
        }

        // Update plan and price
        this.plan = newPlan;
        this.price = newPrice;

        return "Plan successfully upgraded to " + newPlan;
    }

    // Method to revert regular member
    public void revertRegularMember(String reason) {
        // Call parent reset method
        super.resetMember();

        // Reset specific attributes
        this.isEligibleForUpgrade = false;
        this.plan = "basic";
        this.price = 6500.0;
        this.removalReason = reason;
    }

    // Override display method to include additional details
    @Override
    public void display() {
        // Call parent display method
        super.display();

        // Display additional details
        System.out.println("Plan: " + plan);
        System.out.println("Price: " + price);
        
        if (!removalReason.isEmpty()) {
            System.out.println("Removal Reason: " + removalReason);
        }
    }
}