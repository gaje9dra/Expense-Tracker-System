import javax.swing.*;
import java.awt.event.*;
import java.util.ArrayList;

class Expense {
    double amount;
    String category;
    String note;

    Expense(double amount, String category, String note) {
        this.amount = amount;
        this.category = category;
        this.note = note;
    }
}

public class ExpenseTrackerGUI extends JFrame implements ActionListener {

    JTextField amountField, noteField;
    JComboBox<String> categoryBox;
    JTextArea displayArea;
    JButton addBtn, viewBtn, totalBtn;

    ArrayList<Expense> expenses = new ArrayList<>();

    ExpenseTrackerGUI() {
        setTitle("Expense Tracker");
        setSize(500, 450);
        setLayout(null);

        JLabel amountLabel = new JLabel("Amount:");
        amountLabel.setBounds(30, 30, 100, 25);
        add(amountLabel);

        amountField = new JTextField();
        amountField.setBounds(130, 30, 150, 25);
        add(amountField);

        JLabel categoryLabel = new JLabel("Category:");
        categoryLabel.setBounds(30, 70, 100, 25);
        add(categoryLabel);

        String[] categories = {"Food", "Travel", "Shopping", "Bills", "Other"};
        categoryBox = new JComboBox<>(categories);
        categoryBox.setBounds(130, 70, 150, 25);
        add(categoryBox);

        JLabel noteLabel = new JLabel("Note:");
        noteLabel.setBounds(30, 110, 100, 25);
        add(noteLabel);

        noteField = new JTextField();
        noteField.setBounds(130, 110, 150, 25);
        add(noteField);

        addBtn = new JButton("Add Expense");
        addBtn.setBounds(320, 30, 140, 30);
        add(addBtn);

        viewBtn = new JButton("View Expenses");
        viewBtn.setBounds(320, 70, 140, 30);
        add(viewBtn);

        totalBtn = new JButton("Total Expense");
        totalBtn.setBounds(320, 110, 140, 30);
        add(totalBtn);

        displayArea = new JTextArea();
        displayArea.setBounds(30, 160, 430, 230);
        add(displayArea);

        addBtn.addActionListener(this);
        viewBtn.addActionListener(this);
        totalBtn.addActionListener(this);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == addBtn) {
            try {
                double amount = Double.parseDouble(amountField.getText());
                String category = categoryBox.getSelectedItem().toString();
                String note = noteField.getText();

                expenses.add(new Expense(amount, category, note));

                amountField.setText("");
                noteField.setText("");

                JOptionPane.showMessageDialog(this, "Expense Added");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Enter valid amount");
            }
        }

        if (e.getSource() == viewBtn) {
            displayArea.setText("");
            for (Expense exp : expenses) {
                displayArea.append(
                    exp.category + " | ₹" + exp.amount + " | " + exp.note + "\n"
                );
            }
        }

        if (e.getSource() == totalBtn) {
            double total = 0;
            for (Expense exp : expenses) {
                total += exp.amount;
            }
            JOptionPane.showMessageDialog(this, "Total Expense: ₹" + total);
        }
    }

    public static void main(String[] args) {
        new ExpenseTrackerGUI();
    }
}
