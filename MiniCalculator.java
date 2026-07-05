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
}