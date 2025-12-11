import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Collections;
import java.util.LinkedList;

public class Griffin_SLO5 extends JFrame {

    private JTextField inputField;
    private JTextArea displayArea;

    private LinkedList<Integer> numbers = new LinkedList<>();
    private LinkedList<Integer> originalOrder = new LinkedList<>();

    public Griffin_SLO5() {
        super("Number Manager");

        inputField = new JTextField(10);
        JButton addButton = new JButton("Add");
        JButton sortButton = new JButton("Sort");
        JButton shuffleButton = new JButton("Shuffle");
        JButton reverseButton = new JButton("Reverse");
        JButton originalButton = new JButton("Show Original");

        displayArea = new JTextArea(12, 30);
        displayArea.setEditable(false);

        JPanel topPanel = new JPanel();
        topPanel.add(new JLabel("Enter Number:"));
        topPanel.add(inputField);
        topPanel.add(addButton);

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(sortButton);
        buttonPanel.add(shuffleButton);
        buttonPanel.add(reverseButton);
        buttonPanel.add(originalButton);

        setLayout(new BorderLayout());
        add(topPanel, BorderLayout.NORTH);
        add(new JScrollPane(displayArea), BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        // ADD BUTTON
        addButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String text = inputField.getText().trim();
                if (text.isEmpty()) return;

                try {
                    int num = Integer.parseInt(text);

                    if (!numbers.contains(num)) {
                        numbers.add(num);
                        originalOrder.add(num);
                        updateDisplay(numbers);
                    } else {
                        JOptionPane.showMessageDialog(null,
                                "Duplicate number ignored.",
                                "Duplicate",
                                JOptionPane.WARNING_MESSAGE);
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(null,
                            "Please enter a valid integer.",
                            "Error",
                            JOptionPane.ERROR_MESSAGE);
                }
                inputField.setText("");
            }
        });

        // SORT BUTTON
        sortButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                LinkedList<Integer> sorted = new LinkedList<>(numbers);
                Collections.sort(sorted);
                updateDisplay(sorted);
            }
        });

        // SHUFFLE BUTTON
        shuffleButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                LinkedList<Integer> shuffled = new LinkedList<>(numbers);
                Collections.shuffle(shuffled);
                updateDisplay(shuffled);
            }
        });

        // REVERSE BUTTON
        reverseButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                LinkedList<Integer> reversed = new LinkedList<>(numbers);
                Collections.reverse(reversed);
                updateDisplay(reversed);
            }
        });

        // SHOW ORIGINAL ORDER
        originalButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                updateDisplay(originalOrder);
            }
        });

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void updateDisplay(LinkedList<Integer> list) {
        displayArea.setText("");
        for (int n : list) {
            displayArea.append(n + "\n");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new Griffin_SLO5();
            }
        });
    }
}
