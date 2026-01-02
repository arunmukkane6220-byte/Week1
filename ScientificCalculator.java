import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class ScientificCalculator extends JFrame implements ActionListener {

    JTextField display;
    double num1 = 0, lastAnswer = 0;
    String operator = "";

    public ScientificCalculator() {

        setTitle("Scientific Calculator");
        setSize(450, 550);
        setLayout(new BorderLayout());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        display = new JTextField();
        display.setFont(new Font("Consolas", Font.BOLD, 26));
        display.setEditable(false);
        display.setHorizontalAlignment(JTextField.RIGHT);
        display.setBackground(Color.BLACK);
        display.setForeground(Color.GREEN);
        add(display, BorderLayout.NORTH);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(7, 5, 5, 5));
        panel.setBackground(Color.DARK_GRAY);

        String[] buttons = {
            "sin", "cos", "tan", "log", "ln",
            "xʸ", "x²", "√", "n!", "1/x",
            "π", "e", "%", "ANS", "C",
            "7", "8", "9", "/", "⌫",
            "4", "5", "6", "*", "±",
            "1", "2", "3", "-", "",
            "0", ".", "=", "+", ""
        };

        for (String text : buttons) {
            if (!text.equals("")) {
                JButton btn = new JButton(text);
                btn.setFont(new Font("Arial", Font.BOLD, 14));
                btn.addActionListener(this);

                if (text.matches("[0-9.]"))
                    btn.setBackground(Color.WHITE);
                else if (text.equals("C")) {
                    btn.setBackground(Color.RED);
                    btn.setForeground(Color.WHITE);
                }
                else if (text.equals("="))
                    btn.setBackground(Color.GREEN);
                else if (text.matches("[+\\-*/]"))
                    btn.setBackground(Color.ORANGE);
                else
                    btn.setBackground(new Color(173, 216, 230));

                panel.add(btn);
            } else panel.add(new JLabel());
        }

        add(panel, BorderLayout.CENTER);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        String cmd = e.getActionCommand();

        try {
            if (cmd.matches("[0-9.]")) {
                display.setText(display.getText() + cmd);
            }

            else if (cmd.matches("[+\\-*/]|xʸ")) {
                num1 = Double.parseDouble(display.getText());
                operator = cmd;
                display.setText("");
            }

            else if (cmd.equals("=")) {
                double num2 = Double.parseDouble(display.getText());
                double result = 0;

                switch (operator) {
                    case "+": result = num1 + num2; break;
                    case "-": result = num1 - num2; break;
                    case "*": result = num1 * num2; break;
                    case "/": result = num1 / num2; break;
                    case "xʸ": result = Math.pow(num1, num2); break;
                }
                display.setText(String.valueOf(result));
                lastAnswer = result;
            }

            else if (cmd.equals("sin"))
                display.setText("" + Math.sin(Math.toRadians(Double.parseDouble(display.getText()))));

            else if (cmd.equals("cos"))
                display.setText("" + Math.cos(Math.toRadians(Double.parseDouble(display.getText()))));

            else if (cmd.equals("tan"))
                display.setText("" + Math.tan(Math.toRadians(Double.parseDouble(display.getText()))));

            else if (cmd.equals("log"))
                display.setText("" + Math.log10(Double.parseDouble(display.getText())));

            else if (cmd.equals("ln"))
                display.setText("" + Math.log(Double.parseDouble(display.getText())));

            else if (cmd.equals("√"))
                display.setText("" + Math.sqrt(Double.parseDouble(display.getText())));

            else if (cmd.equals("x²")) {
                double x = Double.parseDouble(display.getText());
                display.setText("" + (x * x));
            }

            else if (cmd.equals("1/x"))
                display.setText("" + (1 / Double.parseDouble(display.getText())));

            else if (cmd.equals("n!")) {
                int n = Integer.parseInt(display.getText());
                int fact = 1;
                for (int i = 1; i <= n; i++) fact *= i;
                display.setText("" + fact);
            }

            else if (cmd.equals("π"))
                display.setText("" + Math.PI);

            else if (cmd.equals("e"))
                display.setText("" + Math.E);

            else if (cmd.equals("ANS"))
                display.setText("" + lastAnswer);

            else if (cmd.equals("±")) {
                double x = Double.parseDouble(display.getText());
                display.setText("" + (-x));
            }

            else if (cmd.equals("⌫")) {
                String s = display.getText();
                if (!s.isEmpty())
                    display.setText(s.substring(0, s.length() - 1));
            }

            else if (cmd.equals("C")) {
                display.setText("");
                operator = "";
                num1 = 0;
            }

        } catch (Exception ex) {
            display.setText("Error");
        }
    }

    public static void main(String[] args) {
        new ScientificCalculator();
    }
}
