
package possystem;


import javax.swing.*;
import java.awt.*;

public class POSWindow extends JFrame {

    public POSWindow() {

        setTitle("POS System");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JLabel heading = new JLabel("POINT OF SALE SYSTEM");
        heading.setFont(new Font("Arial", Font.BOLD, 24));
        heading.setHorizontalAlignment(JLabel.CENTER);

        JButton productsButton = new JButton("View Products");
        JButton salesButton = new JButton("Make Sale");
        JButton exitButton = new JButton("Exit");

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(3, 1, 10, 10));

        panel.add(productsButton);
        panel.add(salesButton);
        panel.add(exitButton);
        
        productsButton.addActionListener(e -> {
    String products = "AVAILABLE PRODUCTS\n\n";

    products += "Coca Cola - KSh 60 - Stock: 20\n";
    products += "Bread - KSh 70 - Stock: 15\n";
    products += "Milk - KSh 65 - Stock: 10\n";

    JOptionPane.showMessageDialog(this, products,
            "View Products", JOptionPane.INFORMATION_MESSAGE);
});

        add(heading, BorderLayout.NORTH);
        add(panel, BorderLayout.CENTER);

        exitButton.addActionListener(e -> System.exit(0));

        productsButton.addActionListener(e ->
            JOptionPane.showMessageDialog(this,
                "Coca Cola - KSh 60\nBread - KSh 70\nMilk - KSh 65")
        );

       salesButton.addActionListener(e -> {
    SalesWindow salesWindow = new SalesWindow();
    salesWindow.setVisible(true);
});
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new POSWindow().setVisible(true);
        });
    }
}
