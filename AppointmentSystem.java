import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class AppointmentSystem extends JFrame {
    
    private static final String WELCOME = "welcome";
    private static final String PURPOSE = "purpose";
    private static final String SUMMARY = "summary";
    
    private static final Color SKY_BLUE = new Color(173, 216, 240);
    private static final Color PSA_BLUE = new Color(31, 111, 168);
    private static final Font TITLE_FONT = new Font("Sylfaen", Font.BOLD, 26);
    private static final Font LABEL_FONT1 = new Font("Segoe", Font.BOLD, 18);
    private static final Font LABEL_FONT2 = new Font("Segoe", Font.PLAIN, 18);
    private static final Font LABEL_FONT3 = new Font("Sylfaen", Font.BOLD, 18);
    private static final Font BODY_FONT = new Font("Sylfaen", Font.PLAIN, 16);
    
    private final CardLayout cards = new CardLayout();
    private final JPanel container = new JPanel(cards);
    
    private JComboBox<String> purposeBox;
    private JTextField otherField;
    private JLabel summaryValue;
    
    private static final String[] PURPOSES = {
        "--Select Purpose--",
        "Get cop/ies of civil registry document/s and certification/s",
        "For first-time Court Decrees and Legal Instruments (CDLI) request",
        "For consultation through Public Assistance and Complaints Desk",
        "For submission of compliance of supporting documents per PSA Feedback Form",
        "For Delayed Registration",
        "Mobile Application Service",
        "Birth Registration Assistance Project",
        "Others, specify",
    };
   
    public AppointmentSystem() {
        setTitle("Appointment System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        container.add(buildWelcome(), WELCOME);
        container.add(buildPurpose(), PURPOSE);
        container.add(buildSummary(), SUMMARY);
        
        add(container);
        setSize(800, 450);
        setLocationRelativeTo(null);
        setVisible(true);
    }
     
    private JPanel buildWelcome() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(SKY_BLUE);
        panel.setBorder(new EmptyBorder(30, 30, 30, 30));
        
        JLabel welcome = new JLabel("Welcome to the");
        welcome.setFont(LABEL_FONT2);
        
        JLabel title = new JLabel("Civil Registration Service Appointment System");
        title.setFont(TITLE_FONT);
        
        JPanel top = new JPanel();
        top.setOpaque(false);
        top.setLayout(new BoxLayout(top, BoxLayout.Y_AXIS));
        top.add(welcome);
        top.add(Box.createVerticalStrut(5));
        top.add(title);
        
        JButton bookButton = new JButton("Book Appointment");
        bookButton.setFont(LABEL_FONT1);
        bookButton.addActionListener(e -> cards.show(container, PURPOSE));
        
        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.CENTER));
        bottom.setOpaque(false);
        bottom.add(bookButton);
        
        panel.add(top, BorderLayout.NORTH);
        panel.add(bottom, BorderLayout.SOUTH);
        return panel;
    }
        
        private JPanel buildPurpose() {
            JPanel panel = new JPanel(new BorderLayout());
            JPanel header = new JPanel();
            
            JPanel form = new JPanel(new GridBagLayout());
            form.setBorder(new EmptyBorder(20, 30, 20, 30));
            GridBagConstraints c = new GridBagConstraints();
            c.gridx = 0;
            c.fill =  GridBagConstraints.HORIZONTAL;
            c.weightx = 1;
            c.anchor =  GridBagConstraints.WEST;
            c.insets = new Insets(5, 0, 5, 0);
            
            
            JLabel question = new JLabel("What is the purpose of your appointment?");
        question.setFont(LABEL_FONT3);
        c.gridy = 0;
        form.add(question, c);

        purposeBox = new JComboBox<>(PURPOSES);
        purposeBox.setFont(BODY_FONT);
        c.gridy = 1;
        form.add(purposeBox, c);

        otherField = new JTextField();
        otherField.setFont(BODY_FONT);
        otherField.setVisible(false);
        c.gridy = 2;
        form.add(otherField, c);

        purposeBox.addActionListener(e -> {
            boolean isOthers = "Others, specify".equals(purposeBox.getSelectedItem());
            otherField.setVisible(isOthers);
            if (isOthers) {
                otherField.requestFocusInWindow();
            }
            form.revalidate();
            form.repaint();
        });

        JButton nextButton = new JButton("Next");
        nextButton.setFont(BODY_FONT);
        nextButton.setBackground(PSA_BLUE);
        nextButton.setForeground(Color.WHITE);
        nextButton.setOpaque(true);
        nextButton.setBorderPainted(false);
        nextButton.addActionListener(e -> goNext());

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttons.add(nextButton);
        c.gridy = 3;
        form.add(buttons, c);

        c.gridy = 4;
        c.weighty = 1;
        form.add(Box.createVerticalGlue(), c);

        panel.add(header, BorderLayout.NORTH);
        panel.add(form, BorderLayout.CENTER);
        return panel;
    }

    private void goNext() {
        if (purposeBox.getSelectedIndex() == 0) {
            JOptionPane.showMessageDialog(this, "Please select a purpose first.",
                    "Required", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String purpose = (String) purposeBox.getSelectedItem();
        if ("Others, specify".equals(purpose)) {
            String other = otherField.getText().trim();
            if (other.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please specify your purpose.",
                        "Required", JOptionPane.WARNING_MESSAGE);
                return;
            }
            purpose = "Others: " + other;
        }

        summaryValue.setText("<html><body style='width:600px'>" + purpose + "</body></html>");
        cards.show(container, SUMMARY);
    }

    private JPanel buildSummary() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(SKY_BLUE);
        panel.setBorder(new EmptyBorder(30, 30, 30, 30));

        JPanel center = new JPanel();
        center.setOpaque(false);
        center.setLayout(new BoxLayout(center, BoxLayout.Y_AXIS));

        JLabel heading = new JLabel("Selected purpose:");
        heading.setFont(LABEL_FONT3);

        summaryValue = new JLabel();
        summaryValue.setFont(BODY_FONT);

        JLabel note = new JLabel("Next step: choose your date and time (to be added).");
        note.setFont(BODY_FONT);

        center.add(heading);
        center.add(Box.createVerticalStrut(10));
        center.add(summaryValue);
        center.add(Box.createVerticalStrut(25));
        center.add(note);

        JButton homeButton = new JButton("Back to Home");
        homeButton.setFont(BODY_FONT);
        homeButton.addActionListener(e -> {
            purposeBox.setSelectedIndex(0);
            otherField.setText("");
            cards.show(container, WELCOME);
        });

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttons.setOpaque(false);
        buttons.add(homeButton);

        panel.add(center, BorderLayout.NORTH);
        panel.add(buttons, BorderLayout.SOUTH);
        return panel;
    }
        
    public static void main(String[] args) {
        new AppointmentSystem();
    }
    
}