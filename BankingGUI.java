
import javax.swing.*;
import java.awt.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

class BankAccount {
    private String name;
    private String accountNumber;
    private double balance;

    public BankAccount(String name, String accountNumber,
                       double balance) {
        this.name = name;
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    public String getName() {
        return name;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        balance += amount;
    }

    public boolean withdraw(double amount) {
        if (amount <= 0 || amount > balance) {
            return false;
        }
        balance -= amount;
        return true;
    }
}

public class BankingGUI extends JFrame {

    private BankAccount account;
    private JLabel balanceLabel;
    private JTextArea historyArea;

    public BankingGUI() {
        account = new BankAccount(
            "Tejaswini Shinde", "BA1001", 10000
        );

        setTitle("Banking Management System");
        setSize(650, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // Header
        JLabel heading = new JLabel(
            "BANKING MANAGEMENT SYSTEM",
            SwingConstants.CENTER
        );
        heading.setFont(new Font("Arial", Font.BOLD, 24));
        heading.setForeground(Color.WHITE);
        heading.setBackground(new Color(25, 65, 110));
        heading.setOpaque(true);
        heading.setBorder(
            BorderFactory.createEmptyBorder(20, 10, 20, 10)
        );
        add(heading, BorderLayout.NORTH);

        // Account details
        JPanel detailsPanel = new JPanel(
            new GridLayout(3, 1, 5, 5)
        );
        detailsPanel.setBorder(
            BorderFactory.createTitledBorder("Account Details")
        );

        detailsPanel.add(new JLabel(
            "Account Holder: " + account.getName()
        ));
        detailsPanel.add(new JLabel(
            "Account Number: " + account.getAccountNumber()
        ));

        balanceLabel = new JLabel();
        balanceLabel.setFont(new Font("Arial", Font.BOLD, 17));
        balanceLabel.setForeground(new Color(0, 120, 50));
        detailsPanel.add(balanceLabel);
        updateBalance();

        // Buttons
        JPanel buttonPanel = new JPanel(
            new GridLayout(1, 3, 10, 10)
        );

        JButton depositButton = new JButton("Deposit");
        JButton withdrawButton = new JButton("Withdraw");
        JButton balanceButton = new JButton("Check Balance");

        buttonPanel.add(depositButton);
        buttonPanel.add(withdrawButton);
        buttonPanel.add(balanceButton);

        depositButton.addActionListener(e -> depositMoney());
        withdrawButton.addActionListener(e -> withdrawMoney());

        balanceButton.addActionListener(e ->
            JOptionPane.showMessageDialog(
                this,
                "Available Balance: Rs. " + account.getBalance()
            )
        );

        // Transaction History
        historyArea = new JTextArea(10, 40);
        historyArea.setEditable(false);
        historyArea.setFont(new Font("Monospaced", Font.PLAIN, 13));

        JScrollPane scrollPane =
            new JScrollPane(historyArea);

        JPanel historyPanel = new JPanel(new BorderLayout());
        historyPanel.setBorder(
            BorderFactory.createTitledBorder("Transaction History")
        );
        historyPanel.add(scrollPane, BorderLayout.CENTER);

        // Main content
        JPanel centerPanel = new JPanel(new BorderLayout(10, 15));
        centerPanel.setBorder(
            BorderFactory.createEmptyBorder(15, 15, 15, 15)
        );

        centerPanel.add(detailsPanel, BorderLayout.NORTH);
        centerPanel.add(buttonPanel, BorderLayout.CENTER);
        centerPanel.add(historyPanel, BorderLayout.SOUTH);

        add(centerPanel, BorderLayout.CENTER);

        JLabel footer = new JLabel(
            "Developed using Java Swing | CIE-2 Activity-6",
            SwingConstants.CENTER
        );
        footer.setBorder(
            BorderFactory.createEmptyBorder(10, 5, 10, 5)
        );
        add(footer, BorderLayout.SOUTH);

        addHistory("Account opened with Rs. 10000");
    }

    private void updateBalance() {
        balanceLabel.setText(
            "Current Balance: Rs. " + account.getBalance()
        );
    }

    private void addHistory(String message) {
        String time = LocalDateTime.now().format(
            DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss")
        );

        historyArea.append(time + " - " + message + "\n");
    }

    private void depositMoney() {
        String input = JOptionPane.showInputDialog(
            this, "Enter deposit amount:"
        );

        if (input == null) return;

        try {
            double amount = Double.parseDouble(input);

            if (amount <= 0) {
                JOptionPane.showMessageDialog(
                    this, "Enter a valid positive amount!"
                );
                return;
            }

            account.deposit(amount);
            updateBalance();
            addHistory("Deposited Rs. " + amount);

            JOptionPane.showMessageDialog(
                this, "Money deposited successfully!"
            );

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(
                this, "Please enter a valid number!"
            );
        }
    }

    private void withdrawMoney() {
        String input = JOptionPane.showInputDialog(
            this, "Enter withdrawal amount:"
        );

        if (input == null) return;

        try {
            double amount = Double.parseDouble(input);

            if (account.withdraw(amount)) {
                updateBalance();
                addHistory("Withdrawn Rs. " + amount);

                JOptionPane.showMessageDialog(
                    this, "Withdrawal successful!"
                );
            } else {
                JOptionPane.showMessageDialog(
                    this, "Insufficient balance or invalid amount!"
                );
            }

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(
                this, "Please enter a valid number!"
            );
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            BankingGUI app = new BankingGUI();
            app.setVisible(true);
        });
    }
}
