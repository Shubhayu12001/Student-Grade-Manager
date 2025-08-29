import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

class Student {
    private String name;
    private int grade;

    public Student(String name, int grade) {
        this.name = name;
        this.grade = grade;
    }

    public String getName() { return name; }
    public int getGrade() { return grade; }
}

public class StudentGradeManagerGUI extends JFrame implements ActionListener {

    private JTextField nameField, gradeField;
    private JTextArea reportArea;
    private JButton addButton, showButton;
    private ArrayList<Student> students;

    public StudentGradeManagerGUI() {
        setTitle("Student Grade Manager");
        setSize(500, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        students = new ArrayList<>();

        // --- Input Panel ---
        JPanel inputPanel = new JPanel(new GridLayout(3, 2, 10, 10));
        inputPanel.setBorder(BorderFactory.createTitledBorder("Add Student"));

        inputPanel.add(new JLabel("Student Name:"));
        nameField = new JTextField();
        inputPanel.add(nameField);

        inputPanel.add(new JLabel("Grade (0-100):"));
        gradeField = new JTextField();
        inputPanel.add(gradeField);

        addButton = new JButton("Add Student");
        addButton.addActionListener(this);
        inputPanel.add(addButton);

        showButton = new JButton("Show Report");
        showButton.addActionListener(this);
        inputPanel.add(showButton);

        // --- Report Area ---
        reportArea = new JTextArea();
        reportArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(reportArea);

        // Add components to frame
        add(inputPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == addButton) {
            String name = nameField.getText().trim();
            String gradeText = gradeField.getText().trim();

            if (name.isEmpty() || gradeText.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter both name and grade.");
                return;
            }

            try {
                int grade = Integer.parseInt(gradeText);
                if (grade < 0 || grade > 100) {
                    JOptionPane.showMessageDialog(this, "Grade must be between 0 and 100.");
                    return;
                }
                students.add(new Student(name, grade));
                JOptionPane.showMessageDialog(this, "Student added successfully!");

                // Clear input fields
                nameField.setText("");
                gradeField.setText("");

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Please enter a valid number for grade.");
            }

        } else if (e.getSource() == showButton) {
            if (students.isEmpty()) {
                reportArea.setText("No student data available.\n");
                return;
            }

            StringBuilder report = new StringBuilder("===== Student Report =====\n");
            int total = 0, highest = Integer.MIN_VALUE, lowest = Integer.MAX_VALUE;
            String topStudent = "", lowStudent = "";

            for (Student s : students) {
                report.append(s.getName()).append(" - Grade: ").append(s.getGrade()).append("\n");
                total += s.getGrade();
                if (s.getGrade() > highest) {
                    highest = s.getGrade();
                    topStudent = s.getName();
                }
                if (s.getGrade() < lowest) {
                    lowest = s.getGrade();
                    lowStudent = s.getName();
                }
            }

            double average = (double) total / students.size();
            report.append("\n-------------------------\n");
            report.append("Average Grade: ").append(String.format("%.2f", average)).append("\n");
            report.append("Highest Grade: ").append(highest).append(" (").append(topStudent).append(")\n");
            report.append("Lowest Grade: ").append(lowest).append(" (").append(lowStudent).append(")\n");

            reportArea.setText(report.toString());
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new StudentGradeManagerGUI().setVisible(true);
        });
    }
}
