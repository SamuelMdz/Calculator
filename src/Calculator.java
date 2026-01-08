
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Calculator implements ActionListener {

    JFrame frame;
    JTextField textField;
    JButton[] numberButtons = new JButton[10];

    JButton addButton, subButton, mulButton, divButton;
    JButton decButton, equButton, delButton, clrButton;

    JPanel panel;

    Font myFont = new Font("Ink Free", Font.BOLD, 30);

    double num1 = 0, num2 = 0, result = 0;
    char operator = '\0';

    Calculator() {
        frame = new JFrame("Calculator");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(450, 550);
        frame.setLayout(null);
        frame.setResizable(false);

        textField = new JTextField();
        textField.setBounds(50, 25, 300, 50);
        textField.setFont(myFont);
        textField.setEditable(false);

        addButton = new JButton("+");
        subButton = new JButton("-");
        mulButton = new JButton("*");
        divButton = new JButton("/");
        equButton = new JButton("=");
        decButton = new JButton(".");
        clrButton = new JButton("Clear");
        delButton = new JButton("Delete");

        // Number buttons + listener
        for (int i = 0; i < 10; i++) {
            numberButtons[i] = new JButton(String.valueOf(i));
            numberButtons[i].setFont(myFont);
            numberButtons[i].setFocusable(false);
            numberButtons[i].addActionListener(this);
        }

        // Function buttons + listener (SOLO botones, nada de arrays aquí)
        JButton[] functionButtons = { addButton, subButton, mulButton, divButton, decButton, equButton, clrButton, delButton };
        for (JButton button : functionButtons) {
            button.setFont(myFont);
            button.setFocusable(false);
            button.addActionListener(this);
        }

        // Panel 4x4 = 16 componentes
        panel = new JPanel();
        panel.setBounds(50, 100, 300, 300);
        panel.setLayout(new GridLayout(4, 4, 10, 10));

        // Layout (16 botones)
        panel.add(numberButtons[1]);
        panel.add(numberButtons[2]);
        panel.add(numberButtons[3]);
        panel.add(addButton);

        panel.add(numberButtons[4]);
        panel.add(numberButtons[5]);
        panel.add(numberButtons[6]);
        panel.add(subButton);

        panel.add(numberButtons[7]);
        panel.add(numberButtons[8]);
        panel.add(numberButtons[9]);
        panel.add(mulButton);

        panel.add(decButton);
        panel.add(numberButtons[0]);
        panel.add(equButton);
        panel.add(divButton);

        // Clear/Delete abajo (FUERA del panel)
        delButton.setBounds(50, 430, 145, 50);
        clrButton.setBounds(205, 430, 145, 50);

        frame.add(textField);
        frame.add(panel);
        frame.add(delButton);
        frame.add(clrButton);

        frame.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        // numbers
        for (int i = 0; i < 10; i++) {
            if (e.getSource() == numberButtons[i]) {
                textField.setText(textField.getText() + i);
                return;
            }
        }

        // decimal (evita ..)
        if (e.getSource() == decButton) {
            if (!textField.getText().contains(".")) {
                if (textField.getText().isEmpty()) textField.setText("0");
                textField.setText(textField.getText() + ".");
            }
            return;
        }

        // clear
        if (e.getSource() == clrButton) {
            textField.setText("");
            num1 = num2 = result = 0;
            operator = '\0';
            return;
        }

        // delete (borra 1 char)
        if (e.getSource() == delButton) {
            String t = textField.getText();
            if (!t.isEmpty()) textField.setText(t.substring(0, t.length() - 1));
            return;
        }

        // operators
        if (e.getSource() == addButton || e.getSource() == subButton ||
                e.getSource() == mulButton || e.getSource() == divButton) {

            if (textField.getText().isEmpty()) return;

            num1 = Double.parseDouble(textField.getText());
            operator = ((JButton) e.getSource()).getText().charAt(0);
            textField.setText("");
            return;
        }

        // equals
        if (e.getSource() == equButton) {
            if (operator == '\0' || textField.getText().isEmpty()) return;

            num2 = Double.parseDouble(textField.getText());

            switch (operator) {
                case '+': result = num1 + num2; break;
                case '-': result = num1 - num2; break;
                case '*': result = num1 * num2; break;
                case '/':
                    if (num2 == 0) {
                        textField.setText("Error");
                        operator = '\0';
                        return;
                    }
                    result = num1 / num2;
                    break;
            }

            textField.setText(String.valueOf(result));
            num1 = result;   // para seguir operando con el resultado
            operator = '\0';
        }
    }

    public static void main(String[] args) {
        new Calculator();
    }
}
