import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * Homepage - Main homepage JFrame for the application
 * 
 * This class creates the homepage UI with navigation buttons and user greeting.
 * Features include View Profile, Settings, and Logout functionality.
 * 
 * @author NetBeans Assignment
 * @version 1.0
 */
public class Homepage extends JFrame {

    // UI Components
    private JLabel titleLabel;
    private JLabel userGreetingLabel;
    private JButton viewProfileButton;
    private JButton settingsButton;
    private JButton logoutButton;

    /**
     * Constructor - Initializes the homepage UI
     */
    public Homepage() {
        initComponents();
        setLocationRelativeTo(null); // Center the window
    }

    /**
     * Initialize and configure all UI components
     */
    private void initComponents() {

        // Frame settings
        setTitle("Homepage - Welcome");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(500, 400);
        setResizable(true);

        // Initialize components
        titleLabel = new JLabel("Welcome to the Homepage");
        userGreetingLabel = new JLabel("Hello, User!");
        viewProfileButton = new JButton("View Profile");
        settingsButton = new JButton("Settings");
        logoutButton = new JButton("Logout");

        // Customize title label
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        titleLabel.setForeground(new Color(51, 51, 51));

        // Customize user greeting label
        userGreetingLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        userGreetingLabel.setHorizontalAlignment(SwingConstants.CENTER);
        userGreetingLabel.setForeground(new Color(102, 102, 102));

        // Customize buttons
        customizeButton(viewProfileButton, new Color(52, 152, 219));
        customizeButton(settingsButton, new Color(46, 204, 113));
        customizeButton(logoutButton, new Color(231, 76, 60));

        // Add action listeners
        viewProfileButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent evt) {
                viewProfileButtonActionPerformed(evt);
            }
        });

        settingsButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent evt) {
                settingsButtonActionPerformed(evt);
            }
        });

        logoutButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent evt) {
                logoutButtonActionPerformed(evt);
            }
        });

        // Set up layout
        setupLayout();
    }

    /**
     * Customize button appearance
     * 
     * @param button  The button to customize
     * @param bgColor Background color for the button
     */
    private void customizeButton(JButton button, Color bgColor) {
        button.setPreferredSize(new Dimension(150, 40));
        button.setBackground(bgColor);
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    /**
     * Set up the GroupLayout for component arrangement
     */
    private void setupLayout() {
        JPanel mainPanel = new JPanel();
        mainPanel.setBackground(Color.WHITE);
        GroupLayout layout = new GroupLayout(mainPanel);
        mainPanel.setLayout(layout);

        // Enable automatic gap insertion
        layout.setAutoCreateGaps(true);
        layout.setAutoCreateContainerGaps(true);

        // Horizontal group
        layout.setHorizontalGroup(
                layout.createSequentialGroup()
                        .addGap(50)
                        .addGroup(layout.createParallelGroup(GroupLayout.Alignment.CENTER)
                                .addComponent(titleLabel, GroupLayout.PREFERRED_SIZE, 400, GroupLayout.PREFERRED_SIZE)
                                .addComponent(userGreetingLabel, GroupLayout.PREFERRED_SIZE, 400,
                                        GroupLayout.PREFERRED_SIZE)
                                .addComponent(viewProfileButton, GroupLayout.PREFERRED_SIZE, 150,
                                        GroupLayout.PREFERRED_SIZE)
                                .addComponent(settingsButton, GroupLayout.PREFERRED_SIZE, 150,
                                        GroupLayout.PREFERRED_SIZE)
                                .addComponent(logoutButton, GroupLayout.PREFERRED_SIZE, 150,
                                        GroupLayout.PREFERRED_SIZE))
                        .addGap(50));

        // Vertical group
        layout.setVerticalGroup(
                layout.createSequentialGroup()
                        .addGap(30)
                        .addComponent(titleLabel, GroupLayout.PREFERRED_SIZE, 40, GroupLayout.PREFERRED_SIZE)
                        .addGap(20)
                        .addComponent(userGreetingLabel, GroupLayout.PREFERRED_SIZE, 30, GroupLayout.PREFERRED_SIZE)
                        .addGap(40)
                        .addComponent(viewProfileButton, GroupLayout.PREFERRED_SIZE, 40, GroupLayout.PREFERRED_SIZE)
                        .addGap(15)
                        .addComponent(settingsButton, GroupLayout.PREFERRED_SIZE, 40, GroupLayout.PREFERRED_SIZE)
                        .addGap(15)
                        .addComponent(logoutButton, GroupLayout.PREFERRED_SIZE, 40, GroupLayout.PREFERRED_SIZE)
                        .addGap(30));

        // Add main panel to frame
        add(mainPanel);
    }

    /**
     * Action handler for View Profile button
     * 
     * @param evt Action event
     */
    private void viewProfileButtonActionPerformed(ActionEvent evt) {
        JOptionPane.showMessageDialog(this,
                "View Profile functionality will be implemented here.",
                "View Profile",
                JOptionPane.INFORMATION_MESSAGE);
    }

    /**
     * Action handler for Settings button
     * 
     * @param evt Action event
     */
    private void settingsButtonActionPerformed(ActionEvent evt) {
        JOptionPane.showMessageDialog(this,
                "Settings functionality will be implemented here.",
                "Settings",
                JOptionPane.INFORMATION_MESSAGE);
    }

    /**
     * Action handler for Logout button
     * Closes the homepage and returns to the login form
     * 
     * @param evt Action event
     */
    private void logoutButtonActionPerformed(ActionEvent evt) {
        int confirm = JOptionPane.showConfirmDialog(this,
                "Are you sure you want to logout?",
                "Logout Confirmation",
                JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            this.dispose(); // Close the homepage
            new LoginForm().setVisible(true); // Reopen the login form
        }
    }

    /**
     * Main method to run the homepage
     * 
     * @param args Command line arguments (not used)
     */
    public static void main(String[] args) {
        // Set look and feel to system default
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }

        // Create and display the form
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Homepage().setVisible(true);
            }
        });
    }
}
