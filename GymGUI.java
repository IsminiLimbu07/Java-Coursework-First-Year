import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import javax.swing.JTabbedPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;




public class GymGUI{

    ArrayList<GymMember> members = new ArrayList<>();
    
    JFrame frame = new JFrame();

    public GymGUI(){
        frame = new JFrame("Gym Management System");
        frame.setSize(800, 540);
        frame.setLayout(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(false);
        frame.setLocationRelativeTo(null);

        members.add(new PremiumMember(1, "John Johnson", "Greenwhich",
                "9841000001",
                "john@example.com",
                "Male", "2000-05-07", "2025-02-04", "Harry Shepeard"));
        members.add(new RegularMember(2, "Ivory Smiths", "New York", "9842000002",
                "ivory@example.com",
                "Female", "2002-10-15", "2023-01-01", "David Sprouse"));
        // members.add(new PremiumMember(3, "Krishna Sharma", "Chitwan", "9843000003",
        // "krishna.sharma@example.com",
        // "Male", "1992-03-12", "2024-06-15", "Ram Karki"));
        // members.add(new RegularMember(4, "Gita Bhandari", "Biratnagar", "9844000004",
        // "gita.bhandari@example.com",
        // "Female", "1988-07-22", "2023-09-10", "Sita Magar"));
        // members.add(new PremiumMember(5, "Bishal Raut", "Lalitpur", "9845000005",
        // "bishal.raut@example.com",
        // "Male",
        // "1995-11-30", "2025-01-20", "Rajesh Shrestha"));
        // members.add(new RegularMember(6, "Mina Tamang", "Dharan", "9846000006",
        // "mina.tamang@example.com",
        // "Female",
        // "1991-04-18", "2023-05-25", "Kamal Rai"));


        JPanel panel1 = new JPanel();
        panel1.setBackground(new Color     (249, 246, 240));
        panel1.setLayout(null);

        JLabel label1 = new JLabel("ID:");
        label1.setBounds(20, 20, 100, 30);
        panel1.add(label1);

        JTextField idTextField = new JTextField();
        idTextField.setBounds(100, 20, 200, 30);
        panel1.add(idTextField);

        JLabel label2 = new JLabel("Name:");
        label2.setBounds(20, 60, 100, 30);
        panel1.add(label2);

        JTextField nameTextField = new JTextField();
        nameTextField.setBounds(100, 60, 200, 30);
        panel1.add(nameTextField);

        JLabel label3 = new JLabel("Location:");
        label3.setBounds(20, 100, 100, 30);
        panel1.add(label3);

        JTextField locationTextField = new JTextField();
        locationTextField.setBounds(100, 100, 200, 30);
        panel1.add(locationTextField);

        JLabel label4 = new JLabel("Phone:");
        label4.setBounds(20, 140, 100, 30);
        panel1.add(label4);

        JTextField phoneTextField = new JTextField();
        phoneTextField.setBounds(100, 140, 200, 30);
        panel1.add(phoneTextField);

        JLabel label5 = new JLabel("Email:");
        label5.setBounds(20, 180, 100, 30);
        panel1.add(label5);

        JTextField emailTextField = new JTextField();
        emailTextField.setBounds(100, 180, 
        200, 30);
        panel1.add(emailTextField);

        JLabel label6 = new JLabel("Gender:");
        label6.setBounds(20, 220, 100, 30);
        panel1.add(label6);

// Create radio buttons
        JRadioButton maleRadioButton = new JRadioButton("Male"); 
        maleRadioButton.setBounds(100, 220, 80, 30);  // Set bounds for male button

        JRadioButton femaleRadioButton = new JRadioButton("Female");
        femaleRadioButton.setBounds(200, 220, 100, 30); // Set bounds for female button

// Add buttons to a ButtonGroup (no need to setBounds on ButtonGroup)
        ButtonGroup genderGrp = new ButtonGroup();
        genderGrp.add(maleRadioButton);
        genderGrp.add(femaleRadioButton);

// Add radio buttons to the panel
        panel1.add(maleRadioButton);
        panel1.add(femaleRadioButton);

        JLabel label7 = new JLabel("DOB:");
        label7.setBounds(20, 260, 100, 30);
        panel1.add(label7);

// Create Year JComboBox
        String[] years = {"2000", "2001", "2002", "2003", "2004", "2005", "2006", "2007", "2008", "2009", "2010"};
        JComboBox<String> dobYearCombo = new JComboBox<>(years);
        dobYearCombo.setBounds(100, 260, 60, 30); // Adjust position and size as needed
        panel1.add(dobYearCombo);

        // Create Month JComboBox
        String[] months = {"January", "February", "March", "April", "May", "June", "July", "August", "September", "October", "November", "December"};
        JComboBox<String> dobMnthCombo = new JComboBox<>(months);
        dobMnthCombo.setBounds(165, 260, 90, 30); // Adjust position and size as needed
        panel1.add(dobMnthCombo);

        // Create Day JComboBox
        String[] days = new String[31];
        for (int i = 0; i < 31; i++) {
            days[i] = String.valueOf(i + 1);
        }
        JComboBox<String> dobDayCombo = new JComboBox<>(days);
        dobDayCombo.setBounds(260, 260, 40, 30); // Adjust position and size as needed
        panel1.add(dobDayCombo);

        JLabel label8 = new JLabel("Membership Start Date:");
        label8.setBounds(400, 20, 200, 30);
        panel1.add(label8);

        // Create JComboBoxes for Membership Start Date
        String[] startYears = {"2020", "2021", "2022", "2023", "2024", "2025"}; // Add more years as needed
        JComboBox<String> membershipStartYearCombo = new JComboBox<>(startYears);
        membershipStartYearCombo.setBounds(570, 20, 60, 30); // Adjust position and size
        panel1.add(membershipStartYearCombo);

        String[] startMonths = {"January", "February", "March", "April", "May", "June", "July", "August", "September", "October", "November", "December"};
        JComboBox<String> membershipStartMonthCombo = new JComboBox<>(startMonths);
        membershipStartMonthCombo.setBounds(635, 20, 90, 30); // Adjust position and size
        panel1.add(membershipStartMonthCombo);

        String[] startDays = new String[31];
        for (int i = 0; i < 31; i++) {
            startDays[i] = String.valueOf(i + 1);
        }
        JComboBox<String> membershipStartDayCombo = new JComboBox<>(startDays);
        membershipStartDayCombo.setBounds(730, 20, 40, 30); // Adjust position and size
        panel1.add(membershipStartDayCombo);


        JLabel label10 = new JLabel("Removal Reason:");
        label10.setBounds(400, 60, 200, 30);
        panel1.add(label10);

        JTextField removalReasonTextField = new JTextField();
        removalReasonTextField.setBounds(570, 60, 200, 30);
        panel1.add(removalReasonTextField);

        JLabel label11 = new JLabel("Referral Source:");
        label11.setBounds(400, 100, 200, 30);
        panel1.add(label11);

        JTextField referralSourceTextField = new JTextField();
        referralSourceTextField.setBounds(570, 100, 200, 30);
        panel1.add(referralSourceTextField);

        JLabel label12 = new JLabel("Plan:");
        label12.setBounds(400, 140, 200, 30);
        panel1.add(label12);


        JLabel label13 = new JLabel("Regular Plan Price:");
        label13.setBounds(400, 180, 200, 30);
        panel1.add(label13);

        JTextField regularPlanPriceTextField = new JTextField();
        regularPlanPriceTextField.setBounds(570, 180, 200, 30);
        regularPlanPriceTextField.setEditable(false);
        panel1.add(regularPlanPriceTextField);
        
        JComboBox<String> classComboBox2 = new JComboBox<>();
        classComboBox2.setBounds(570, 140, 200, 30);
        classComboBox2.addItem("Basic");
        classComboBox2.addItem("Standard");
        classComboBox2.addItem("Deluxe");
        panel1.add(classComboBox2);

        classComboBox2.addActionListener(e -> {
            String selectedPlan = (String) classComboBox2.getSelectedItem(); // Get selected plan
            int price = 0;
        
            // Set price based on selected plan
            switch (selectedPlan) {
                case "Basic":
                    price = 6500;
                    break;
                case "Standard":
                    price = 12500;
                    break;
                case "Deluxe":
                    price = 18500;
                    break;
            }
        
            regularPlanPriceTextField.setText(String.valueOf(price)); // Set price in text field
        });
        

        JButton planBtn = new JButton("Upgrade Plan");
        planBtn.setBounds(400, 220, 140, 30);
        planBtn.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20)); // 10px top/bottom, 20px left/right
        panel1.add(planBtn);
        planBtn.setPreferredSize(new Dimension(120, 40));  // Width 120, Height 40
        planBtn.setFont(new Font("Arial", Font.BOLD, 13));
        planBtn.setForeground(Color.white);
        planBtn.setBackground(new Color(100, 124, 144)); // Light gray
        planBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    int memberId = Integer.parseInt(idTextField.getText().trim());
                    String selectedPlan = (String) classComboBox2.getSelectedItem();
        
