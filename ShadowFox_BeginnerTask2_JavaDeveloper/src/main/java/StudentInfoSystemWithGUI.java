import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

class Student {
    private String id;
    private String name;
    private String course;
    private String grade;

    public Student(String id, String name, String course, String grade) {
        this.id = id;
        this.name = name;
        this.course = course;
        this.grade = grade;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getCourse() { return course; }
    public String getGrade() { return grade; }

    public void setName(String name) { this.name = name; }
    public void setCourse(String course) { this.course = course; }
    public void setGrade(String grade) { this.grade = grade; }
}

public class StudentInfoSystemWithGUI extends JFrame {

    private JTextField idField, nameField, courseField, gradeField;
    private JTable table;
    private DefaultTableModel model;

    private ArrayList<Student> students = new ArrayList<>();

    public StudentInfoSystemWithGUI() {

        // -------- GUI THEME --------
        setTitle("Modern Student Management System");
        setSize(900, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        setLocationRelativeTo(null);

        // Background color
        getContentPane().setBackground(new Color(240, 243, 245));  // light gray modern

        // Top Form Panel
        JPanel formPanel = new JPanel(new GridLayout(2, 4, 10, 10));
        formPanel.setBackground(new Color(240, 243, 245));
        formPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 10, 20));

        idField = styledTextField();
        nameField = styledTextField();
        courseField = styledTextField();
        gradeField = styledTextField();

        formPanel.add(new JLabel("Student ID:"));
        formPanel.add(idField);
        formPanel.add(new JLabel("Name:"));
        formPanel.add(nameField);
        formPanel.add(new JLabel("Course:"));
        formPanel.add(courseField);
        formPanel.add(new JLabel("Grade:"));
        formPanel.add(gradeField);

        // Buttons Panel
        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(new Color(240, 243, 245));

        JButton addBtn = styledButton("Add", new Color(46, 204, 113));
        JButton updateBtn = styledButton("Update", new Color(52, 152, 219));
        JButton deleteBtn = styledButton("Delete", new Color(231, 76, 60));
        JButton clearBtn = styledButton("Clear", new Color(155, 89, 182));

        buttonPanel.add(addBtn);
        buttonPanel.add(updateBtn);
        buttonPanel.add(deleteBtn);
        buttonPanel.add(clearBtn);

        // Table
        model = new DefaultTableModel(new String[]{"ID", "Name", "Course", "Grade"}, 0);
        table = new JTable(model);

        // Row height smaller
        table.setRowHeight(25);

        // Column width smaller
        table.getColumnModel().getColumn(0).setPreferredWidth(60);
        table.getColumnModel().getColumn(1).setPreferredWidth(120);
        table.getColumnModel().getColumn(2).setPreferredWidth(100);
        table.getColumnModel().getColumn(3).setPreferredWidth(60);

        // Modern table header color
        JTableHeader header = table.getTableHeader();
        header.setBackground(new Color(52, 73, 94));
        header.setForeground(Color.WHITE);
        header.setFont(new Font("Segoe UI", Font.BOLD, 14));

        // Center align table cells
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(JLabel.CENTER);
        for (int i = 0; i < table.getColumnCount(); i++) {
            table.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
        }

        JScrollPane tablePane = new JScrollPane(table);
        tablePane.setBorder(BorderFactory.createEmptyBorder(10, 20, 20, 20));

        // Add components
        add(formPanel, BorderLayout.NORTH);
        add(buttonPanel, BorderLayout.CENTER);
        add(tablePane, BorderLayout.SOUTH);

        // ---------------- Events ----------------

        // Add Student
        addBtn.addActionListener(e -> {
            if (fieldsEmpty()) {
                showError("Please fill all fields!");
                return;
            }

            Student student = new Student(
                    idField.getText(),
                    nameField.getText(),
                    courseField.getText(),
                    gradeField.getText()
            );

            students.add(student);
            model.addRow(new Object[]{
                    student.getId(),
                    student.getName(),
                    student.getCourse(),
                    student.getGrade()
            });

            clearFields();
        });

        // Update
        updateBtn.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row == -1) {
                showError("Select a row to update!");
                return;
            }

            Student student = students.get(row);
            student.setName(nameField.getText());
            student.setCourse(courseField.getText());
            student.setGrade(gradeField.getText());

            model.setValueAt(student.getId(), row, 0);
            model.setValueAt(student.getName(), row, 1);
            model.setValueAt(student.getCourse(), row, 2);
            model.setValueAt(student.getGrade(), row, 3);

            clearFields();
        });

        // Delete
        deleteBtn.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row == -1) {
                showError("Select a row to delete!");
                return;
            }
            students.remove(row);
            model.removeRow(row);
        });

        // Clear fields
        clearBtn.addActionListener(e -> clearFields());

        // Click row → fill fields
        table.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int row = table.getSelectedRow();
                idField.setText(model.getValueAt(row, 0).toString());
                nameField.setText(model.getValueAt(row, 1).toString());
                courseField.setText(model.getValueAt(row, 2).toString());
                gradeField.setText(model.getValueAt(row, 3).toString());
            }
        });
    }

    // -------- Helpers --------

    private JTextField styledTextField() {
        JTextField tf = new JTextField();
        tf.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(180, 180, 180), 1),
                BorderFactory.createEmptyBorder(5, 8, 5, 8)
        ));
        return tf;
    }

    private JButton styledButton(String text, Color bgColor) {
        JButton btn = new JButton(text);
        btn.setForeground(Color.WHITE);
        btn.setBackground(bgColor);
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createEmptyBorder(8, 15, 8, 15));
        btn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        return btn;
    }

    private boolean fieldsEmpty() {
        return idField.getText().isEmpty() ||
                nameField.getText().isEmpty() ||
                courseField.getText().isEmpty() ||
                gradeField.getText().isEmpty();
    }

    private void showError(String msg) {
        JOptionPane.showMessageDialog(this, msg, "Error", JOptionPane.ERROR_MESSAGE);
    }

    private void clearFields() {
        idField.setText("");
        nameField.setText("");
        courseField.setText("");
        gradeField.setText("");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new StudentInfoSystemWithGUI().setVisible(true));
    }
}
