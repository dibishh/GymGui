// Importing required packages
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.FileWriter;
import java.io.FileReader;
import java.io.IOException;

public class GymGUI implements ActionListener { 
    ArrayList<GymMember> obj = new ArrayList<GymMember>(); // List to hold members    
    
    // Core Swing Frame & Containers
    private JFrame mainFrame, readFromFileFrame;
    private JPanel homePanel, regularPanel, premiumPanel, addRegularPanel, regularBtnPanel, revertRegularPanel, upgradePlanPanel, displayRegularPanel, displayRegularAllPanel, premiumInputPanel, premiumBtnPanel, payDueAmtPanel, displayPremiumPanel;
    private JLabel companyNameRegular, companyNamePremium, upgradePlanIdLabel, selectPlanLabel, selectedPlanPriceLabel, revertRegularIdLabel, removalReasonLabel, payDueIdLabel, payDueAmtLabel, payDueAmtTitleLabel, displayPremiumTitleLabel;
    private JTextField idRTf, nameRTf, locationRTf, phoneRTf, emailRTf, referralSourceRTf, planRTypeTf, planRPriceTf, trainersNameTf, idPTf, namePTf, locationPTf, phonePTf, emailPTf, premiumPlanChargeTf, revertRegularIdTf, removalReasonTf, selectedPlanPriceTf, upgradePlanIdTf, payDueIdTf, payDueAmtTf;
    private JRadioButton maleRRadio, femaleRRadio, malePRadio, femalePRadio;
    private ButtonGroup genderRGroup, genderPGroup;
    private JComboBox<String> dobYearRComboBox, dobMonthRComboBox, dobDayRComboBox, msYearRComboBox, msMonthRComboBox, msDayRComboBox, planRComboBox, dobYearPComboBox, dobMonthPComboBox, dobDayPComboBox, msYearPComboBox, msMonthPComboBox, msDayPComboBox;
    
    private String [] yearArray = {"2000","2001","2002","2003","2004","2005","2006"};
    private String [] monthArray = {"01","02","03","04","05","06","07","08","09","10","11","12"};
    private String [] dayArray = {"01","02","03","04","05","06","07","08","09","10","11","12","13","14","15","16","17","18","19","20","21","22","23","24","25","26","27","28","29","30","31"};
    private String [] planArray = {"Basic","Standard","Deluxe"};
    
    private JButton addRegularMemberBtn, homeRBtn, saveRegularBtn, addPremiumMemberBtn, activateMembershipRBtn, deactivateMembershipRBtn, markAttendanceRBtn, upgradePlanBtn, upgradePlanConfirmBtn, revertMemberRBtn, revertConfirmRBtn, displayRBtn, displayOneRBtn, displayAllRBtn, clearRBtn, activateMembershipPBtn, deactivateMembershipPBtn, markAttendancePBtn, revertMemberPBtn, clearPBtn, displayPBtn, payDueAmtBtn, calculateDiscountBtn, goAddPremiumBtn, goAddPremium2Btn, payDueAmtConfirmBtn, saveToFileRBtn, saveToFilePBtn, readFromFileRBtn, readFromFilePBtn;
    private JTabbedPane tabbedPane;
    private Font labelFont, fieldFont, btnFont, titleFont;
    private JTextArea regularMembersInfo, premiumMembersInfo, fileReadInfo;
    private JScrollPane displayAllRSp, displayAllRSp1, displayPremiumSp;
    private FileWriter writeToFile;
    private FileReader readFile;