                    boolean found = false;
                    for (GymMember member : members) {
                        if (member.getId() == memberId) {
                            found = true;
        
                            if (!(member instanceof RegularMember)) {
                                JOptionPane.showMessageDialog(frame, "Only regular members can upgrade plans.", "Invalid Member", JOptionPane.ERROR_MESSAGE);
                                return;
                            }
        
                            if (!member.getActiveStatus()) {
                                JOptionPane.showMessageDialog(frame, "Membership must be active to upgrade.", "Inactive Member", JOptionPane.WARNING_MESSAGE);
                                return;
                            }
        
                            RegularMember regular = (RegularMember) member;
                            String result = regular.upgradePlan(selectedPlan);
                            JOptionPane.showMessageDialog(frame, result, "Upgrade Result", JOptionPane.INFORMATION_MESSAGE);
                            return;
                        }
                    }
        
                    if (!found) {
                        JOptionPane.showMessageDialog(frame, "Member ID not found.", "Error", JOptionPane.ERROR_MESSAGE);
                    }
        
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(frame, "Invalid Member ID format.", "Input Error", JOptionPane.ERROR_MESSAGE);
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(frame, "An error occurred: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                    ex.printStackTrace();
                }
            }
        });
        
        

        
        JButton addRegularMemberBtn = new JButton("Add Regular Member");
        addRegularMemberBtn.setBounds(570, 220, 200, 30);
        addRegularMemberBtn.setPreferredSize(new Dimension(120, 40));  // Width 120, Height 40
        addRegularMemberBtn.setFont(new Font("Arial", Font.BOLD, 13));
        addRegularMemberBtn.setForeground(Color.white);
        addRegularMemberBtn.setBackground(new Color(100, 124, 144)); // Light gray

        panel1.add(addRegularMemberBtn);
        
        addRegularMemberBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    // Validate and parse ID
                    String idText = idTextField.getText().trim();
                    if (idText.isEmpty()||!idText.matches("\\d+")) {
                        throw new IllegalArgumentException("Member ID must be valid number.");
                    }                    
                    int id = Integer.parseInt(idText);

        
                    // Get values from text fields
                    String name = nameTextField.getText().trim();
                    if(name.isEmpty()){
                        throw new IllegalArgumentException("Name cannot be empty");
                    }
                    String location = locationTextField.getText().trim();
                    if(location.isEmpty()){
                        throw new IllegalArgumentException ("Location cannot be empty.");
                    }

                    String phone = phoneTextField.getText().trim();
                    if(!phone.matches("\\d{10}")) {
                        throw new IllegalArgumentException("Phone must be ten digits.");
                    }
                    String email = emailTextField.getText().trim();
                    if (!email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {
                        throw new IllegalArgumentException("Invalid email format.");
                    }
                    

                    // Get selected DOB from JComboBoxes
                    String year = (String) dobYearCombo.getSelectedItem();
                    String month = (String) dobMnthCombo.getSelectedItem();
                    String day = (String) dobDayCombo.getSelectedItem();
                    String DOB = year + "-" + (dobMnthCombo.getSelectedIndex() + 1) + "-" + day; // Format as YYYY-MM-DD (adjust as needed)

                    // validation
                    if (day.equals("1" )&& month.equals("Jan") && year.equals("2000")) {
                        throw new IllegalArgumentException("Please select your date of birth");
                    }

           // Get selected Membership Start Date from JComboBoxes
                    String startYear = (String) membershipStartYearCombo.getSelectedItem();
                    String startMonth = (String) membershipStartMonthCombo.getSelectedItem();
                    String startDay = (String) membershipStartDayCombo.getSelectedItem();
                    String membershipStartDate = startYear + "-" + (membershipStartMonthCombo.getSelectedIndex() + 1) + "-" + startDay; // Format as YYYY-MM-DD (adjust as needed)
                    if(startDay.equals("1") && startMonth.equals("Jan") && startYear.equals("2000")){
                        throw new IllegalArgumentException("Please select membership start date.");

                    }


                    
                    
                    String plan = (String) classComboBox2.getSelectedItem();
                    if(plan == null || plan.trim().isEmpty()){
                        throw new IllegalArgumentException("Please select the plan to add regualr member");
                    }

                    
                    // Get selected gender
                    String gender = null;
                    if (maleRadioButton.isSelected()) {
                        gender = "Male";
                    } else if (femaleRadioButton.isSelected()) {
                        gender = "Female";
                    } else {
                        JOptionPane.showMessageDialog(frame, "Please select a gender.", "Error", JOptionPane.ERROR_MESSAGE);
                        return;
                    }

                    for (GymMember member : members) {
                        if (member.getId() == id ) {
                            JOptionPane.showMessageDialog(panel1, "Member ID already exists!", "Duplicate ID", JOptionPane.ERROR_MESSAGE);
                            return;
                        }
                    }
                    
                    
                                        String referralSource = referralSourceTextField.getText().trim();
                                        if(referralSource.isEmpty()){
                                            throw new IllegalArgumentException ("Enter referralsource.");
                                        }
                    
                    
                    // Create RegularMember object and get plan price
                    RegularMember newMember = new RegularMember(id, name, location, phone, email, gender, DOB, membershipStartDate, referralSource);
                    double price = newMember.getPlanPrice(plan);
        
                    // Add new member to list
                    members.add(newMember);
        
                    JOptionPane.showMessageDialog(frame, "Regular Member Added Successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);

                    idTextField.setText("");
                    nameTextField.setText("");
                    locationTextField.setText("");
                    phoneTextField.setText("");
                    emailTextField.setText("");
                    maleRadioButton.setSelected(false);
                    femaleRadioButton.setSelected(false);
                    dobYearCombo.setSelectedIndex(0);
                    dobMnthCombo.setSelectedIndex(0);
                    dobDayCombo.setSelectedIndex(0);
                    membershipStartYearCombo.setSelectedIndex(0);
                    membershipStartMonthCombo.setSelectedIndex(0);
                    membershipStartDayCombo.setSelectedIndex(0);
                    referralSourceTextField.setText("");
                    classComboBox2.setSelectedIndex(0);
                    regularPlanPriceTextField.setText("");
        
                } catch (IllegalArgumentException ex) {
                    JOptionPane.showMessageDialog(frame, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
        



        // frame.add(panel01);

        // Premium Member
        JPanel panel2 = new JPanel();
        panel2.setBackground(new Color (229, 228, 226));
        panel2.setLayout(null);

        JLabel label14 = new JLabel("ID:");
        label14.setBounds(20, 20, 100, 30);
        panel2.add(label14);

        JTextField idPreTextField = new JTextField();
        idPreTextField.setBounds(100, 20, 200, 30);
        panel2.add(idPreTextField);

        JLabel label15 = new JLabel("Name:");
        label15.setBounds(20, 60, 100, 30);
        panel2.add(label15);

        JTextField namePreTextField = new JTextField();
        namePreTextField.setBounds(100, 60, 200, 30);
        panel2.add(namePreTextField);

        JLabel label16 = new JLabel("Location:");
        label16.setBounds(20, 100, 100, 30);
        panel2.add(label16);

        JTextField locationPreTextField = new JTextField();
        locationPreTextField.setBounds(100, 100, 200, 30);
        panel2.add(locationPreTextField);

        JLabel label17 = new JLabel("Phone:");
        label17.setBounds(20, 140, 100, 30);
        panel2.add(label17);

        JTextField phonePreTextField = new JTextField();
        phonePreTextField.setBounds(100, 140, 200, 30);
        panel2.add(phonePreTextField);

        JLabel label18 = new JLabel("Email:");
        label18.setBounds(20, 180, 100, 30);
        panel2.add(label18);

        JTextField emailPreTextField = new JTextField();
        emailPreTextField.setBounds(100, 180, 
        200, 30);
        panel2.add(emailPreTextField);
        JLabel label19 = new JLabel("Gender:");
        label19.setBounds(20, 220, 100, 30);
        panel2.add(label19);
        
        // Create Radio Buttons
        JRadioButton malePreRadioButton = new JRadioButton("Male");
        malePreRadioButton.setBounds(100, 220, 60, 30);
        panel2.add(malePreRadioButton);
        
        JRadioButton femalePreRadioButton = new JRadioButton("Female");
        femalePreRadioButton.setBounds(200, 220, 100, 30);
        panel2.add(femalePreRadioButton);
        
        // Create a ButtonGroup and add the radio buttons to it
        ButtonGroup genderGroup = new ButtonGroup();
        genderGroup.add(malePreRadioButton);
        genderGroup.add(femalePreRadioButton);
        

        JLabel label20 = new JLabel("DOB:");
        label20.setBounds(20, 260, 100, 30);
        panel2.add(label20);

// Create Year JComboBox
        String[] years2 = {"2000", "2001", "2002", "2003", "2004", "2005", "2006", "2007", "2008", "2009", "2010"};
        JComboBox<String> dobYear2Combo = new JComboBox<>(years2);
        dobYear2Combo.setBounds(100, 260, 60, 30); // Adjust position and size as needed
        panel2.add(dobYear2Combo);

        // Create Month JComboBox
        String[] months2 = {"January", "February", "March", "April", "May", "June", "July", "August", "September", "October", "November", "December"};
        JComboBox<String> dobMnth2Combo = new JComboBox<>(months2);
        dobMnth2Combo.setBounds(165, 260, 90, 30); // Adjust position and size as needed
        panel2.add(dobMnth2Combo);

        // Create Day JComboBox
        String[] days2 = new String[31];
        for (int i = 0; i < 31; i++) {
            days2[i] = String.valueOf(i + 1);
        }
        JComboBox<String> dobDay2Combo = new JComboBox<>(days2);
        dobDay2Combo.setBounds(260, 260, 40, 30); // Adjust position and size as needed
        panel2.add(dobDay2Combo);


        JLabel labe21 = new JLabel("Membership Start Date:");
        labe21.setBounds(400, 20, 200, 30);
        panel2.add(labe21);

        // Create JComboBoxes for Membership Start Date
        String[] startYears2 = {"2020", "2021", "2022", "2023", "2024", "2025"}; // Add more years as needed
        JComboBox<String> membershipStartYear2Combo = new JComboBox<>(startYears2);
        membershipStartYear2Combo.setBounds(570, 20, 60, 30); // Adjust position and size
        panel2.add(membershipStartYear2Combo);

        String[] startMonths2 = {"January", "February", "March", "April", "May", "June", "July", "August", "September", "October", "November", "December"};
        JComboBox<String> membershipStartMonth2Combo = new JComboBox<>(startMonths2);
        membershipStartMonth2Combo.setBounds(635, 20, 90, 30); // Adjust position and size
        panel2.add(membershipStartMonth2Combo);

        String[] startDays2 = new String[31];
        for (int i = 0; i < 31; i++) {
            startDays2[i] = String.valueOf(i + 1);
        }
        JComboBox<String> membershipStartDay2Combo = new JComboBox<>(startDays2);
        membershipStartDay2Combo.setBounds(730, 20, 40, 30); // Adjust position and size
        panel2.add(membershipStartDay2Combo);

        JLabel label22 = new JLabel("Paid Amount:");
        label22.setBounds(400, 60, 200, 30);
        panel2.add(label22);

        JTextField paidAmountPreTextField = new JTextField();
        paidAmountPreTextField.setBounds(570, 60, 200, 30);
        panel2.add(paidAmountPreTextField);

        JLabel label23 = new JLabel("Trainer's Name:");
        label23.setBounds(400, 100, 200, 30);
        panel2.add(label23);

        JTextField trainerPreTextField = new JTextField();
        trainerPreTextField.setBounds(570, 100, 200, 30);
        panel2.add(trainerPreTextField);


        JLabel label24 = new JLabel("Premium Plan Charge:");
        label24.setBounds(400, 140, 200, 30);
        panel2.add(label24);

        JTextField planChargePreText = new JTextField("50000");
        planChargePreText.setBounds(570, 140, 200, 30);
        planChargePreText.setEditable(false);
        panel2.add(planChargePreText);

        JLabel label26 = new JLabel("Discount Amount:");
        label26.setBounds(400, 180, 200, 30);
        panel2.add(label26);

        JTextField discountAmtPreTextField = new JTextField();
        discountAmtPreTextField.setBounds(570, 180, 200, 30);
        discountAmtPreTextField.setEditable(false);
        panel2.add(discountAmtPreTextField);

        JButton calcDiscountBtn = new JButton("Calculate Discount");
        calcDiscountBtn.setBounds(400, 220, 160, 30);
        calcDiscountBtn.setPreferredSize(new Dimension(120, 40));  // Width 120, Height 40
        calcDiscountBtn.setForeground(Color.white);
        calcDiscountBtn.setFont(new Font("Arial", Font.BOLD, 13));
        calcDiscountBtn.setBackground(new Color(100, 124, 144)); // Light gray
        JTextField discountAmountTextField = new JTextField();
        discountAmountTextField.setEditable(false);
        panel2.add(discountAmountTextField);
        panel2.add(calcDiscountBtn);
        
calcDiscountBtn.addActionListener(new ActionListener() {
    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        String idInput = idPreTextField.getText().trim();

        if (idInput.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Please enter a member ID to continue.", "Missing Input", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (members.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No members are currently registered in the system.", "No Members", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        try {
            int parsedId = Integer.parseInt(idInput);

            for (GymMember member : members) {
                if (member instanceof PremiumMember && member.getId() == parsedId) {
                    PremiumMember premiumMember = (PremiumMember) member;

                    if (premiumMember.isFullPayment()) {
                        String discountMessage = premiumMember.calculateDiscount();
                        JOptionPane.showMessageDialog(null, discountMessage, "Discount Details", JOptionPane.INFORMATION_MESSAGE);
                        JOptionPane.showMessageDialog(null, "The discount was applied successfully.", "Success", JOptionPane.INFORMATION_MESSAGE);
                        discountAmtPreTextField.setText(String.valueOf(premiumMember.getDiscountAmount()));
                    } else {
                        discountAmtPreTextField.setText("");
                        JOptionPane.showMessageDialog(null, "Full payment is required before a discount can be given.", "Discount Unavailable", JOptionPane.INFORMATION_MESSAGE);
                    }
                    return; // Exit after processing the matching member
                }
            }

            // If loop completes with no return, member wasn't found
            discountAmtPreTextField.setText("");
            JOptionPane.showMessageDialog(null, "No premium member matches the entered ID.", "Member Not Found", JOptionPane.ERROR_MESSAGE);

        } catch (NumberFormatException ex) {
            discountAmtPreTextField.setText("");
            JOptionPane.showMessageDialog(null, "Member ID must be a valid number.", "Invalid ID Format", JOptionPane.ERROR_MESSAGE);
        }
    }
});


        
        JButton btn01 = new JButton("Pay Due Amount");
        btn01.setBounds(570, 220, 200, 30);
        btn01.setPreferredSize(new Dimension(120, 40));  // Width 120, Height 40
        btn01.setForeground(Color.white);
        btn01.setFont(new Font("Arial", Font.BOLD, 13));
        btn01.setBackground(new Color(100, 124, 144)); // Light gray
        panel2.add(btn01);
        btn01.addActionListener(new ActionListener() {
    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        String idInput = idPreTextField.getText().trim();

        if (idInput.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Member ID is required to continue.", "Missing Input", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (members.isEmpty()) {
            JOptionPane.showMessageDialog(null, "The system currently has no registered members.", "No Members Found", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        try {
            int parsedId = Integer.parseInt(idInput);
            if (parsedId <= 0) {
                JOptionPane.showMessageDialog(null, "Please enter a valid positive member ID.", "Invalid Input", JOptionPane.ERROR_MESSAGE);
                return;
            }

            for (GymMember member : members) {
                if (member instanceof PremiumMember && member.getId() == parsedId) {
                    PremiumMember premiumMember = (PremiumMember) member;

                    if (!premiumMember.getActiveStatus()) {
                        JOptionPane.showMessageDialog(null, "The account is inactive. Activate the membership before making payments.", "Inactive Member", JOptionPane.ERROR_MESSAGE);
                        return;
                    }

                    String inputAmount = JOptionPane.showInputDialog(null,
                            "Please enter the payment amount:",
                            "Payment Entry", JOptionPane.PLAIN_MESSAGE);

                    if (inputAmount != null && !inputAmount.trim().isEmpty()) {
                        try {
                            double amount = Double.parseDouble(inputAmount.trim());
                            if (amount <= 0) {
                                JOptionPane.showMessageDialog(null, "Amount should be more than zero.", "Invalid Payment", JOptionPane.ERROR_MESSAGE);
                                return;
                            }
                            String result = premiumMember.payDueAmount(amount);
                            JOptionPane.showMessageDialog(null, result, "Payment Result", JOptionPane.INFORMATION_MESSAGE);
                        } catch (NumberFormatException ex) {
                            JOptionPane.showMessageDialog(null, "Enter a valid numeric amount.", "Format Error", JOptionPane.ERROR_MESSAGE);
                        }
                    } else {
                        JOptionPane.showMessageDialog(null, "Payment amount field cannot be left blank.", "Empty Input", JOptionPane.ERROR_MESSAGE);
                    }
                    return; // Exit after processing
                }
            }

            JOptionPane.showMessageDialog(null, "No matching premium member was found for the entered ID.", "Member Not Located", JOptionPane.ERROR_MESSAGE);

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(null, "Member ID must be a valid number.", "ID Format Error", JOptionPane.ERROR_MESSAGE);
        }
    }
});

    

        JButton premiumBtn = new JButton("Add Premium Member");
        premiumBtn.setBounds(500, 260, 180, 30);
        premiumBtn.setPreferredSize(new Dimension(120, 40));  // Width 120, Height 40
        premiumBtn.setForeground(Color.white);
        premiumBtn.setFont(new Font("Arial", Font.BOLD, 13));
        premiumBtn.setBackground(new Color(100, 124, 144)); // Light gray
        panel2.add(premiumBtn);
        premiumBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    // Validate and parse ID
                    String idText = idPreTextField.getText().trim();
                    if (idText.isEmpty() || !idText.matches("\\d+")) {
                        throw new IllegalArgumentException("Member ID must be a valid number.");
                    }
                    int id = Integer.parseInt(idText);
        
                    // Check for duplicate ID
                    for (GymMember member : members) {
                        if (member.getId() == id) {
                            JOptionPane.showMessageDialog(panel2, "Member ID already exists!", "Duplicate ID", JOptionPane.ERROR_MESSAGE);
                            return;
                        }
                    }
        
                    // Basic Field Validation
                    String name = namePreTextField.getText().trim();
                    if (name.isEmpty()) {
                        throw new IllegalArgumentException("Name cannot be empty.");
                    }
        
                    String location = locationPreTextField.getText().trim();
                    if (location.isEmpty()) {
                        throw new IllegalArgumentException("Location cannot be empty.");
                    }
        
                    String phone = phonePreTextField.getText().trim();
                    if (!phone.matches("\\d{10}")) {
                        throw new IllegalArgumentException("Phone must be 10 digits.");
                    }
        
                    String email = emailPreTextField.getText().trim();
                    if (!email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {
                        throw new IllegalArgumentException("Invalid email format.");
                    }
        
                    String gender = null;
                    if (malePreRadioButton.isSelected()) {
                        gender = "Male";
                    } else if (femalePreRadioButton.isSelected()) {
                        gender = "Female";
                    } else {
                        throw new IllegalArgumentException("Please select gender.");
                    }
        
                    // Date of Birth
                    String year = (String) dobYear2Combo.getSelectedItem();
                    String month = String.valueOf(dobMnth2Combo.getSelectedIndex() + 1); // Month as number
                    String day = (String) dobDay2Combo.getSelectedItem();
                    String DOB = year + "-" + month + "-" + day;
        
                    // Membership Start Date
                    String startYear = (String) membershipStartYear2Combo.getSelectedItem();
                    String startMonth = String.valueOf(membershipStartMonth2Combo.getSelectedIndex() + 1); // Month as number
                    String startDay = (String) membershipStartDay2Combo.getSelectedItem();
                    String membershipStartDate = startYear + "-" + startMonth + "-" + startDay;
        
                    // Validate Trainer
                    String trainer = trainerPreTextField.getText().trim();
                    if (trainer.isEmpty()) {
                        throw new IllegalArgumentException("Personal trainer field cannot be empty.");
                    }
        
                    // Optional fields (you may add validation if required)
                    String referralSource = planChargePreText.getText().trim();
                    String paidAmountStr = paidAmountPreTextField.getText().trim();
                    double paidAmount = 0.0;
                    if (!paidAmountStr.isEmpty()) {
                        try {
                            paidAmount = Double.parseDouble(paidAmountStr);
                        } catch (NumberFormatException ex) {
                            throw new IllegalArgumentException("Paid amount must be a number.");
                        }
                    }

                    // Create and add PremiumMember object
                    PremiumMember newPremiumMember = new PremiumMember(id, name, location, phone, email, gender, DOB, membershipStartDate,  trainer);
                    members.add(newPremiumMember);

                    // Clear all input fields after successful addition
                        idPreTextField.setText("");
                        namePreTextField.setText("");
                        locationPreTextField.setText("");
                        phonePreTextField.setText("");
                        emailPreTextField.setText("");
                        malePreRadioButton.setSelected(false);
                        femalePreRadioButton.setSelected(false);
                        dobYear2Combo.setSelectedIndex(0);
                        dobMnth2Combo.setSelectedIndex(0);
                        dobDay2Combo.setSelectedIndex(0);
                        membershipStartYear2Combo.setSelectedIndex(0);
                        membershipStartMonth2Combo.setSelectedIndex(0);
                        membershipStartDay2Combo.setSelectedIndex(0);
                        trainerPreTextField.setText("");
                        planChargePreText.setText("");
                        paidAmountPreTextField.setText("");

                        

                        System.out.println("Member added successfully.  Member ID: " + id);
                    

        
                    JOptionPane.showMessageDialog(panel2, "Premium Member Added Successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
        
                } catch (IllegalArgumentException ex) {
                    JOptionPane.showMessageDialog(panel2, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
        


        JTabbedPane tabbedPane = new JTabbedPane();
        tabbedPane.setBounds(0, 0, 800, 370);
        frame.add(tabbedPane);

        tabbedPane.addTab("Regular Members", panel1);
        tabbedPane.addTab("Premium Members", panel2);

    
        JButton btn1 = new JButton("Activate Membership");
        btn1.setBounds(20, 390, 180, 30);
        btn1.setPreferredSize(new Dimension(120, 40));  // Width 120, Height 40
        btn1.setForeground(Color.white);
        btn1.setFont(new Font("Arial", Font.BOLD, 13));
        btn1.setBackground(new Color(100, 124, 144)); // Light gray
        frame.add(btn1);
        btn1.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                // Prompt user to enter member ID
                String inputId = JOptionPane.showInputDialog(frame, "Enter Member ID to activate:");
                
                if (inputId == null || inputId.trim().isEmpty()) {
                    return; // User cancelled or entered nothing
                }
        
                try {
                    int memberId = Integer.parseInt(inputId);
                    boolean memberFound = false;
                    

                    // Search through all members
                    for (GymMember member : members) {
                        if (member.getId() == memberId) {
                            member.activateMembership();
                            memberFound = true;
                            JOptionPane.showMessageDialog(frame, 
                                "Membership activated for ID: " + memberId, 
                                "Success", 
                                JOptionPane.INFORMATION_MESSAGE);
                            break;
                        }
                    }
                    
                    if (!memberFound) {
                        JOptionPane.showMessageDialog(frame, 
                            "Member ID not found: " + memberId, 
                            "Error", 
                            JOptionPane.ERROR_MESSAGE);
                    }
                    
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(frame, 
                        "Invalid ID format. Please enter numbers only.", 
                        "Error", 
                        JOptionPane.ERROR_MESSAGE);
                }
            }
        });
        
        JButton btn2 = new JButton("Deactivate Membership");
        btn2.setBounds(220, 390, 180, 30);
        btn2.setPreferredSize(new Dimension(120, 40));  // Width 120, Height 40
        btn2.setForeground(Color.white);
        btn2.setFont(new Font("Arial", Font.BOLD, 13));
        btn2.setBackground(new Color(100, 124, 144)); // Light gray
        frame.add(btn2);
        btn2.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                // Prompt user to enter member ID
                String inputId = JOptionPane.showInputDialog(frame, "Enter Member ID to deactivate:");
                
                if (inputId == null || inputId.trim().isEmpty()) {
                    return; // User cancelled or entered nothing
                }
        
                try {
                    int memberId = Integer.parseInt(inputId);
                    boolean memberFound = false;
                    
                    // Search through all members
                    for (GymMember member : members) {
                        if (member.getId() == memberId) {
                            member.deactivateMembership();
                            memberFound = true;
                            JOptionPane.showMessageDialog(frame, 
                                "Membership deactivated for ID: " + memberId, 
                                "Success", 
                                JOptionPane.INFORMATION_MESSAGE);
                            break;
                        }
                    }
                    
                    if (!memberFound) {
                        JOptionPane.showMessageDialog(frame, 
                            "Member ID not found: " + memberId, 
                            "Error", 
                            JOptionPane.ERROR_MESSAGE);
                    }
                    
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(frame, 
                        "Invalid ID format. Please enter numbers only.", 
                        "Error", 
                        JOptionPane.ERROR_MESSAGE);
                }
            }
        });


        JButton btn3 = new JButton("Mark Attendance");
        btn3.setBounds(420, 390, 180, 30);
        btn3.setPreferredSize(new Dimension(120, 40));  // Width 120, Height 40
        btn3.setForeground(Color.white);
        btn3.setFont(new Font("Arial", Font.BOLD, 13));
        btn3.setBackground(new Color(100, 124, 144)); // Light gray
        frame.add(btn3);
        btn3.addActionListener(e -> {
            String memberId = JOptionPane.showInputDialog(frame, "Enter Member ID:");
        
            if (memberId == null || memberId.trim().isEmpty()) return;
        
            try {
                int id = Integer.parseInt(memberId.trim());
                boolean found = false;
        
                for (GymMember member : members) {
                    if (member.getId() == id) {
                        found = true;
        
                        if (!member.getActiveStatus()) {
                            JOptionPane.showMessageDialog(frame,
                                    "Member ID " + id + " is not active.",
                                    "Error",
                                    JOptionPane.ERROR_MESSAGE);
                            return;
                        }
        

                        member.markAttendance();
        

                        System.out.println("---- Attendance Info ----");
                        System.out.println("Member ID: " + member.getId());
                        System.out.println("Name: " + member.getName());
                        System.out.println("Total Attendance: " + member.getAttendance());
                        System.out.println("Loyalty Points: " + member.getLoyaltyPoints());
        
                        JOptionPane.showMessageDialog(frame,
                                "Attendance marked for Member ID: " + id,
                                "Success",
                                JOptionPane.INFORMATION_MESSAGE);
                        return;
                    }
                }
        
                if (!found) {
                    JOptionPane.showMessageDialog(frame,
                            "Member ID not found.",
                            "Error",
                            JOptionPane.ERROR_MESSAGE);
                }
        
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame,
                        "Invalid ID format.",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        });
        
        
        JButton btn4 = new JButton("Revert Regular Member");
        btn4.setBounds(20, 430, 180, 30);
        btn4.setPreferredSize(new Dimension(120, 40));  // Width 120, Height 40
        btn4.setForeground(Color.white);
        btn4.setFont(new Font("Arial", Font.BOLD, 13));
        btn4.setBackground(new Color(100, 124, 144)); // Light gray
        frame.add(btn4);
        btn4.addActionListener(new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
            String memberId = JOptionPane.showInputDialog(frame, "Enter Member ID to revert:");
            if (memberId == null || memberId.trim().isEmpty()) {
                JOptionPane.showMessageDialog(frame, 
                    "Member ID cannot be empty", 
                    "Error", 
                    JOptionPane.ERROR_MESSAGE);
                return;
            }

            try {
                int id = Integer.parseInt(memberId);
                boolean found = false;

                for (GymMember member : members) {
                    if (member.getId() == id) {
                        if (member instanceof RegularMember) {
                            String removalReason = removalReasonTextField.getText().trim();
                            if (removalReason.isEmpty()) {
                                JOptionPane.showMessageDialog(frame, 
                                    "Please enter a removal reason", 
                                    "Error", 
                                    JOptionPane.ERROR_MESSAGE);
                                return;
                            }
                            ((RegularMember) member).revertRegularMember(removalReason);
                            found = true;
                            JOptionPane.showMessageDialog(frame, 
                                "Regular Member ID: " + id + " reverted successfully", 
                                "Success", 
                                JOptionPane.INFORMATION_MESSAGE);
                        } else {
                            JOptionPane.showMessageDialog(frame, 
                                "Member ID does not belong to a Regular Member", 
                                "Error", 
                                JOptionPane.ERROR_MESSAGE);
                        }
                        break;
                    }
                }

                if (!found) {
                    JOptionPane.showMessageDialog(frame, 
                        "Member ID not found", 
                        "Error", 
                        JOptionPane.ERROR_MESSAGE);
                }

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame, 
                    "Invalid ID format. Please enter a numeric ID", 
                    "Error", 
                    JOptionPane.ERROR_MESSAGE);
            }
        }
    });

        JButton btnPremiumRevert = new JButton("Revert Premium Member");
        btnPremiumRevert.setBounds(220, 430, 185, 30);
        btnPremiumRevert.setPreferredSize(new Dimension(150, 40));
        btnPremiumRevert.setForeground(Color.WHITE);
        btnPremiumRevert.setFont(new Font("Arial", Font.BOLD, 13));
        btnPremiumRevert.setBackground(new Color(100, 124, 144));
        frame.add(btnPremiumRevert);
        btnPremiumRevert.addActionListener(new ActionListener() {
    @Override
    public void actionPerformed(ActionEvent e) {
        String memberId = JOptionPane.showInputDialog(frame, "Enter Member ID to revert:");
        if (memberId == null || memberId.trim().isEmpty()) {
            JOptionPane.showMessageDialog(frame, 
                "Member ID cannot be empty", 
                "Error", 
                JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            int id = Integer.parseInt(memberId);
            boolean found = false;

            for (GymMember member : members) {
                if (member.getId() == id) {
                    if (member instanceof PremiumMember) {
                        ((PremiumMember) member).revertPremiumMember();
                        found = true;
                        JOptionPane.showMessageDialog(frame, 
                            "Premium Member ID: " + id + " reverted successfully", 
                            "Success", 
                            JOptionPane.INFORMATION_MESSAGE);
                    } else {
                        JOptionPane.showMessageDialog(frame, 
                            "Member ID does not belong to a Premium Member", 
                            "Error", 
                            JOptionPane.ERROR_MESSAGE);
                    }
                    break;
                }
            }

            if (!found) {
                JOptionPane.showMessageDialog(frame, 
                    "Member ID not found", 
                    "Error", 
                    JOptionPane.ERROR_MESSAGE);
            }

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(frame, 
                "Invalid ID format. Please enter a numeric ID", 
                "Error", 
                JOptionPane.ERROR_MESSAGE);
        }
    }
});

        JButton btn5 = new JButton("Display Members");
        btn5.setBounds(620, 390, 150, 30);
        btn5.setPreferredSize(new Dimension(120, 40));  // Width 120, Height 40
        btn5.setForeground(Color.white);
        btn5.setFont(new Font("Arial", Font.BOLD, 13));
        btn5.setBackground(new Color(100, 124, 144)); // Light gray
        frame.add(btn5);
        // add actionlistener to display all members

        
        btn5.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                JFrame displayFrame = new JFrame("Member Information");
                displayFrame.setSize(Toolkit.getDefaultToolkit().getScreenSize());
                displayFrame.setLocationRelativeTo(null);

                // Create a main panel with GridLayout (2 columns, flexible rows)
                JPanel mainPanel = new JPanel(new GridLayout(0, 2, 10, 10));
                mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

                for (GymMember member : members) {
                    // Create a panel for each member
                    JPanel memberPanel = new JPanel();
                    memberPanel.setLayout(new BoxLayout(memberPanel, BoxLayout.Y_AXIS));
                    memberPanel.setBorder(BorderFactory.createTitledBorder("Member ID: " + member.getId()));

                    // Add existing member details
                    memberPanel.add(new JLabel("Name: " + member.getName()));
                    memberPanel.add(new JLabel("Location: " + member.getLocation()));
                    memberPanel.add(new JLabel("Phone: " + member.getPhone()));
                    memberPanel.add(new JLabel("Email: " + member.getEmail()));
                    memberPanel.add(new JLabel("Gender: " + member.getGender()));
                    memberPanel.add(new JLabel("DOB: " + member.getDOB()));
                    memberPanel.add(new JLabel("Membership Start: " + member.getMembershipStartDate()));
                    memberPanel.add(new JLabel("Attendance: " + member.getAttendance()));
                    memberPanel.add(new JLabel("Loyalty Points: " + member.getLoyaltyPoints()));
                    memberPanel.add(new JLabel("Status: " + (member.getActiveStatus() ? "Active" : "Inactive")));

                    // Add plan type
                    if (member instanceof RegularMember) {
                        memberPanel.add(new JLabel("Plan: " + ((RegularMember) member).getPlan()));
                    } else if (member instanceof PremiumMember) {
                        memberPanel.add(new JLabel("Plan: Premium"));
                    }

                    mainPanel.add(memberPanel);
                }

                JScrollPane scrollPane = new JScrollPane(mainPanel);
                displayFrame.add(scrollPane, BorderLayout.CENTER);

                displayFrame.setVisible(true);
                displayFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            }
        });

        JButton btn6 = new JButton("Save To File");
        btn6.setBounds(420, 430, 180, 30);
        btn6.setPreferredSize(new Dimension(120, 40));  // Width 120, Height 40
        btn6.setForeground(Color.white);
        btn6.setFont(new Font("Arial", Font.BOLD, 13));
        btn6.setBackground(new Color(100, 124, 144)); // Light gray
        frame.add(btn6);
        btn6.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                saveMemberDetailsToFile("MemberDetails.txt");
            }
        });

        JButton btn7 = new JButton("Read From File");
        btn7.setBounds(620, 430, 150, 30);
        btn7.setPreferredSize(new Dimension(120, 40));  // Width 120, Height 40
        btn7.setForeground(Color.white);
        btn7.setFont(new Font("Arial", Font.BOLD, 13));
        btn7.setBackground(new Color(100, 124, 144)); // Light gray
        frame.add(btn7);
        btn7.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                readMemberDetailsFromFile("MemberDetails.txt");
            }
        });
        
            
        

        JButton btn8 = new JButton("Clear Fields");
        btn8.setBounds(310, 470, 180, 30);
        btn8.setPreferredSize(new Dimension(120, 40));  // Width 120, Height 40
        btn8.setForeground(Color.white);
        btn8.setFont(new Font("Arial", Font.BOLD, 13));
        btn8.setBackground(new Color(100, 124, 144)); // Light gray
        frame.add(btn8);
        // add action listener 
        btn8.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                // Clear all text fields and combo boxes
                idTextField.setText("");
                nameTextField.setText("");
                locationTextField.setText("");
                phoneTextField.setText("");
                emailTextField.setText("");
                maleRadioButton.setSelected(false);
                femaleRadioButton.setSelected(false);
                dobYearCombo.setSelectedIndex(0);
                dobMnthCombo.setSelectedIndex(0);
                dobDayCombo.setSelectedIndex(0);
                membershipStartYearCombo.setSelectedIndex(0);
                membershipStartMonthCombo.setSelectedIndex(0);
                membershipStartDayCombo.setSelectedIndex(0);
                referralSourceTextField.setText("");
                classComboBox2.setSelectedIndex(0);
                regularPlanPriceTextField.setText("");

                idPreTextField.setText("");
                namePreTextField.setText("");
                locationPreTextField.setText("");
                phonePreTextField.setText("");
                emailPreTextField.setText("");
                malePreRadioButton.setSelected(false);
                femalePreRadioButton.setSelected(false);
                dobYear2Combo.setSelectedIndex(0);
                dobMnth2Combo.setSelectedIndex(0);
                dobDay2Combo.setSelectedIndex(0);
                membershipStartYear2Combo.setSelectedIndex(0);
                membershipStartMonth2Combo.setSelectedIndex(0);
                membershipStartDay2Combo.setSelectedIndex(0);
                paidAmountPreTextField.setText("");
                trainerPreTextField.setText("");
                planChargePreText.setText("50000"); // Reset to default value
                discountAmtPreTextField.setText("");
                discountAmountTextField.setText("");
                }
            });
            frame.setVisible(true);

    }

    public static void main(String[] args) {
        GymGUI members = new GymGUI();
    }
    
    private void saveMemberDetailsToFile(String filename) {
        try (FileWriter writer = new FileWriter(filename)) {
            // Write the header
            writer.write(String.format("%-5s %-15s %-15s %-15s %-25s %-10s %-15s %-20s %-10s %-10s %-10s %-15s %-10s %-15s %-15s %-10s%n",
                    "ID", "Name", "Location", "Phone", "Email", "Gender", "DOB", "Membership Start", "Plan", "Price",
                    "Attendance", "Loyalty Points", "Active", "Full Payment", "Discount", "Net Paid"));

            for (GymMember member : members) {
                if (member instanceof RegularMember) {
                    RegularMember regular = (RegularMember) member;
                    writer.write(String.format("%-5d %-15s %-15s %-15s %-25s %-10s %-15s %-20s %-10s %-10.2f %-10d %-15.2f %-10b %-15s %-15s %-10s%n",
                            regular.getId(), regular.getName(), regular.getLocation(), regular.getPhone(), regular.getEmail(),
                            regular.getGender(), regular.getDOB(), regular.getMembershipStartDate(), regular.getPlan(),
                            regular.getPrice(), regular.getAttendance(), regular.getLoyaltyPoints(), regular.getActiveStatus(),
                            "NA", "NA", "NA"));
                } else if (member instanceof PremiumMember) {
                    PremiumMember premium = (PremiumMember) member;
                    writer.write(String.format("%-5d %-15s %-15s %-15s %-25s %-10s %-15s %-20s %-10s %-10.2f %-10d %-15.2f %-10b %-15b %-15.2f %-10.2f%n",
                            premium.getId(), premium.getName(), premium.getLocation(), premium.getPhone(), premium.getEmail(),
                            premium.getGender(), premium.getDOB(), premium.getMembershipStartDate(), "Premium",
                            premium.getPremiumCharge(), premium.getAttendance(), premium.getLoyaltyPoints(), premium.getActiveStatus(),
                            premium.isFullPayment(), premium.getDiscountAmount(), premium.getPaidAmount()));
                }
            }
            JOptionPane.showMessageDialog(frame, "Member details saved to " + filename, "File Saved", JOptionPane.INFORMATION_MESSAGE);

        } catch (IOException e) {
            JOptionPane.showMessageDialog(frame, "Error saving to file: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }

    private void readMemberDetailsFromFile(String filename) {
    StringBuilder content = new StringBuilder();
    try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
        String line;
        while ((line = reader.readLine()) != null) {
            content.append(line).append("\n");
        }

        // Display the content in a scrollable JTextArea
        JTextArea textArea = new JTextArea(content.toString());
        textArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        textArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(textArea);
        scrollPane.setPreferredSize(new Dimension(800, 400));

        JOptionPane.showMessageDialog(frame, scrollPane, "Member Details from File", JOptionPane.INFORMATION_MESSAGE);

    } catch (IOException e) {
        JOptionPane.showMessageDialog(frame, "Error reading file: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        e.printStackTrace();
    }
}

}


