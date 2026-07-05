/*
 * Program: MiniCalculator.java
 * Author: Christian Jarrell
 * Course: CS3700 - Object-Oriented Programming
 * Date: July 5, 2026
 * A Swing-based GUI calculator that accepts two numbers from the
 * user and performs addition, subtraction, multiplication,
 * or remainder depending on the button clicked. Input is validated
 * for blank fields, non-numeric values, and division by zero, and
 * the result is displayed in a non-editable text field.
 */

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.DecimalFormat;

public class MiniCalculator extends JFrame implements ActionListener {

    // Labels for the title, the two input prompts, and the result
    private JLabel lblTitle;
    private JLabel lblFirst;
    private JLabel lblSecond;
    private JLabel lblResult;

    // Text fields for user input and the calculated result
    private JTextField txtFirst;
    private JTextField txtSecond;
    private JTextField txtResult;

    // Buttons for the five operations
    private JButton btnAdd;
    private JButton btnSub;
    private JButton btnMul;
    private JButton btnDiv;
    private JButton btnRem;

    // Shared font applied to every control (black, size 14 per spec)
    private Font controlFont;

    // Constructor: builds the window, creates all components, applies
    // required design properties, registers the button listeners
    public MiniCalculator() {
        // Set up the window
        super("Mini Calculator");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(300, 280);
        setLocationRelativeTo(null); // window will be at the center of the screen

        // Plain (non-bold) size 14 font shared by all controls
        controlFont = new Font("SansSerif", Font.PLAIN, 14);

        // Title label
        lblTitle = new JLabel("Mini Calculator");
        lblTitle.setFont(new Font("SansSerif", Font.PLAIN, 20));
        lblTitle.setForeground(Color.BLACK);

        // First number row
        lblFirst = new JLabel("Enter First Number:");
        txtFirst = new JTextField(8);
        txtFirst.setText(""); // starts empty per the spec
        txtFirst.setEditable(true); // user can type here

        // Second number row
        lblSecond = new JLabel("Enter Second Number:");
        txtSecond = new JTextField(8);
        txtSecond.setText(""); // starts empty per the spec
        txtSecond.setEditable(true); // user can type here

        // Operation buttons
        btnAdd = new JButton("+");
        btnSub = new JButton("-");
        btnMul = new JButton("*");
        btnDiv = new JButton("/");
        btnRem = new JButton("Rem");

        // Result row
        lblResult = new JLabel("Result:");
        txtResult = new JTextField(8);
        txtResult.setEditable(false); // user cannot change result
        txtResult.setForeground(Color.BLUE); // result text displays in blue

        // Apply the shared black size 14 font and enable every control
        JComponent[] controls = {lblFirst, txtFirst, lblSecond, txtSecond, lblResult, txtResult, btnAdd, btnSub, btnMul, btnDiv, btnRem};
        for (JComponent c : controls) {
            c.setFont(controlFont);
            c.setEnabled(true);
            // Result field keeps the blue color. Everything else is black.
            if (c != txtResult) {
                c.setForeground(Color.BLACK);
            }
        }

        // Register this class as the listener for the five buttons
        btnAdd.addActionListener(this);
        btnSub.addActionListener(this);
        btnMul.addActionListener(this);
        btnDiv.addActionListener(this);
        btnRem.addActionListener(this);

        // Layout: stack the rows top to bottom
        JPanel firstRow = new JPanel (new FlowLayout(FlowLayout.CENTER));
        firstRow.add(lblFirst);
        firstRow.add(txtFirst);

        JPanel secondRow = new JPanel (new FlowLayout(FlowLayout.CENTER));
        secondRow.add(lblSecond);
        secondRow.add(txtSecond);

        JPanel buttonRow = new JPanel (new FlowLayout(FlowLayout.CENTER));
        buttonRow.add(btnAdd);
        buttonRow.add(btnSub);
        buttonRow.add(btnMul);
        buttonRow.add(btnDiv);
        buttonRow.add(btnRem);

        JPanel resultRow = new JPanel (new FlowLayout(FlowLayout.CENTER));
        resultRow.add(lblResult);
        resultRow.add(txtResult);

        // Main panel holds all rows in vertical grid format
        JPanel mainPanel = new JPanel(new GridLayout(5, 1));
        mainPanel.add(lblTitle);
        mainPanel.add(firstRow);
        mainPanel.add(secondRow);
        mainPanel.add(buttonRow);
        mainPanel.add(resultRow);

        add(mainPanel);
        setVisible(true);

    }

    // Handles all five operation buttons: validates the input fields,
// performs the appropriate calculation, displays the result
    @Override
    public void actionPerformed(ActionEvent e) {
        String firstText = txtFirst.getText().trim();
        String secondText = txtSecond.getText().trim();

        // Validation!! Blank checks come first!!
        if (firstText.equals("")) {
            JOptionPane.showMessageDialog(this, "The first number cannot be blank");
            return;
        }
        if (secondText.equals("")) {
            JOptionPane.showMessageDialog(this, "The second number cannot be blank");
            return;
        }

        // Validation!! Numeric checks!!
        double first;
        double second;
        try {
            first = Double.parseDouble(firstText);
        }  catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "The first number must only have digits");
            return;
        }
        try {
            second = Double.parseDouble(secondText);
        }   catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "The second number must only have digits");
            return;
        }

        // Validation!! Division by zero!!
        if (e.getSource() == btnDiv && second == 0) {
            JOptionPane.showMessageDialog(this, "Cannot divide by zero, change the second number");
            return;
        }

        // All input is valid: perform the chosen operation
        double result = 0;
        if (e.getSource() == btnAdd) {
            result = first + second;
        } else if (e.getSource() == btnSub) {
            result = first - second;
        } else if (e.getSource() == btnMul) {
            result = first * second;
        } else if (e.getSource() == btnDiv) {
            result = first / second;
        } else if (e.getSource() == btnRem) {
            result = -first % second;
        }

        // Format the result to remove floating-point noise and trailing zeros
        DecimalFormat formatter = new DecimalFormat("#.##########");
        txtResult.setText(formatter.format(result));

        // Display the calculated result in the result field
        txtResult.setText(String.valueOf(result));
    }

    // Main driver to launch calculator window on the Swing event thread
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MiniCalculator());
    }
}