    public GymGUI() {
        mainFrame = new JFrame("Gym Management System");
        mainFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        mainFrame.setExtendedState(JFrame.MAXIMIZED_BOTH);
        mainFrame.setMinimumSize(new Dimension(1024, 768));

        // Updated Color Palette - Modern Deep Indigo & Emerald Slate
        Color mainBg = new Color(18, 24, 38);
        Color cardBg = new Color(28, 36, 56);
        Color inputBg = new Color(38, 48, 74);
        Color accentPrimary = new Color(99, 102, 241);   // Modern Indigo
        Color accentSuccess = new Color(16, 185, 129);  // Modern Emerald
        Color accentDanger = new Color(239, 68, 68);    // Modern Coral Red
        Color accentSecondary = new Color(51, 65, 85);  // Slate Gray

        titleFont = new Font("Segoe UI", Font.BOLD, 26);
        labelFont = new Font("Segoe UI", Font.BOLD, 14);
        fieldFont = new Font("Segoe UI", Font.PLAIN, 14);
        btnFont = new Font("Segoe UI", Font.BOLD, 14);

        // --- HOME PANEL ---
        homePanel = new JPanel(new GridBagLayout());
        homePanel.setBackground(mainBg);
        JLabel companyName1 = new JLabel("FITNESS CODE MANAGEMENT SYSTEM");
        companyName1.setFont(new Font("Segoe UI", Font.BOLD, 36));
        companyName1.setForeground(Color.WHITE);
        homePanel.add(companyName1);

        // --- REGULAR MEMBER PANEL ---
        regularPanel = new JPanel(new BorderLayout(20, 20));
        regularPanel.setBackground(mainBg);
        regularPanel.setBorder(new EmptyBorder(25, 25, 25, 25));

        JPanel regularHeaderPanel = new JPanel(new BorderLayout());
        regularHeaderPanel.setBackground(mainBg);
        companyNameRegular = new JLabel("Regular Membership Dashboard", SwingConstants.CENTER);
        companyNameRegular.setFont(titleFont);
        companyNameRegular.setForeground(Color.WHITE);
        
        homeRBtn = createStyledButton("Back to Dashboard", accentDanger);
        homeRBtn.setVisible(false);
        homeRBtn.addActionListener(this);
        
        regularHeaderPanel.add(companyNameRegular, BorderLayout.CENTER);
        regularHeaderPanel.add(homeRBtn, BorderLayout.EAST);
        regularPanel.add(regularHeaderPanel, BorderLayout.NORTH);

        // Regular Member Action Buttons (Centered, Compact Grid)
        regularBtnPanel = new JPanel(new GridBagLayout());
        regularBtnPanel.setBackground(mainBg);

        JPanel gridHolderPanel = new JPanel(new GridLayout(3, 3, 15, 15));
        gridHolderPanel.setBackground(mainBg);

        addRegularMemberBtn = createStyledButton("Add Regular Member", accentPrimary);
        activateMembershipRBtn = createStyledButton("Activate Membership", accentSecondary);
        deactivateMembershipRBtn = createStyledButton("Deactivate Membership", accentSecondary);
        markAttendanceRBtn = createStyledButton("Mark Attendance", accentSecondary);
        revertMemberRBtn = createStyledButton("Revert Member", accentSecondary);
        upgradePlanBtn = createStyledButton("Upgrade Plan", accentSecondary);
        displayRBtn = createStyledButton("Display Regular", accentSecondary);
        saveToFileRBtn = createStyledButton("Save To File", accentSecondary);
        readFromFileRBtn = createStyledButton("Read From File", accentSecondary);

        // Compact size configuration for grid buttons
        Dimension buttonSize = new Dimension(220, 50);
        addRegularMemberBtn.setPreferredSize(buttonSize);
        activateMembershipRBtn.setPreferredSize(buttonSize);
        deactivateMembershipRBtn.setPreferredSize(buttonSize);
        markAttendanceRBtn.setPreferredSize(buttonSize);
        revertMemberRBtn.setPreferredSize(buttonSize);
        upgradePlanBtn.setPreferredSize(buttonSize);
        displayRBtn.setPreferredSize(buttonSize);
        saveToFileRBtn.setPreferredSize(buttonSize);
        readFromFileRBtn.setPreferredSize(buttonSize);

        gridHolderPanel.add(addRegularMemberBtn);
        gridHolderPanel.add(activateMembershipRBtn);
        gridHolderPanel.add(deactivateMembershipRBtn);
        gridHolderPanel.add(markAttendanceRBtn);
        gridHolderPanel.add(revertMemberRBtn);
        gridHolderPanel.add(upgradePlanBtn);
        gridHolderPanel.add(displayRBtn);
        gridHolderPanel.add(saveToFileRBtn);
        gridHolderPanel.add(readFromFileRBtn);

        regularBtnPanel.add(gridHolderPanel);

        addRegularMemberBtn.addActionListener(this);
        activateMembershipRBtn.addActionListener(this);
        deactivateMembershipRBtn.addActionListener(this);
        markAttendanceRBtn.addActionListener(this);
        revertMemberRBtn.addActionListener(this);
        upgradePlanBtn.addActionListener(this);
        displayRBtn.addActionListener(this);
        saveToFileRBtn.addActionListener(this);
        readFromFileRBtn.addActionListener(this);

        regularPanel.add(regularBtnPanel, BorderLayout.CENTER);

        // --- ADD REGULAR MEMBER FORM PANEL ---
        addRegularPanel = new JPanel(new GridBagLayout());
        addRegularPanel.setBackground(cardBg);
        addRegularPanel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(accentPrimary, 1), "New Member Registration", 
            TitledBorder.LEFT, TitledBorder.TOP, labelFont, Color.WHITE));
        addRegularPanel.setVisible(false);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 15, 10, 15);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        idRTf = new JTextField(15);
        nameRTf = new JTextField(15);
        phoneRTf = new JTextField(15);
        locationRTf = new JTextField(15);
        emailRTf = new JTextField(15);
        referralSourceRTf = new JTextField(15);
        planRTypeTf = new JTextField("Basic"); planRTypeTf.setEditable(false);
        planRPriceTf = new JTextField("6500"); planRPriceTf.setEditable(false);

        maleRRadio = new JRadioButton("Male", true); maleRRadio.setBackground(cardBg); maleRRadio.setForeground(Color.WHITE);
        femaleRRadio = new JRadioButton("Female"); femaleRRadio.setBackground(cardBg); femaleRRadio.setForeground(Color.WHITE);
        genderRGroup = new ButtonGroup(); genderRGroup.add(maleRRadio); genderRGroup.add(femaleRRadio);
        JPanel genderRPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0)); 
        genderRPanel.setBackground(cardBg); genderRPanel.add(maleRRadio); genderRPanel.add(femaleRRadio);

        dobYearRComboBox = new JComboBox<>(yearArray); dobMonthRComboBox = new JComboBox<>(monthArray); dobDayRComboBox = new JComboBox<>(dayArray);
        JPanel dobRPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 0)); 
        dobRPanel.setBackground(cardBg); dobRPanel.add(dobYearRComboBox); dobRPanel.add(dobMonthRComboBox); dobRPanel.add(dobDayRComboBox);

        msYearRComboBox = new JComboBox<>(yearArray); msMonthRComboBox = new JComboBox<>(monthArray); msDayRComboBox = new JComboBox<>(dayArray);
        JPanel msRPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 0)); 
        msRPanel.setBackground(cardBg); msRPanel.add(msYearRComboBox); msRPanel.add(msMonthRComboBox); msRPanel.add(msDayRComboBox);

        saveRegularBtn = createStyledButton("Save Member", accentSuccess); saveRegularBtn.addActionListener(this);
        clearRBtn = createStyledButton("Clear Form", accentDanger); clearRBtn.addActionListener(this);

        // Column 1
        addFormField(addRegularPanel, "ID:", idRTf, gbc, 0, 0);
        addFormField(addRegularPanel, "Name:", nameRTf, gbc, 0, 1);
        addFormField(addRegularPanel, "Location:", locationRTf, gbc, 0, 2);
        addFormField(addRegularPanel, "Gender:", genderRPanel, gbc, 0, 3);
        addFormField(addRegularPanel, "Start Date:", msRPanel, gbc, 0, 4);
        addFormField(addRegularPanel, "Plan Type:", planRTypeTf, gbc, 0, 5);

        // Column 2
        addFormField(addRegularPanel, "Phone:", phoneRTf, gbc, 2, 0);
        addFormField(addRegularPanel, "Email:", emailRTf, gbc, 2, 1);
        addFormField(addRegularPanel, "DOB:", dobRPanel, gbc, 2, 2);
        addFormField(addRegularPanel, "Referral:", referralSourceRTf, gbc, 2, 3);
        addFormField(addRegularPanel, "Plan Price:", planRPriceTf, gbc, 2, 4);

        // Form Control Buttons
        gbc.gridx = 1; gbc.gridy = 6;
        addRegularPanel.add(saveRegularBtn, gbc);
        gbc.gridx = 2; gbc.gridy = 6;
        addRegularPanel.add(clearRBtn, gbc);

        regularPanel.add(addRegularPanel, BorderLayout.SOUTH);

        // Revert Panel
        revertRegularPanel = new JPanel(new GridBagLayout());
        revertRegularPanel.setBackground(cardBg);
        revertRegularPanel.setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(accentDanger, 1), "Revert Options", TitledBorder.LEFT, TitledBorder.TOP, labelFont, Color.WHITE));
        revertRegularPanel.setVisible(false);
        revertRegularIdTf = new JTextField(15);
        removalReasonTf = new JTextField(15);
        revertConfirmRBtn = createStyledButton("Confirm Revert", accentDanger); revertConfirmRBtn.addActionListener(this);

        addFormField(revertRegularPanel, "Member ID:", revertRegularIdTf, gbc, 0, 0);
        addFormField(revertRegularPanel, "Removal Reason:", removalReasonTf, gbc, 0, 1);
        gbc.gridx = 1; gbc.gridy = 2; revertRegularPanel.add(revertConfirmRBtn, gbc);
        regularPanel.add(revertRegularPanel, BorderLayout.EAST);

        // Upgrade Plan Panel
        upgradePlanPanel = new JPanel(new GridBagLayout());
        upgradePlanPanel.setBackground(cardBg);
        upgradePlanPanel.setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(accentSuccess, 1), "Plan Options", TitledBorder.LEFT, TitledBorder.TOP, labelFont, Color.WHITE));
        upgradePlanPanel.setVisible(false);
        upgradePlanIdTf = new JTextField(15);
        planRComboBox = new JComboBox<>(planArray); planRComboBox.addActionListener(this);
        selectedPlanPriceTf = new JTextField("6500"); selectedPlanPriceTf.setEditable(false);
        upgradePlanConfirmBtn = createStyledButton("Confirm Upgrade", accentSuccess); upgradePlanConfirmBtn.addActionListener(this);

        addFormField(upgradePlanPanel, "Enter ID:", upgradePlanIdTf, gbc, 0, 0);
        addFormField(upgradePlanPanel, "Select Plan:", planRComboBox, gbc, 0, 1);
        addFormField(upgradePlanPanel, "Price:", selectedPlanPriceTf, gbc, 0, 2);
        gbc.gridx = 1; gbc.gridy = 3; upgradePlanPanel.add(upgradePlanConfirmBtn, gbc);
        regularPanel.add(upgradePlanPanel, BorderLayout.WEST);

        // Display Regular Panels
        displayRegularPanel = new JPanel(new BorderLayout(15, 15));
        displayRegularPanel.setBackground(mainBg);
        displayRegularPanel.setVisible(false);

        JPanel displayTopControls = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        displayTopControls.setBackground(mainBg);
        displayOneRBtn = createStyledButton("Display From ID", accentSecondary); displayOneRBtn.addActionListener(this);
        displayAllRBtn = createStyledButton("Display All", accentSecondary); displayAllRBtn.addActionListener(this);
        displayTopControls.add(displayOneRBtn);
        displayTopControls.add(displayAllRBtn);

        displayRegularAllPanel = new JPanel(new BorderLayout());
        displayRegularAllPanel.setBackground(mainBg);
        displayRegularPanel.add(displayTopControls, BorderLayout.NORTH);
        displayRegularPanel.add(displayRegularAllPanel, BorderLayout.CENTER);
        regularPanel.add(displayRegularPanel, BorderLayout.NORTH);

        // --- PREMIUM MEMBER PANEL ---
        premiumPanel = new JPanel(new BorderLayout(20, 20));
        premiumPanel.setBackground(mainBg);
        premiumPanel.setBorder(new EmptyBorder(25, 25, 25, 25));

        companyNamePremium = new JLabel("Premium Membership Dashboard", SwingConstants.CENTER);
        companyNamePremium.setFont(titleFont);
        companyNamePremium.setForeground(Color.WHITE);
        premiumPanel.add(companyNamePremium, BorderLayout.NORTH);

        premiumInputPanel = new JPanel(new GridBagLayout());
        premiumInputPanel.setBackground(cardBg);
        premiumInputPanel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(accentPrimary, 1), "Premium Registration", 
            TitledBorder.LEFT, TitledBorder.TOP, labelFont, Color.WHITE));

        idPTf = new JTextField(15); namePTf = new JTextField(15); phonePTf = new JTextField(15);
        locationPTf = new JTextField(15); emailPTf = new JTextField(15); trainersNameTf = new JTextField(15);
        premiumPlanChargeTf = new JTextField("50000"); premiumPlanChargeTf.setEditable(false);

        malePRadio = new JRadioButton("Male", true); malePRadio.setBackground(cardBg); malePRadio.setForeground(Color.WHITE);
        femalePRadio = new JRadioButton("Female"); femalePRadio.setBackground(cardBg); femalePRadio.setForeground(Color.WHITE);
        genderPGroup = new ButtonGroup(); genderPGroup.add(malePRadio); genderPGroup.add(femalePRadio);
        JPanel genderPPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0)); 
        genderPPanel.setBackground(cardBg); genderPPanel.add(malePRadio); genderPPanel.add(femalePRadio);

        dobYearPComboBox = new JComboBox<>(yearArray); dobMonthPComboBox = new JComboBox<>(monthArray); dobDayPComboBox = new JComboBox<>(dayArray);
        JPanel dobPPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 0)); 
        dobPPanel.setBackground(cardBg); dobPPanel.add(dobYearPComboBox); dobPPanel.add(dobMonthPComboBox); dobPPanel.add(dobDayPComboBox);

        msYearPComboBox = new JComboBox<>(yearArray); msMonthPComboBox = new JComboBox<>(monthArray); msDayPComboBox = new JComboBox<>(dayArray);
        JPanel msPPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 0)); 
        msPPanel.setBackground(cardBg); msPPanel.add(msYearPComboBox); msPPanel.add(msMonthPComboBox); msPPanel.add(msDayPComboBox);

        addPremiumMemberBtn = createStyledButton("Add Premium Member", accentSuccess); addPremiumMemberBtn.addActionListener(this);
        clearPBtn = createStyledButton("Clear Form", accentDanger); clearPBtn.addActionListener(this);

        addFormField(premiumInputPanel, "ID:", idPTf, gbc, 0, 0);
        addFormField(premiumInputPanel, "Name:", namePTf, gbc, 0, 1);
        addFormField(premiumInputPanel, "Location:", locationPTf, gbc, 0, 2);
        addFormField(premiumInputPanel, "Gender:", genderPPanel, gbc, 0, 3);
        addFormField(premiumInputPanel, "Start Date:", msPPanel, gbc, 0, 4);
        addFormField(premiumInputPanel, "Charge:", premiumPlanChargeTf, gbc, 0, 5);

        addFormField(premiumInputPanel, "Phone:", phonePTf, gbc, 2, 0);
        addFormField(premiumInputPanel, "Email:", emailPTf, gbc, 2, 1);
        addFormField(premiumInputPanel, "DOB:", dobPPanel, gbc, 2, 2);
        addFormField(premiumInputPanel, "Trainer:", trainersNameTf, gbc, 2, 3);
        
        gbc.gridx = 1; gbc.gridy = 6; premiumInputPanel.add(addPremiumMemberBtn, gbc);
        gbc.gridx = 2; gbc.gridy = 6; premiumInputPanel.add(clearPBtn, gbc);

        premiumPanel.add(premiumInputPanel, BorderLayout.CENTER);

        // Premium Buttons
        premiumBtnPanel = new JPanel(new GridLayout(5, 2, 12, 12));
        premiumBtnPanel.setBackground(mainBg);

        activateMembershipPBtn = createStyledButton("Activate", accentSecondary); activateMembershipPBtn.addActionListener(this);
        deactivateMembershipPBtn = createStyledButton("Deactivate", accentSecondary); deactivateMembershipPBtn.addActionListener(this);
        markAttendancePBtn = createStyledButton("Mark Attendance", accentSecondary); markAttendancePBtn.addActionListener(this);
        revertMemberPBtn = createStyledButton("Revert Member", accentSecondary); revertMemberPBtn.addActionListener(this);
        payDueAmtBtn = createStyledButton("Pay Due Amount", accentSecondary); payDueAmtBtn.addActionListener(this);
        calculateDiscountBtn = createStyledButton("Calculate Discount", accentSecondary); calculateDiscountBtn.addActionListener(this);
        saveToFilePBtn = createStyledButton("Save To File", accentSecondary); saveToFilePBtn.addActionListener(this);
        readFromFilePBtn = createStyledButton("Read From File", accentSecondary); readFromFilePBtn.addActionListener(this);
        displayPBtn = createStyledButton("Display Premium", accentPrimary); displayPBtn.addActionListener(this);

        premiumBtnPanel.add(activateMembershipPBtn);
        premiumBtnPanel.add(deactivateMembershipPBtn);
        premiumBtnPanel.add(markAttendancePBtn);
        premiumBtnPanel.add(revertMemberPBtn);
        premiumBtnPanel.add(payDueAmtBtn);
        premiumBtnPanel.add(calculateDiscountBtn);
        premiumBtnPanel.add(saveToFilePBtn);
        premiumBtnPanel.add(readFromFilePBtn);
        premiumBtnPanel.add(displayPBtn);

        premiumPanel.add(premiumBtnPanel, BorderLayout.EAST);

        // Pay Due & Display Subpanels for Premium
        payDueAmtPanel = new JPanel(new GridBagLayout());
        payDueAmtPanel.setBackground(cardBg);
        payDueAmtPanel.setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(accentSuccess, 1), "Payment Details", TitledBorder.LEFT, TitledBorder.TOP, labelFont, Color.WHITE));
        payDueAmtPanel.setVisible(false);

        payDueIdTf = new JTextField(15);
        payDueAmtTf = new JTextField(15);
        payDueAmtConfirmBtn = createStyledButton("Pay Due", accentSuccess); payDueAmtConfirmBtn.addActionListener(this);
        goAddPremiumBtn = createStyledButton("Go To Registration", accentPrimary); goAddPremiumBtn.addActionListener(this);

        addFormField(payDueAmtPanel, "Enter ID:", payDueIdTf, gbc, 0, 0);
        addFormField(payDueAmtPanel, "Enter Amount:", payDueAmtTf, gbc, 0, 1);
        gbc.gridx = 1; gbc.gridy = 2; payDueAmtPanel.add(payDueAmtConfirmBtn, gbc);
        gbc.gridx = 1; gbc.gridy = 3; payDueAmtPanel.add(goAddPremiumBtn, gbc);

        premiumPanel.add(payDueAmtPanel, BorderLayout.WEST);

        displayPremiumPanel = new JPanel(new BorderLayout());
        displayPremiumPanel.setBackground(mainBg);
        displayPremiumPanel.setVisible(false);
        goAddPremium2Btn = createStyledButton("Go To Registration", accentPrimary); goAddPremium2Btn.addActionListener(this);
        displayPremiumPanel.add(goAddPremium2Btn, BorderLayout.NORTH);

        // --- TABBED PANE SETUP ---
        tabbedPane = new JTabbedPane();
        tabbedPane.setFont(new Font("Segoe UI", Font.BOLD, 16));
        tabbedPane.setBackground(mainBg);
        tabbedPane.setForeground(Color.WHITE);
        tabbedPane.addTab("Home", homePanel);
        tabbedPane.addTab("Regular Member", regularPanel);
        tabbedPane.addTab("Premium Member", premiumPanel);

        mainFrame.setLayout(new BorderLayout());
        mainFrame.add(tabbedPane, BorderLayout.CENTER);
        mainFrame.setVisible(true);
    }

    private JButton createStyledButton(String text, Color bg) {
        JButton btn = new JButton(text);
        btn.setFont(btnFont);
        btn.setBackground(bg);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(bg.brighter(), 1),
            BorderFactory.createEmptyBorder(10, 18, 10, 18)
        ));
        return btn;
    }

    private void addFormField(JPanel panel, String labelStr, Component comp, GridBagConstraints gbc, int x, int y) {
        gbc.gridx = x; gbc.gridy = y;
        JLabel lbl = new JLabel(labelStr);
        lbl.setFont(labelFont);
        lbl.setForeground(Color.WHITE);
        panel.add(lbl, gbc);
        gbc.gridx = x + 1;
        panel.add(comp, gbc);
    }

    // Method to handle events when buttons are pressed
    public void actionPerformed(ActionEvent ae) {
        int id;
        double paidAmount;
        String name, location, phone, email, dob, dobM, dobY, dobD, membershipStartDate, msdY, msdM, msdD, referralSource, removalReason, personalTrainer, gender;

        if (ae.getSource() == addRegularMemberBtn) {
            regularBtnPanel.setVisible(false);
            addRegularPanel.setVisible(true);
            homeRBtn.setVisible(true);
            companyNameRegular.setText("Add Regular Member");
        } 
        else if (ae.getSource() == saveRegularBtn) { // for adding a new regular member
            if (nameRTf.getText().isEmpty() || locationRTf.getText().isEmpty() || phoneRTf.getText().isEmpty() || referralSourceRTf.getText().isEmpty()) { // checking if any field is empty
                JOptionPane.showMessageDialog(regularPanel, "Fields cannot be empty", "Error", JOptionPane.WARNING_MESSAGE);
            } else {
                try {
                    id = Integer.parseInt(idRTf.getText());
                } catch (NumberFormatException err) {
                    JOptionPane.showMessageDialog(regularPanel, "ID should be a number", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                name = nameRTf.getText();
                location = locationRTf.getText();
                phone = phoneRTf.getText();
                email = emailRTf.getText();
                dobY = dobYearRComboBox.getSelectedItem().toString();
                dobM = dobMonthRComboBox.getSelectedItem().toString();
                dobD = dobDayRComboBox.getSelectedItem().toString();
                dob = dobY + "/" + dobM + "/" + dobD;
                msdY = msYearRComboBox.getSelectedItem().toString();
                msdM = msMonthRComboBox.getSelectedItem().toString();
                msdD = msDayRComboBox.getSelectedItem().toString();
                membershipStartDate = msdY + "/" + msdM + "/" + msdD;
                referralSource = referralSourceRTf.getText();
                gender = maleRRadio.isSelected() ? "Male" : "Female";

                if (obj.isEmpty()) {
                    obj.add(new RegularMember(id, name, location, phone, email, gender, dob, membershipStartDate, referralSource));
                    JOptionPane.showMessageDialog(regularPanel, "Regular Member added successfully", "Success", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    for (GymMember member : obj) {
                        if (member.getId() == id) {
                            JOptionPane.showMessageDialog(regularPanel, "This Id already exists", "Alert", JOptionPane.ERROR_MESSAGE);
                            return;
                        }
                    }
                    obj.add(new RegularMember(id, name, location, phone, email, gender, dob, membershipStartDate, referralSource));
                    JOptionPane.showMessageDialog(regularPanel, "Regular Member added successfully", "Success", JOptionPane.INFORMATION_MESSAGE);
                }
            }
        } 
        else if (ae.getSource() == displayRBtn) {
            regularMembersInfo = new JTextArea();
            regularMembersInfo.setEditable(false);
            regularMembersInfo.setFont(labelFont);
            boolean hasRegularMember = false;
            for (GymMember member : obj) {
                if (member instanceof RegularMember) {
                    hasRegularMember = true;
                    RegularMember regularMember = (RegularMember) member;
                    regularMembersInfo.append("ID:                      " + regularMember.getId() + "\n");
                    regularMembersInfo.append("Full Name:         " + regularMember.getName() + "\n");
                    regularMembersInfo.append("Date Of Birth:    " + regularMember.getDOB() + "\n");
                    regularMembersInfo.append("Gender:              " + regularMember.getGender() + "\n");
                    regularMembersInfo.append("Location:            " + regularMember.getLocation() + "\n");
                    regularMembersInfo.append("Phone:                " + regularMember.getPhone() + "\n");
                    regularMembersInfo.append("Membership Start Date: " + regularMember.getMembershipStartDate() + "\n");
                    regularMembersInfo.append("Eligible For Upgrade:   " + regularMember.getIsEligibleForUpgrade() + "\n");
                    regularMembersInfo.append("Referral Source:        " + regularMember.getReferralSource() + "\n");
                    regularMembersInfo.append("Plan:                    " + regularMember.getPlan() + "\n");
                    regularMembersInfo.append("Price:                    " + regularMember.getPrice() + "\n");
                    regularMembersInfo.append("Attendance:                    " + regularMember.getAttendance() + "\n");
                    regularMembersInfo.append("LoyaltyPoints:                 " + regularMember.getLoyaltyPoints() + "\n");
                    if (!regularMember.getRemovalReason().equals("")) {
                        regularMembersInfo.append("Removal Reason:                    " + regularMember.getRemovalReason() + "\n");
                    }
                    regularMembersInfo.append("-------------------------------------------\n");
                    regularMember.display();
                }
            }
            if (obj.isEmpty() || !hasRegularMember) {
                JOptionPane.showMessageDialog(regularPanel, "No Record Found", "Error", JOptionPane.INFORMATION_MESSAGE);
                return;
            }
            regularBtnPanel.setVisible(false);
            displayRegularPanel.setVisible(true);
            homeRBtn.setVisible(true);
            displayRegularAllPanel.setVisible(true);
            if (displayAllRSp != null) {
                displayRegularAllPanel.remove(displayAllRSp);
            }
            displayAllRSp = new JScrollPane(regularMembersInfo);
            displayRegularAllPanel.add(displayAllRSp, BorderLayout.CENTER);
        } 
        else if (ae.getSource() == displayOneRBtn) {
            if (regularMembersInfo == null) {
                regularMembersInfo = new JTextArea();
                regularMembersInfo.setEditable(false);
                regularMembersInfo.setFont(labelFont);
            }
            regularMembersInfo.setText("");
            int idInput;
            String input = JOptionPane.showInputDialog(regularPanel, "Enter ID : ", "Activate Membership", JOptionPane.QUESTION_MESSAGE);
            try {
                idInput = Integer.parseInt(input);
                boolean memberFound = false;
                for (GymMember member : obj) {
                    if (member instanceof RegularMember && member.getId() == idInput) {
                        memberFound = true;
                        RegularMember regularMember = (RegularMember) member;
                        regularMembersInfo.append("ID:                      " + regularMember.getId() + "\n");
                        regularMembersInfo.append("Full Name:         " + regularMember.getName() + "\n");
                        regularMembersInfo.append("Date Of Birth:    " + regularMember.getDOB() + "\n");
                        regularMembersInfo.append("Gender:              " + regularMember.getGender() + "\n");
                        regularMembersInfo.append("Location:            " + regularMember.getLocation() + "\n");
                        regularMembersInfo.append("Phone:                " + regularMember.getPhone() + "\n");
                        regularMembersInfo.append("Email:                    " + regularMember.getEmail() + "\n");
                        regularMembersInfo.append("Membership Start Date: " + regularMember.getMembershipStartDate() + "\n");
                        regularMembersInfo.append("Eligible For Upgrade:   " + regularMember.getIsEligibleForUpgrade() + "\n");
                        regularMembersInfo.append("Referral Source:        " + regularMember.getReferralSource() + "\n");
                        regularMembersInfo.append("Plan:                    " + regularMember.getPlan() + "\n");
                        regularMembersInfo.append("Price:                    " + regularMember.getPrice() + "\n");
                        regularMembersInfo.append("Attendance:                    " + regularMember.getAttendance() + "\n");
                        regularMembersInfo.append("LoyaltyPoints:                 " + regularMember.getLoyaltyPoints() + "\n");
                        if (!regularMember.getRemovalReason().equals("")) {
                            regularMembersInfo.append("Removal Reason:                    " + regularMember.getRemovalReason() + "\n");
                        }
                        regularMembersInfo.append("-------------------------------------------\n");
                        regularMember.display();
                    }
                }
                if (!memberFound) {
                    JOptionPane.showMessageDialog(regularPanel, "The member doesn't exist", "ID not Found", JOptionPane.ERROR_MESSAGE);
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(regularPanel, "Enter a Valid ID Number", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            if (displayAllRSp1 != null) {
                displayRegularAllPanel.remove(displayAllRSp1);
            }
            displayAllRSp1 = new JScrollPane(regularMembersInfo);
            displayRegularAllPanel.add(displayAllRSp1, BorderLayout.CENTER);
        } 
        else if (ae.getSource() == displayAllRBtn) {
            if (regularMembersInfo == null) {
                regularMembersInfo = new JTextArea();
                regularMembersInfo.setEditable(false);
                regularMembersInfo.setFont(labelFont);
            }
            regularMembersInfo.setText("");
            if (obj.isEmpty()) {
                JOptionPane.showMessageDialog(regularPanel, "No Record Found", "Error", JOptionPane.INFORMATION_MESSAGE);
                return;
            }
            for (GymMember member : obj) {
                if (member instanceof RegularMember) {
                    RegularMember regularMember = (RegularMember) member;
                    regularMembersInfo.append("ID:                      " + regularMember.getId() + "\n");
                    regularMembersInfo.append("Full Name:         " + regularMember.getName() + "\n");
                    regularMembersInfo.append("Date Of Birth:    " + regularMember.getDOB() + "\n");
                    regularMembersInfo.append("Gender:              " + regularMember.getGender() + "\n");
                    regularMembersInfo.append("Location:            " + regularMember.getLocation() + "\n");
                    regularMembersInfo.append("Phone:                " + regularMember.getPhone() + "\n");
                    regularMembersInfo.append("Email:                    " + regularMember.getEmail() + "\n");
                    regularMembersInfo.append("Membership Start Date: " + regularMember.getMembershipStartDate() + "\n");
                    regularMembersInfo.append("Eligible For Upgrade:   " + regularMember.getIsEligibleForUpgrade() + "\n");
                    regularMembersInfo.append("Referral Source:        " + regularMember.getReferralSource() + "\n");
                    regularMembersInfo.append("Plan:                    " + regularMember.getPlan() + "\n");
                    regularMembersInfo.append("Price:                    " + regularMember.getPrice() + "\n");
                    regularMembersInfo.append("Attendance:                    " + regularMember.getAttendance() + "\n");
                    regularMembersInfo.append("LoyaltyPoints:                 " + regularMember.getLoyaltyPoints() + "\n");
                    if (!regularMember.getRemovalReason().equals("")) {
                        regularMembersInfo.append("Removal Reason:               " + regularMember.getRemovalReason() + "\n");
                    }
                    regularMembersInfo.append("-------------------------------------------\n");
                    regularMember.display();
                }
            }
            if (displayAllRSp != null) {
                displayRegularAllPanel.remove(displayAllRSp);
            }
            displayAllRSp = new JScrollPane(regularMembersInfo);
            displayRegularAllPanel.add(displayAllRSp, BorderLayout.CENTER);
        } 
        else if (ae.getSource() == activateMembershipRBtn) {
            int idInput;
            while (true) {
                String input = JOptionPane.showInputDialog(regularPanel, "Enter ID : ", "Activate Membership", JOptionPane.QUESTION_MESSAGE);
                if (input == null) break;
                try {
                    idInput = Integer.parseInt(input);
                    boolean memberFound = false;
                    for (GymMember member : obj) {
                        if (member instanceof RegularMember && member.getId() == idInput) {
                            memberFound = true;
                            if (!member.getActiveStatus()) {
                                member.activateMembership();
                                JOptionPane.showMessageDialog(regularPanel, "Membership Activated Successfully", "Activated", JOptionPane.INFORMATION_MESSAGE);
                            } else {
                                JOptionPane.showMessageDialog(regularPanel, "Membership is already Activated", "Already Activated", JOptionPane.INFORMATION_MESSAGE);
                            }
                        }
                    }
                    if (!memberFound) {
                        JOptionPane.showMessageDialog(regularPanel, "The member doesn't exist", "ID not Found", JOptionPane.ERROR_MESSAGE);
                    }
                    break;
                } catch (NumberFormatException e) {
                    JOptionPane.showMessageDialog(regularPanel, "Enter a Valid ID Number", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
            }
        } 
        else if (ae.getSource() == deactivateMembershipRBtn) {
            int idInput;
            while (true) {
                String input = JOptionPane.showInputDialog(regularPanel, "Enter ID : ", "Deactivate Membership", JOptionPane.QUESTION_MESSAGE);
                if (input == null) break;
                try {
                    idInput = Integer.parseInt(input);
                    boolean memberFound = false;
                    for (GymMember member : obj) {
                        if (member instanceof RegularMember && member.getId() == idInput) {
                            memberFound = true;
                            if (member.getActiveStatus()) {
                                member.deactivateMembership();
                                JOptionPane.showMessageDialog(regularPanel, "Membership Deactivated Successfully", "Activated", JOptionPane.INFORMATION_MESSAGE);
                            } else {
                                JOptionPane.showMessageDialog(regularPanel, "Membership is already Deactivated", "Already Deactivated", JOptionPane.INFORMATION_MESSAGE);
                            }
                        }
                    }
                    if (!memberFound) {
                        JOptionPane.showMessageDialog(regularPanel, "The member doesn't exist", "ID not Found", JOptionPane.ERROR_MESSAGE);
                    }
                    break;
                } catch (NumberFormatException e) {
                    JOptionPane.showMessageDialog(regularPanel, "Enter a Valid ID Number", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
            }
        } 
        else if (ae.getSource() == revertMemberRBtn) {
            regularBtnPanel.setVisible(false);
            revertRegularPanel.setVisible(true);
            homeRBtn.setVisible(true);
            companyNameRegular.setText("Revert Member");
        } 
        else if (ae.getSource() == revertConfirmRBtn) {
            if (revertRegularIdTf.getText().isEmpty() && removalReasonTf.getText().isEmpty()) {
                JOptionPane.showMessageDialog(regularPanel, "Please Enter The ID and Removal Reason", "Fields Empty", JOptionPane.ERROR_MESSAGE);
                return;
            }
            if (revertRegularIdTf.getText().isEmpty()) {
                JOptionPane.showMessageDialog(regularPanel, "Please Enter The ID", "ID Empty", JOptionPane.ERROR_MESSAGE);
                return;
            }
            try {
                id = Integer.parseInt(revertRegularIdTf.getText());
                if (removalReasonTf.getText().isEmpty()) {
                    JOptionPane.showMessageDialog(regularPanel, "Please enter the Removal Reason", "Alert", JOptionPane.ERROR_MESSAGE);
                    return;
                } else {
                    removalReason = removalReasonTf.getText();
                }
                boolean memberFound = false;
                for (GymMember member : obj) {
                    if (member instanceof RegularMember && member.getId() == id) {
                        memberFound = true;
                        RegularMember revertRegular = (RegularMember) member;
                        revertRegular.revertRegularMember(removalReason);
                        JOptionPane.showMessageDialog(regularPanel, "The member has been reverted successfully", "Success", JOptionPane.INFORMATION_MESSAGE);
                    }
                }
                if (!memberFound) {
                    JOptionPane.showMessageDialog(regularPanel, "The member doesn't exist", "ID not Found", JOptionPane.ERROR_MESSAGE);
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(revertRegularPanel, "ID should be a number", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
        } 
        else if (ae.getSource() == markAttendanceRBtn) {
            int idInput;
            while (true) {
                String input = JOptionPane.showInputDialog(regularPanel, "Enter ID : ", "Mark Attendance", JOptionPane.QUESTION_MESSAGE);
                if (input == null) break;
                try {
                    idInput = Integer.parseInt(input);
                    boolean memberFound = false;
                    for (GymMember member : obj) {
                        if (member instanceof RegularMember && member.getId() == idInput) {
                            memberFound = true;
                            if (member.getActiveStatus()) {
                                member.markAttendance();
                                JOptionPane.showMessageDialog(regularPanel, "Attendance Marked Successfully", "Attendance Marked", JOptionPane.INFORMATION_MESSAGE);
                            } else {
                                JOptionPane.showMessageDialog(regularPanel, "Membership is not Activated. Couldn't Mark the Attendance", "Membership Not Activated", JOptionPane.ERROR_MESSAGE);
                            }
                        }
                    }
                    if (!memberFound) {
                        JOptionPane.showMessageDialog(regularPanel, "The member doesn't exist", "ID not Found", JOptionPane.ERROR_MESSAGE);
                    }
                    break;
                } catch (NumberFormatException e) {
                    JOptionPane.showMessageDialog(regularPanel, "Enter a Valid ID Number", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
            }
        } 
        else if (ae.getSource() == clearRBtn) {
            if (idRTf != null && nameRTf != null && locationRTf != null && emailRTf != null && phoneRTf != null && referralSourceRTf != null) {
                idRTf.setText("");
                nameRTf.setText("");
                locationRTf.setText("");
                emailRTf.setText("");
                phoneRTf.setText("");
                referralSourceRTf.setText("");
                maleRRadio.setSelected(true);
                JOptionPane.showMessageDialog(regularPanel, "Fields Cleared Successfully", "Cleared", JOptionPane.INFORMATION_MESSAGE);
            }
        } 
        else if (ae.getSource() == upgradePlanBtn) {
            regularBtnPanel.setVisible(false);
            upgradePlanPanel.setVisible(true);
            homeRBtn.setVisible(true);
        } 
        else if (ae.getSource() == planRComboBox) {
            String selectedPlan = (String) planRComboBox.getSelectedItem();
            switch (selectedPlan) {
                case "Basic":
                    selectedPlanPriceTf.setText("6500");
                    break;
                case "Deluxe":
                    selectedPlanPriceTf.setText("18500");
                    break;
                case "Standard":
                    selectedPlanPriceTf.setText("12500");
                    break;
            }
        } 
        else if (ae.getSource() == upgradePlanConfirmBtn) {
            if (upgradePlanIdTf.getText().isEmpty()) {
                JOptionPane.showMessageDialog(regularPanel, "Please Enter The ID", "ID Empty", JOptionPane.ERROR_MESSAGE);
                return;
            }
            try {
                id = Integer.parseInt(upgradePlanIdTf.getText());
                String selectedPlan = (String) planRComboBox.getSelectedItem();
                boolean memberFound = false;
                for (GymMember member : obj) {
                    if (member instanceof RegularMember && member.getId() == id) {
                        memberFound = true;
                        RegularMember upgradeRegular = (RegularMember) member;
                        String upgradeResult = upgradeRegular.upgradePlan(selectedPlan);
                        if (upgradeResult.equals("You are already subscribed to this plan")) {
                            JOptionPane.showMessageDialog(regularPanel, upgradeResult, "Couldn't Upgrade", JOptionPane.INFORMATION_MESSAGE);
                        } else if (upgradeResult.equals("Invalid Plan")) {
                            JOptionPane.showMessageDialog(regularPanel, upgradeResult, "Error", JOptionPane.ERROR_MESSAGE);
                        } else if (upgradeResult.equals("Not Eligible For Upgrade")) {
                            JOptionPane.showMessageDialog(regularPanel, upgradeResult, "Not Eligible", JOptionPane.ERROR_MESSAGE);
                        } else if (upgradeResult.equals("Upgraded SuccessFully")) {
                            JOptionPane.showMessageDialog(regularPanel, upgradeResult, "Success", JOptionPane.INFORMATION_MESSAGE);
                        }
                    }
                }
                if (!memberFound) {
                    JOptionPane.showMessageDialog(regularPanel, "The member doesn't exist", "ID not Found", JOptionPane.ERROR_MESSAGE);
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(revertRegularPanel, "ID should be a number", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
        } 
        else if (ae.getSource() == addPremiumMemberBtn) {
            if (namePTf.getText().isEmpty() || locationPTf.getText().isEmpty() || phonePTf.getText().isEmpty() || trainersNameTf.getText().isEmpty()) {
                JOptionPane.showMessageDialog(premiumPanel, "Fields cannot be empty", "Error", JOptionPane.WARNING_MESSAGE);
            } else {
                try {
                    id = Integer.parseInt(idPTf.getText());
                } catch (NumberFormatException err) {
                    JOptionPane.showMessageDialog(premiumPanel, "ID should be a number", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                name = namePTf.getText();
                location = locationPTf.getText();
                phone = phonePTf.getText();
                email = emailPTf.getText();
                dobY = dobYearPComboBox.getSelectedItem().toString();
                dobM = dobMonthPComboBox.getSelectedItem().toString();
                dobD = dobDayPComboBox.getSelectedItem().toString();
                dob = dobY + "/" + dobM + "/" + dobD;
                msdY = msYearPComboBox.getSelectedItem().toString();
                msdM = msMonthPComboBox.getSelectedItem().toString();
                msdD = msDayPComboBox.getSelectedItem().toString();
                membershipStartDate = msdY + "/" + msdM + "/" + msdD;
                personalTrainer = trainersNameTf.getText();
                gender = malePRadio.isSelected() ? "Male" : "Female";

                if (obj.isEmpty()) {
                    obj.add(new PremiumMember(id, name, location, phone, email, gender, dob, membershipStartDate, personalTrainer));
                    JOptionPane.showMessageDialog(premiumPanel, "Premium Member added successfully", "Success", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    for (GymMember member : obj) {
                        if (member.getId() == id) {
                            JOptionPane.showMessageDialog(premiumPanel, "This Id already exists", "Alert", JOptionPane.ERROR_MESSAGE);
                            return;
                        }
                    }
                    obj.add(new PremiumMember(id, name, location, phone, email, gender, dob, membershipStartDate, personalTrainer));
                    JOptionPane.showMessageDialog(premiumPanel, "Premium Member added successfully", "Success", JOptionPane.INFORMATION_MESSAGE);
                }
            }
        } 
        else if (ae.getSource() == displayPBtn) {
            if (premiumMembersInfo == null) {
                premiumMembersInfo = new JTextArea();
                premiumMembersInfo.setEditable(false);
                premiumMembersInfo.setFont(labelFont);
            }
            premiumMembersInfo.setText(""); 
            boolean hasPremiumMember = false;
            for (GymMember member : obj) {
                if (member instanceof PremiumMember) {
                    hasPremiumMember = true;
                    PremiumMember premiumMember = (PremiumMember) member;
                    premiumMembersInfo.append("ID:             " + premiumMember.getId() + "\n");
                    premiumMembersInfo.append("Full Name:      " + premiumMember.getName() + "\n");
                    premiumMembersInfo.append("Date Of Birth:  " + premiumMember.getDOB() + "\n");
                    premiumMembersInfo.append("Gender:         " + premiumMember.getGender() + "\n");
                    premiumMembersInfo.append("Location:       " + premiumMember.getLocation() + "\n");
                    premiumMembersInfo.append("Phone:          " + premiumMember.getPhone() + "\n");
                    premiumMembersInfo.append("Email:          " + premiumMember.getEmail() + "\n");
                    premiumMembersInfo.append("Membership Start Date: " + premiumMember.getMembershipStartDate() + "\n");
                    premiumMembersInfo.append("Active Status:          " + premiumMember.getActiveStatus() + "\n");
                    premiumMembersInfo.append("Personal Trainer:          " + premiumMember.getPersonalTrainer() + "\n");
                    premiumMembersInfo.append("Attendance:          " + premiumMember.getAttendance() + "\n");
                    premiumMembersInfo.append("Loyalty Points:          " + premiumMember.getLoyaltyPoints() + "\n");
                    premiumMembersInfo.append("Paid Amount:          " + premiumMember.getPaidAmount() + "\n");
                    if (premiumMember.getPaidAmount() == premiumMember.getPremiumCharge()) {
                        premiumMembersInfo.append("Discount Amount:          " + premiumMember.getDiscountAmount() + "\n");
                    }
                    premiumMembersInfo.append("-------------------------------------------\n");
                    premiumMember.display();
                }
            }
            if (obj.isEmpty() || !hasPremiumMember) {
                JOptionPane.showMessageDialog(premiumPanel, "No Record Found", "Error", JOptionPane.INFORMATION_MESSAGE);
                return;
            }
            premiumInputPanel.setVisible(false);
            payDueAmtPanel.setVisible(false);
            goAddPremium2Btn.setVisible(true);
            premiumMembersInfo.setCaretPosition(0);
            if (displayPremiumSp == null) {
                displayPremiumSp = new JScrollPane(premiumMembersInfo);
                displayPremiumPanel.add(displayPremiumSp, BorderLayout.CENTER);
            }
            displayPremiumSp.setVisible(true);
            displayPremiumPanel.revalidate();
            displayPremiumPanel.repaint();
            displayPremiumPanel.setVisible(true);
        } 
        else if (ae.getSource() == activateMembershipPBtn) {
            if (idPTf.getText().isEmpty()) {
                JOptionPane.showMessageDialog(premiumPanel, "Please enter the ID first", "Alert", JOptionPane.ERROR_MESSAGE);
                return;
            }
            try {
                id = Integer.parseInt(idPTf.getText());
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(premiumPanel, "ID should be a number", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            boolean memberFound = false;
            for (GymMember member : obj) {
                if (member instanceof PremiumMember && member.getId() == id) {
                    memberFound = true;
                    member.activateMembership();
                    JOptionPane.showMessageDialog(premiumPanel, "Membership Activated Successfully", "Activated", JOptionPane.INFORMATION_MESSAGE);
                }
            }
            if (!memberFound) {
                JOptionPane.showMessageDialog(premiumPanel, "The member doesn't exist", "ID not Found", JOptionPane.ERROR_MESSAGE);
            }
        } 
        else if (ae.getSource() == deactivateMembershipPBtn) {
            if (idPTf.getText().isEmpty()) {
                JOptionPane.showMessageDialog(premiumPanel, "Please enter the ID first", "Alert", JOptionPane.ERROR_MESSAGE);
                return;
            }
            try {
                id = Integer.parseInt(idPTf.getText());
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(premiumPanel, "ID should be a number", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            boolean memberFound = false;
            for (GymMember member : obj) {
                if (member instanceof PremiumMember && member.getId() == id) {
                    memberFound = true;
                    member.deactivateMembership();
                    JOptionPane.showMessageDialog(premiumPanel, "Membership Deactivated Successfully", "Deactivated", JOptionPane.INFORMATION_MESSAGE);
                }
            }
            if (!memberFound) {
                JOptionPane.showMessageDialog(premiumPanel, "The member doesn't exist", "ID not Found", JOptionPane.ERROR_MESSAGE);
            }
        } 
        else if (ae.getSource() == revertMemberPBtn) {
            if (idPTf.getText().isEmpty()) {
                JOptionPane.showMessageDialog(premiumPanel, "Please enter the ID first", "Alert", JOptionPane.ERROR_MESSAGE);
                return;
            }
            try {
                id = Integer.parseInt(idPTf.getText());
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(premiumPanel, "ID should be a number", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            boolean memberFound = false;
            for (GymMember member : obj) {
                if (member instanceof PremiumMember && member.getId() == id) {
                    memberFound = true;
                    PremiumMember revertPremium = (PremiumMember) member;
                    revertPremium.revertPremiumMember();
                    JOptionPane.showMessageDialog(premiumPanel, "The member has been reverted successfully", "Success", JOptionPane.INFORMATION_MESSAGE);
                }
            }
            if (!memberFound) {
                JOptionPane.showMessageDialog(premiumPanel, "The member doesn't exist", "ID not Found", JOptionPane.ERROR_MESSAGE);
            }
        } 
        else if (ae.getSource() == markAttendancePBtn) {
            if (idPTf.getText().isEmpty()) {
                JOptionPane.showMessageDialog(premiumPanel, "Please enter the ID first", "Alert", JOptionPane.ERROR_MESSAGE);
                return;
            }
            try {
                id = Integer.parseInt(idPTf.getText());
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(premiumPanel, "ID should be a number", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            boolean memberFound = false;
            for (GymMember member : obj) {
                if (member instanceof PremiumMember && member.getId() == id) {
                    memberFound = true;
                    if (member.getActiveStatus()) {
                        member.markAttendance();
                        JOptionPane.showMessageDialog(regularPanel, "Attendance Marked Successfully", "Attendance Marked", JOptionPane.INFORMATION_MESSAGE);
                    } else {
                        JOptionPane.showMessageDialog(regularPanel, "Membership is not Activated. Couldn't Mark the Attendance", "Membership Not Activated", JOptionPane.ERROR_MESSAGE);
                    }
                }
            }
            if (!memberFound) {
                JOptionPane.showMessageDialog(premiumPanel, "The member doesn't exist", "ID not Found", JOptionPane.ERROR_MESSAGE);
            }
        } 
        else if (ae.getSource() == clearPBtn) {
            if (idPTf.getText().isEmpty() && namePTf.getText().isEmpty() && locationPTf.getText().isEmpty() && emailPTf.getText().isEmpty() && phonePTf.getText().isEmpty() && trainersNameTf.getText().isEmpty()) {
                JOptionPane.showMessageDialog(premiumPanel, "Fields are cleared already", "Info", JOptionPane.INFORMATION_MESSAGE);
            } else {
                idPTf.setText("");
                namePTf.setText("");
                locationPTf.setText("");
                emailPTf.setText("");
                phonePTf.setText("");
                malePRadio.setSelected(true);
                trainersNameTf.setText("");
                JOptionPane.showMessageDialog(premiumPanel, "Field Cleared Successfully", "Cleared", JOptionPane.INFORMATION_MESSAGE);
            }
        } 
        else if (ae.getSource() == goAddPremiumBtn) {
            payDueAmtPanel.setVisible(false);
            premiumInputPanel.setVisible(true);
            goAddPremiumBtn.setVisible(false);
            if (displayPremiumSp != null) {
                displayPremiumSp.setVisible(false);
            }
        } 
        else if (ae.getSource() == goAddPremium2Btn) {
            displayPremiumPanel.setVisible(false);
            premiumInputPanel.setVisible(true);
            goAddPremium2Btn.setVisible(false);
        } 
        else if (ae.getSource() == payDueAmtBtn) {
            premiumInputPanel.setVisible(false);
            displayPremiumPanel.setVisible(false);
            payDueAmtPanel.setVisible(true);
            goAddPremiumBtn.setVisible(true);
        } 
        else if (ae.getSource() == payDueAmtConfirmBtn) {
            if (payDueIdTf.getText().isEmpty()) {
                JOptionPane.showMessageDialog(premiumPanel, "Please Enter The ID", "ID Empty", JOptionPane.ERROR_MESSAGE);
                return;
            }
            if (payDueAmtTf.getText().isEmpty()) {
                JOptionPane.showMessageDialog(premiumPanel, "Please enter the Amount", "Alert", JOptionPane.ERROR_MESSAGE);
                return;
            }
            try {
                id = Integer.parseInt(payDueIdTf.getText());
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(premiumPanel, "ID should be a number", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            try {
                paidAmount = Double.parseDouble(payDueAmtTf.getText());
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(premiumPanel, "Amount should be a number", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            boolean memberFound = false;
            for (GymMember member : obj) {
                if (member instanceof PremiumMember && member.getId() == id) {
                    memberFound = true;
                    PremiumMember premiumMember = (PremiumMember) member;
                    String payResult = premiumMember.payDueAmount(paidAmount);
                    JOptionPane.showMessageDialog(premiumPanel, payResult, "Pay due amount result", JOptionPane.INFORMATION_MESSAGE);
                }
            }
            if (!memberFound) {
                JOptionPane.showMessageDialog(regularPanel, "The member doesn't exist", "ID not Found", JOptionPane.ERROR_MESSAGE);
            }
        } 
        else if (ae.getSource() == calculateDiscountBtn) {
            int idInput;
            while (true) {
                String input = JOptionPane.showInputDialog(premiumPanel, "Enter ID : ", "Calculate Discount", JOptionPane.QUESTION_MESSAGE);
                if (input == null || input.isEmpty()) break;
                try {
                    idInput = Integer.parseInt(input);
                    boolean memberFound = false;
                    for (GymMember member : obj) {
                        if (member instanceof PremiumMember && member.getId() == idInput) {
                            memberFound = true;
                            PremiumMember premiumMember = (PremiumMember) member;
                            if (premiumMember.getIsFullPayment()) {
                                premiumMember.calculateDiscount();
                                JOptionPane.showMessageDialog(premiumPanel, "Discount Calculated Successfully \nYour Discount Amount is: " + premiumMember.getDiscountAmount(), "Discount Calculated", JOptionPane.INFORMATION_MESSAGE);
                            } else {
                                JOptionPane.showMessageDialog(premiumPanel, "Not Eligible for Discount.\nPay Full Amount for discount.\nYour Due is: " + (premiumMember.getPremiumCharge() - premiumMember.getPaidAmount()), "No Discount", JOptionPane.ERROR_MESSAGE);
                            }
                        }
                    }
                    if (!memberFound) {
                        JOptionPane.showMessageDialog(premiumPanel, "The member doesn't exist", "ID not Found", JOptionPane.ERROR_MESSAGE);
                    }
                    break;
                } catch (NumberFormatException e) {
                    JOptionPane.showMessageDialog(premiumPanel, "Enter a Valid ID Number", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        } 
        else if (ae.getSource() == homeRBtn) {
            regularBtnPanel.setVisible(true);
            addRegularPanel.setVisible(false);
            homeRBtn.setVisible(false);
            revertRegularPanel.setVisible(false);
            upgradePlanPanel.setVisible(false);
            displayRegularAllPanel.setVisible(false);
            displayRegularPanel.setVisible(false);
            companyNameRegular.setText("Regular Membership Dashboard");
        } 
        else if (ae.getSource() == saveToFileRBtn || ae.getSource() == saveToFilePBtn) {
            try {
                boolean hasPremiumMember = false;
                boolean hasRegularMember = false;
                for (GymMember member : obj) {
                    if (member instanceof RegularMember) hasRegularMember = true;
                    if (member instanceof PremiumMember) hasPremiumMember = true;
                }
                if (!hasPremiumMember && !hasRegularMember) {
                    JOptionPane.showMessageDialog(mainFrame, "No Record To Save", "Error", JOptionPane.ERROR_MESSAGE);
                } else {
                    writeToFile = new FileWriter("MemberDetails.txt");
                    if (hasRegularMember) {
                        writeToFile.write("=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=**** REGULAR MEMBERS ****=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=  \n\n");
                        String regularFields = String.format(
                            "%-5s %-15s %-15s %-15s %-25s %-20s %-25s %-10s %-10s %-10s %-15s %-18s %-20s %-20s\n",
                            "ID", "Name", "Location", "Phone", "Email", "Date Of Birth", "Membership Start Date",
                            "Plan", "Price", "Attendance", "Loyalty Points", "Active Status", "Referral Source", "Removal Reason"
                        );
                        writeToFile.write(regularFields);
                        for (GymMember member : obj) {
                            if (member instanceof RegularMember) {
                                RegularMember rm = (RegularMember) member;
                                String memberData = String.format(
                                    "%-5d %-15s %-15s %-15s %-25s %-20s %-25s %-10s %-10.2f %-10d %-15.2f %-18s %-20s %-20s\n",
                                    rm.getId(), rm.getName(), rm.getLocation(), rm.getPhone(), rm.getEmail(), rm.getDOB(), rm.getMembershipStartDate(), rm.getPlan(), rm.getPrice(), rm.getAttendance(), rm.getLoyaltyPoints(), rm.getActiveStatus(), rm.getReferralSource(), rm.getRemovalReason());
                                writeToFile.write(memberData);
                            }
                        }
                        writeToFile.write("\n\n\n\n");
                    }
                    if (hasPremiumMember) {
                        writeToFile.write("=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=**** PREMIUM MEMBERS ****=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=  \n\n");
                        String premiumFields = String.format(
                            "%-5s %-15s %-15s %-15s %-25s %-18s %-25s %-17s %-15s %-17s %-12s %-15s %-18s %-20s\n",
                            "ID", "Name", "Location", "Phone", "Email", "Date of Birth", "Membership Start Date", "Premium Charge", "Paid Amount", "Discount Amount", "Attendance", "Loyalty Points", "Active Status", "Personal Trainer");
                        writeToFile.write(premiumFields);
                        for (GymMember member : obj) {
                            if (member instanceof PremiumMember) {
                                PremiumMember pm = (PremiumMember) member;
                                String memberData = String.format(
                                    "%-5d %-15s %-15s %-15s %-25s %-18s %-25s %-17.2f %-15.2f %-17.2f %-12d %-15.1f %-18s %-20s\n",
                                    pm.getId(), pm.getName(), pm.getLocation(), pm.getPhone(), pm.getEmail(),
                                    pm.getDOB(), pm.getMembershipStartDate(), pm.getPremiumCharge(),
                                    pm.getPaidAmount(), pm.getDiscountAmount(), pm.getAttendance(),
                                    pm.getLoyaltyPoints(), pm.getActiveStatus(), pm.getPersonalTrainer());
                                writeToFile.write(memberData);
                            }
                        }
                        writeToFile.write("\n\n\n\n");
                    }
                    writeToFile.close();
                    JOptionPane.showMessageDialog(mainFrame, "Saved to file successfully", "File Write Success", JOptionPane.INFORMATION_MESSAGE);
                }
            } catch (IOException e) {
                JOptionPane.showMessageDialog(mainFrame, "Error writing to file.");
            }
        } 
        else if (ae.getSource() == readFromFileRBtn || ae.getSource() == readFromFilePBtn) {
            try {
                readFile = new FileReader("MemberDetails.txt");
                int character;
                String fileData = "";
                while ((character = readFile.read()) != -1) {
                    fileData += (char) character;
                }
                readFile.close();
                if (fileData.equals("")) {
                    JOptionPane.showMessageDialog(mainFrame, "No record found in the file", "File Empty", JOptionPane.ERROR_MESSAGE);
                } else {
                    readFromFileFrame = new JFrame("Data from file");
                    readFromFileFrame.setExtendedState(JFrame.MAXIMIZED_BOTH);

                    fileReadInfo = new JTextArea(fileData);
                    fileReadInfo.setEditable(false);
                    fileReadInfo.setFont(new Font("Monospaced", Font.PLAIN, 12));

                    readFromFileFrame.add(new JScrollPane(fileReadInfo));
                    readFromFileFrame.setVisible(true);
                }
            } catch (IOException err) {
                JOptionPane.showMessageDialog(mainFrame, "Couldn't Read The File: " + err.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    public static void main(String[] args) {
        new GymGUI();
    }
}