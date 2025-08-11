import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.security.SecureRandom;

public class CustomPasswordGenerator extends JFrame {

    private static final String[] OPTIONS = {
        "London", "Guitar", "2024", "Sunset", "Blue", "Basketball"
    };

    private static final String SPECIAL_SYMBOLS = "@#$%^&*";
    private JTextArea outputArea;

    public CustomPasswordGenerator() {
        // Set up the frame
        setTitle("Custom Password Generator");
        setSize(700, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        getContentPane().setBackground(new Color(240, 248, 255)); // Light blue background

        // Instruction panel
        JPanel instructionPanel = new JPanel(new BorderLayout());
        instructionPanel.setBackground(new Color(220, 230, 242)); // Slightly darker blue
        instructionPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JLabel instructions = new JLabel("Choose two concepts from the following catalog:");
        instructions.setFont(new Font("Arial", Font.BOLD, 14));
        JTextArea optionList = new JTextArea(6, 30); // Adjusted size
        optionList.setFont(new Font("Courier New", Font.PLAIN, 14));
        optionList.setEditable(false);
        optionList.setBackground(new Color(245, 245, 245));
        optionList.setBorder(BorderFactory.createLineBorder(Color.GRAY));

        StringBuilder optionsText = new StringBuilder();
        for (int i = 0; i < OPTIONS.length; i++) {
            optionsText.append((i + 1)).append(". ").append(OPTIONS[i]).append("\n");
        }
        optionList.setText(optionsText.toString());
        instructionPanel.add(instructions, BorderLayout.NORTH);
        instructionPanel.add(new JScrollPane(optionList), BorderLayout.CENTER);

        // User input panel
        JPanel inputPanel = new JPanel(new GridLayout(5, 2, 10, 10));
        inputPanel.setBackground(new Color(240, 248, 255));
        inputPanel.setBorder(BorderFactory.createTitledBorder("User Input"));

        JLabel label1 = new JLabel("First Concept Number:");
        label1.setFont(new Font("Arial", Font.PLAIN, 14));
        JTextField firstInput = new JTextField(10);

        JLabel label2 = new JLabel("Second Concept Number:");
        label2.setFont(new Font("Arial", Font.PLAIN, 14));
        JTextField secondInput = new JTextField(10);

        JLabel label3 = new JLabel("Number to Include:");
        label3.setFont(new Font("Arial", Font.PLAIN, 14));
        JTextField numberInput = new JTextField(10);

        JCheckBox includeSymbolsCheckbox = new JCheckBox("Include Special Symbols (@#$%^&*)");
        includeSymbolsCheckbox.setFont(new Font("Arial", Font.PLAIN, 14));
        includeSymbolsCheckbox.setBackground(new Color(240, 248, 255));

        JButton generateButton = new JButton("Generate Password");
        generateButton.setFont(new Font("Arial", Font.BOLD, 14));
        generateButton.setBackground(new Color(0, 123, 255));
        generateButton.setForeground(Color.WHITE);
        generateButton.setFocusPainted(false);

        JButton clearButton = new JButton("Clear");
        clearButton.setFont(new Font("Arial", Font.BOLD, 14));
        clearButton.setBackground(new Color(220, 53, 69));
        clearButton.setForeground(Color.WHITE);
        clearButton.setFocusPainted(false);

        inputPanel.add(label1);
        inputPanel.add(firstInput);
        inputPanel.add(label2);
        inputPanel.add(secondInput);
        inputPanel.add(label3);
        inputPanel.add(numberInput);
        inputPanel.add(includeSymbolsCheckbox);
        inputPanel.add(new JLabel());
        inputPanel.add(generateButton);
        inputPanel.add(clearButton);

        // Output panel
        JPanel outputPanel = new JPanel();
        outputPanel.setBackground(new Color(240, 248, 255));
        outputPanel.setBorder(BorderFactory.createTitledBorder("Generated Password"));

        outputArea = new JTextArea(3, 40);
        outputArea.setFont(new Font("Courier New", Font.BOLD, 14));
        outputArea.setEditable(false);
        outputArea.setBackground(new Color(245, 245, 245));
        outputArea.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        JScrollPane scrollPane = new JScrollPane(outputArea);

        outputPanel.add(scrollPane);

        // Add panels to frame
        add(instructionPanel, BorderLayout.NORTH);
        add(inputPanel, BorderLayout.CENTER);
        add(outputPanel, BorderLayout.SOUTH);

        // Action for Generate Password
        generateButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    int firstIndex = Integer.parseInt(firstInput.getText()) - 1;
                    int secondIndex = Integer.parseInt(secondInput.getText()) - 1;
                    int number = Integer.parseInt(numberInput.getText());

                    if (firstIndex < 0 || firstIndex >= OPTIONS.length ||
                        secondIndex < 0 || secondIndex >= OPTIONS.length) {
                        outputArea.setText("Error: Invalid concept number!");
                        return;
                    }

                    String transformedConcept1 = transformConcept(OPTIONS[firstIndex]);
                    String transformedConcept2 = transformConcept(OPTIONS[secondIndex]);
                    String specialSymbol = includeSymbolsCheckbox.isSelected()
                            ? getRandomSpecialSymbol()
                            : "&";

                    String password = transformedConcept1 + specialSymbol + number + transformedConcept2;
                    outputArea.setText("Generated Password: " + password);
                } catch (NumberFormatException ex) {
                    outputArea.setText("Error: Please enter valid numbers!");
                }
            }
        });

        // Action for Clear Button
        clearButton.addActionListener(e -> {
            firstInput.setText("");
            secondInput.setText("");
            numberInput.setText("");
            outputArea.setText("");
        });
    }

    // Transform concept with specified rules
    private String transformConcept(String concept) {
        StringBuilder transformed = new StringBuilder();
        for (int i = 0; i < concept.length(); i++) {
            char ch = concept.charAt(i);
            switch (ch) {
                case 'a': transformed.append('@'); break;
                case 'i': transformed.append('!'); break;
                case 's': transformed.append('5'); break;
                default: transformed.append(ch);
            }
        }
        // Capitalize the first and last character
        transformed.setCharAt(0, Character.toUpperCase(transformed.charAt(0)));
        transformed.setCharAt(transformed.length() - 1, Character.toUpperCase(transformed.charAt(transformed.length() - 1)));
        return transformed.toString();
    }

    // Get a random special symbol
    private String getRandomSpecialSymbol() {
        SecureRandom random = new SecureRandom();
        int index = random.nextInt(SPECIAL_SYMBOLS.length());
        return String.valueOf(SPECIAL_SYMBOLS.charAt(index));
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            CustomPasswordGenerator frame = new CustomPasswordGenerator();
            frame.setVisible(true);
        });
    }
}
