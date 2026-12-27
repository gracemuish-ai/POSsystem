
package possystem;

import javax.swing.*;
import java.awt.*;

public class SalesWindow extends JFrame {

    public SalesWindow() {
        setTitle("Make Sale");
        setSize(450, 400);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        
        Product P1 = new Product(1, "Coca Cola", 60, 20);
        Product P2 = new Product(2, "Bread", 70, 15);
        Product P3 = new Product(3, "Milk", 65, 10);

        JLabel heading = new JLabel("MAKE A SALE");
        heading.setFont(new Font("Arial", Font.BOLD, 22));

        JLabel colaLabel = new JLabel("Coca Cola (KSh 60):");
        JTextField colaField = new JTextField("0");

        JLabel breadLabel = new JLabel("Bread (KSh 70):");
        JTextField breadField = new JTextField("0");

        JLabel milkLabel = new JLabel("Milk (KSh 65):");
        JTextField milkField = new JTextField("0");

        JLabel paymentLabel = new JLabel("Amount Paid (KSh):");
        JTextField paymentField = new JTextField("0");

        JButton totalButton = new JButton("Calculate Total");
        JButton payButton = new JButton("Pay");
        JButton backButton = new JButton("Close");

     JPanel panel = new JPanel(new GridLayout(0, 2, 10, 10));

        panel.add(colaLabel);
        panel.add(colaField);
        panel.add(breadLabel);
        panel.add(breadField);
        panel.add(milkLabel);
        panel.add(milkField);
        panel.add(paymentLabel);
        panel.add(paymentField);
        panel.add(totalButton);
        panel.add(payButton);
        panel.add(backButton);

        add(heading, BorderLayout.NORTH);
        add(panel, BorderLayout.CENTER);

        final double[] totalAmount = {0};
        final boolean[] salePaid = {false};

        totalButton.addActionListener(e -> {
          try {
    int cola = Integer.parseInt(colaField.getText());
    int bread = Integer.parseInt(breadField.getText());
    int milk = Integer.parseInt(milkField.getText());

    if (cola < 0 || bread < 0 || milk < 0) {
        JOptionPane.showMessageDialog(this,
                "Quantities cannot be negative.");
        return;
    }

    if (cola > P1.stock || bread > P2.stock || milk > P3.stock) {
        JOptionPane.showMessageDialog(this,
                "Not enough stock available!");
        return;
    }

                totalAmount[0] =
                        (cola * 60) + (bread * 70) + (milk * 65);

                JOptionPane.showMessageDialog(this,
                        "Total Amount: KSh " + totalAmount[0]);

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this,
                        "Enter whole numbers for quantities.");
            }
        });

        payButton.addActionListener(e -> {
            try {
                double paid =
                        Double.parseDouble(paymentField.getText());
                if (totalAmount[0] == 0) {
    JOptionPane.showMessageDialog(this,
            "Please calculate the total first.");
    return;
}
                if (salePaid[0]) {
    JOptionPane.showMessageDialog(this,
            "This sale has already been paid for.");
    return;
}

                if (paid < 0) {
                    JOptionPane.showMessageDialog(this,
                            "Payment cannot be negative.");
                    return;
                }

                if (paid < totalAmount[0]) {
                    JOptionPane.showMessageDialog(this,
                            "Insufficient payment!\nBalance: KSh "
                            + (totalAmount[0] - paid));
                } else {
                    double change = paid - totalAmount[0];
                    
                    P1.stock = P1.stock - Integer.parseInt(colaField.getText());
                    P2.stock = P2.stock - Integer.parseInt(breadField.getText());
                    P3.stock = P3.stock - Integer.parseInt(milkField.getText());
                    
                    salePaid[0] = true;

String message = "========== DEEP CORE POS ==========\n";
message += "          SALES RECEIPT\n";
message += "-----------------------------------\n";

message += "Coca Cola  x " + colaField.getText()
        + " @ KSh 60 = KSh "
        + (Integer.parseInt(colaField.getText()) * 60) + "\n";

message += "Bread      x " + breadField.getText()
        + " @ KSh 70 = KSh "
        + (Integer.parseInt(breadField.getText()) * 70) + "\n";

message += "Milk       x " + milkField.getText()
        + " @ KSh 65 = KSh "
        + (Integer.parseInt(milkField.getText()) * 65) + "\n";

message += "-----------------------------------\n";
message += "Total: KSh " + totalAmount[0] + "\n";
message += "Paid:  KSh " + paid + "\n";
message += "Change: KSh " + change + "\n";
message += "-----------------------------------\n";
message += "     Thank you for shopping!";

JOptionPane.showMessageDialog(this, message,
        "Sales Receipt", JOptionPane.INFORMATION_MESSAGE);
                }

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this,
                        "Enter a valid payment amount.");
            }
        });

        backButton.addActionListener(e -> dispose());
    }
}


