import java.awt.*;
import java.util.ArrayList;
import javax.swing.*;

class Student {
    String name;
    double grade;

    Student(String name, double grade) {
        this.name = name;
        this.grade = grade;
    }
}

public class StudentGradeTrackerGUI extends JFrame {
    private JTextField nameField, gradeField;
    private JTextArea outputArea;
    private ArrayList<Student> studentList;

    public StudentGradeTrackerGUI() {
        setTitle("📚 Student Grade Tracker - Radhika Jadhav");
        setSize(600, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Center window
        setLayout(new BorderLayout(10, 10));

        studentList = new ArrayList<>();

        // === Header ===
        JLabel header = new JLabel("Student Grade Tracker", SwingConstants.CENTER);
        header.setFont(new Font("Segoe UI", Font.BOLD, 22));
        header.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        add(header, BorderLayout.NORTH);

        // === Input Panel ===
        JPanel inputPanel = new JPanel(new GridLayout(3, 2, 10, 10));
        inputPanel.setBorder(BorderFactory.createTitledBorder("Enter Student Details"));

        inputPanel.add(new JLabel("Name (letters only):"));
        nameField = new JTextField();
        inputPanel.add(nameField);

        inputPanel.add(new JLabel("Grade (0 - 100):"));
        gradeField = new JTextField();
        inputPanel.add(gradeField);

        JButton addButton = new JButton("➕ Add Student");
        JButton summaryButton = new JButton("📊 Show Summary");

        inputPanel.add(addButton);
        inputPanel.add(summaryButton);

        add(inputPanel, BorderLayout.WEST);

        // === Output Area ===
        outputArea = new JTextArea();
        outputArea.setFont(new Font("Consolas", Font.PLAIN, 14));
        outputArea.setEditable(false);
        outputArea.setBorder(BorderFactory.createTitledBorder("Student Summary Report"));

        JScrollPane scrollPane = new JScrollPane(outputArea);
        add(scrollPane, BorderLayout.CENTER);

        // === Actions ===
        addButton.addActionListener(e -> addStudent());
        summaryButton.addActionListener(e -> showSummary());
    }

    private void addStudent() {
        String name = nameField.getText().trim();
        String gradeText = gradeField.getText().trim();

        if (!name.matches("[a-zA-Z ]+")) {
            JOptionPane.showMessageDialog(this, "Name must contain only letters.", "Invalid Name", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            double grade = Double.parseDouble(gradeText);
            if (grade < 0 || grade > 100) {
                throw new NumberFormatException();
            }

            studentList.add(new Student(name, grade));
            outputArea.append("✅ Added: " + name + " - " + grade + "\n");

            nameField.setText("");
            gradeField.setText("");
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Please enter a valid grade between 0 and 100.", "Invalid Grade", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void showSummary() {
        if (studentList.isEmpty()) {
            outputArea.append("⚠️ No student records yet.\n");
            return;
        }

        double total = 0;
        double highest = Double.MIN_VALUE;
        double lowest = Double.MAX_VALUE;
        String topStudent = "", lowStudent = "";

        for (Student s : studentList) {
            total += s.grade;
            if (s.grade > highest) {
                highest = s.grade;
                topStudent = s.name;
            }
            if (s.grade < lowest) {
                lowest = s.grade;
                lowStudent = s.name;
            }
        }

        double average = total / studentList.size();

        outputArea.append("\n📋 === Summary ===\n");
        outputArea.append("👥 Total Students: " + studentList.size() + "\n");
        outputArea.append(String.format("📈 Average Grade: %.2f\n", average));
        outputArea.append(String.format("🏅 Highest Grade: %.2f (%s)\n", highest, topStudent));
        outputArea.append(String.format("📉 Lowest Grade: %.2f (%s)\n", lowest, lowStudent));
        outputArea.append("=========================\n");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            StudentGradeTrackerGUI gui = new StudentGradeTrackerGUI();
            gui.setVisible(true);
        });
    }
}
