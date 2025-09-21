import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class MyWindow extends JFrame {
    private JTextField nameTextField;
    private JPasswordField passwordField;
    private JButton button1, button2;

    public MyWindow() {
        super("My First Form"); // Set title
        setSize(500, 300);
        setLocation(100, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        createGUI();

        setVisible(true); 
    }

    private void createGUI() {
        setLayout(new BorderLayout());

        // Heading
        JLabel heading = new JLabel("My First Form...");
        heading.setFont(new Font("Arial", Font.BOLD, 30));
        heading.setHorizontalAlignment(JLabel.CENTER);
        add(heading, BorderLayout.NORTH);

        // Panel for form
        JPanel mainpanel = new JPanel(new GridLayout(3, 2, 10, 10));
        mainpanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Components
        JLabel nameLabel = new JLabel("Enter Your Name:");
        nameTextField = new JTextField();

        JLabel passwordLabel = new JLabel("Enter Password:");
        passwordField = new JPasswordField();

        button1 = new JButton("Submit");
        button2 = new JButton("Reset");

        // Add ActionListener for Submit
        button1.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String name = nameTextField.getText();
                String password = new String(passwordField.getPassword());
                // Print in console
                System.out.println("Name: " + name);
                System.out.println("Password: " + password);
                // Also show popup
                JOptionPane.showMessageDialog(MyWindow.this,
                        "Name: " + name + "\nPassword: " + password,
                        "Form Data",
                        JOptionPane.INFORMATION_MESSAGE);
            }
        });

        // Add ActionListener for Reset
        button2.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                nameTextField.setText("");
                passwordField.setText("");
            }
        });

        // Add to panel
        mainpanel.add(nameLabel);
        mainpanel.add(nameTextField);
        mainpanel.add(passwordLabel);
        mainpanel.add(passwordField);
        mainpanel.add(button1);
        mainpanel.add(button2);

        add(mainpanel, BorderLayout.CENTER);
    }

    public static void main(String[] args) {
        new MyWindow();
    }
}
