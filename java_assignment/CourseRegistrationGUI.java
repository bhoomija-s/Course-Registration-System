import javax.swing.*;
import javax.swing.table.*;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.util.List;

public class CourseRegistrationGUI extends JFrame {
    private CourseManager manager;
    private JTextField txtId, txtName, txtCredits, txtInstructor, txtCapacity, txtSearch;
    private JButton btnAdd, btnUpdate, btnDelete, btnClear, btnSearch, btnSort, btnRegister, btnDrop;
    private JTable table;
    private DefaultTableModel tableModel;

    public CourseRegistrationGUI() {
        manager = new CourseManager();
        setTitle("🎓 Course Registration System - GUI Version");
        setSize(950, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));
        setLocationRelativeTo(null);
        
        // Set overall window background
        getContentPane().setBackground(new Color(240, 248, 255)); // AliceBlue

        // === Top: Input Fields Panel with light blue background ===
        JPanel inputPanel = new JPanel(new GridLayout(3, 4, 10, 10));
        inputPanel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(new Color(0, 102, 204), 2),
            "📝 Course Details", 
            TitledBorder.CENTER, 
            TitledBorder.TOP,
            new Font("Arial", Font.BOLD, 14),
            new Color(0, 102, 204)
        ));
        inputPanel.setBackground(new Color(230, 242, 255));
        
        inputPanel.add(new JLabel("ID:"));
        txtId = new JTextField();
        txtId.setEditable(false);
        txtId.setBackground(new Color(255, 255, 200));
        inputPanel.add(txtId);
        
        inputPanel.add(new JLabel("Name:"));
        txtName = new JTextField();
        inputPanel.add(txtName);
        
        inputPanel.add(new JLabel("Credits:"));
        txtCredits = new JTextField();
        inputPanel.add(txtCredits);
        
        inputPanel.add(new JLabel("Instructor:"));
        txtInstructor = new JTextField();
        inputPanel.add(txtInstructor);
        
        inputPanel.add(new JLabel("Capacity:"));
        txtCapacity = new JTextField();
        inputPanel.add(txtCapacity);
        
        inputPanel.add(new JLabel(""));  // placeholder
        inputPanel.add(new JLabel(""));

        // === Middle: Buttons Panel with colorful buttons ===
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        buttonPanel.setBorder(BorderFactory.createTitledBorder("⚡ Actions"));
        buttonPanel.setBackground(new Color(255, 250, 240)); // FloralWhite
        
        btnAdd = createStyledButton("➕ Add Course", new Color(46, 204, 113));
        btnUpdate = createStyledButton("✏️ Update", new Color(52, 152, 219));
        btnDelete = createStyledButton("🗑️ Delete", new Color(231, 76, 60));
        btnClear = createStyledButton("🧹 Clear", new Color(241, 196, 15));
        btnSearch = createStyledButton("🔍 Search by ID", new Color(155, 89, 182));
        btnSort = createStyledButton("📊 Sort by Credits", new Color(52, 73, 94));
        btnRegister = createStyledButton("✅ Register Student", new Color(46, 204, 113));
        btnDrop = createStyledButton("❌ Drop Student", new Color(230, 126, 34));
        
        buttonPanel.add(btnAdd);
        buttonPanel.add(btnUpdate);
        buttonPanel.add(btnDelete);
        buttonPanel.add(btnClear);
        buttonPanel.add(btnSearch);
        buttonPanel.add(btnSort);
        buttonPanel.add(btnRegister);
        buttonPanel.add(btnDrop);

        // === Search Bar Panel with yellow background ===
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        searchPanel.setBorder(BorderFactory.createTitledBorder("🔎 Search by Keyword"));
        searchPanel.setBackground(new Color(255, 255, 200));
        searchPanel.add(new JLabel("Keyword:"));
        txtSearch = new JTextField(20);
        searchPanel.add(txtSearch);
        JButton btnSearchKeyword = new JButton("Go");
        btnSearchKeyword.setBackground(new Color(52, 152, 219));
        btnSearchKeyword.setForeground(Color.WHITE);
        searchPanel.add(btnSearchKeyword);

        // === Bottom: Table Display with colored header ===
        tableModel = new DefaultTableModel(new String[]{"ID", "Name", "Credits", "Instructor", "Capacity", "Enrolled"}, 0);
        table = new JTable(tableModel);
        
        // Make table header colorful and bold
        JTableHeader header = table.getTableHeader();
        header.setBackground(new Color(0, 102, 204));
        header.setForeground(Color.WHITE);
        header.setFont(new Font("Arial", Font.BOLD, 14));
        header.setPreferredSize(new Dimension(header.getWidth(), 30));
        
        // Alternate row colors
        table.setRowHeight(25);
        table.setFont(new Font("Arial", Font.PLAIN, 12));
        table.setShowGrid(true);
        table.setGridColor(new Color(200, 200, 200));
        
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(new Color(0, 102, 204), 2),
            "📋 Course List",
            TitledBorder.CENTER,
            TitledBorder.TOP,
            new Font("Arial", Font.BOLD, 14),
            new Color(0, 102, 204)
        ));

        // === Assemble Layout ===
        JPanel northPanel = new JPanel(new BorderLayout());
        northPanel.add(inputPanel, BorderLayout.NORTH);
        northPanel.add(buttonPanel, BorderLayout.CENTER);
        northPanel.add(searchPanel, BorderLayout.SOUTH);
        
        add(northPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);

        // === Button Actions (same as before) ===
        btnAdd.addActionListener(e -> addCourse());
        btnUpdate.addActionListener(e -> updateCourse());
        btnDelete.addActionListener(e -> deleteCourse());
        btnClear.addActionListener(e -> clearFields());
        btnSearch.addActionListener(e -> searchById());
        btnSort.addActionListener(e -> sortCourses());
        btnRegister.addActionListener(e -> registerStudent());
        btnDrop.addActionListener(e -> dropStudent());
        btnSearchKeyword.addActionListener(e -> searchByKeyword());

        refreshTable();
        
        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                int selectedRow = table.getSelectedRow();
                if (selectedRow >= 0) {
                    txtId.setText(tableModel.getValueAt(selectedRow, 0).toString());
                    txtName.setText(tableModel.getValueAt(selectedRow, 1).toString());
                    txtCredits.setText(tableModel.getValueAt(selectedRow, 2).toString());
                    txtInstructor.setText(tableModel.getValueAt(selectedRow, 3).toString());
                    txtCapacity.setText(tableModel.getValueAt(selectedRow, 4).toString());
                }
            }
        });
    }
    
    // Helper method to create colorful buttons
    private JButton createStyledButton(String text, Color bgColor) {
        JButton button = new JButton(text);
        button.setBackground(bgColor);
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Arial", Font.BOLD, 12));
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createRaisedBevelBorder());
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return button;
    }

    

    
    private void refreshTable() {
        tableModel.setRowCount(0);
        for (Course c : manager.getAllCourses()) {
            tableModel.addRow(new Object[]{
                c.getId(), c.getName(), c.getCredits(),
                c.getInstructor(), c.getCapacity(), c.getEnrolled()
            });
        }
    }

    private void addCourse() {
        String name = txtName.getText().trim();
        String creditsStr = txtCredits.getText().trim();
        String instructor = txtInstructor.getText().trim();
        String capacityStr = txtCapacity.getText().trim();

        if (name.isEmpty() || creditsStr.isEmpty() || instructor.isEmpty() || capacityStr.isEmpty()) {
            JOptionPane.showMessageDialog(this, "All fields except ID are required!");
            return;
        }
        try {
            int credits = Integer.parseInt(creditsStr);
            int capacity = Integer.parseInt(capacityStr);
            if (credits <= 0 || capacity <= 0) throw new NumberFormatException();
            manager.addCourse(name, credits, instructor, capacity);
            refreshTable();
            clearFields();
            JOptionPane.showMessageDialog(this, "✅ Course added successfully!");
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Credits and capacity must be positive numbers.");
        }
    }

    private void updateCourse() {
        String idStr = txtId.getText().trim();
        if (idStr.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Select a course from the table first.");
            return;
        }
        int id = Integer.parseInt(idStr);
        String name = txtName.getText().trim();
        String creditsStr = txtCredits.getText().trim();
        String instructor = txtInstructor.getText().trim();
        String capacityStr = txtCapacity.getText().trim();

        int credits = 0, capacity = 0;
        try {
            if (!creditsStr.isEmpty()) credits = Integer.parseInt(creditsStr);
            if (!capacityStr.isEmpty()) capacity = Integer.parseInt(capacityStr);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Credits and capacity must be numbers.");
            return;
        }
        boolean updated = manager.updateCourse(id, name, credits, instructor, capacity);
        if (updated) {
            refreshTable();
            clearFields();
            JOptionPane.showMessageDialog(this, "✏️ Course updated!");
        } else {
            JOptionPane.showMessageDialog(this, "Update failed.");
        }
    }

    private void deleteCourse() {
        String idStr = txtId.getText().trim();
        if (idStr.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Select a course to delete.");
            return;
        }
        int id = Integer.parseInt(idStr);
        int confirm = JOptionPane.showConfirmDialog(this, "Delete course ID " + id + "?", "Confirm", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            boolean deleted = manager.deleteCourse(id);
            if (deleted) {
                refreshTable();
                clearFields();
                JOptionPane.showMessageDialog(this, "🗑️ Course deleted.");
            } else {
                JOptionPane.showMessageDialog(this, "Delete failed.");
            }
        }
    }

    private void clearFields() {
        txtId.setText("");
        txtName.setText("");
        txtCredits.setText("");
        txtInstructor.setText("");
        txtCapacity.setText("");
        txtSearch.setText("");
        table.clearSelection();
    }

    private void searchById() {
        String idStr = JOptionPane.showInputDialog(this, "Enter Course ID to search:");
        if (idStr == null || idStr.trim().isEmpty()) return;
        try {
            int id = Integer.parseInt(idStr);
            for (Course c : manager.getAllCourses()) {
                if (c.getId() == id) {
                    txtId.setText(String.valueOf(c.getId()));
                    txtName.setText(c.getName());
                    txtCredits.setText(String.valueOf(c.getCredits()));
                    txtInstructor.setText(c.getInstructor());
                    txtCapacity.setText(String.valueOf(c.getCapacity()));
                    JOptionPane.showMessageDialog(this, "🔍 Course found!");
                    return;
                }
            }
            JOptionPane.showMessageDialog(this, "Course not found.");
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Invalid ID.");
        }
    }

    private void searchByKeyword() {
        String keyword = txtSearch.getText().trim();
        if (keyword.isEmpty()) {
            refreshTable();
            return;
        }
        List<Course> results = manager.searchCourses(keyword);
        tableModel.setRowCount(0);
        for (Course c : results) {
            tableModel.addRow(new Object[]{
                c.getId(), c.getName(), c.getCredits(),
                c.getInstructor(), c.getCapacity(), c.getEnrolled()
            });
        }
        if (results.isEmpty()) JOptionPane.showMessageDialog(this, "No matching courses.");
    }

    private void sortCourses() {
        manager.sortCoursesByCredits();
        refreshTable();
        JOptionPane.showMessageDialog(this, "📊 Courses sorted by credits.");
    }

    private void registerStudent() {
        String idStr = JOptionPane.showInputDialog(this, "Enter Course ID to register student:");
        if (idStr == null) return;
        try {
            int id = Integer.parseInt(idStr);
            boolean success = manager.registerStudent(id);
            if (success) {
                refreshTable();
                JOptionPane.showMessageDialog(this, "✅ Student registered successfully!");
            } else {
                JOptionPane.showMessageDialog(this, "Registration failed. Course full or not found.");
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Invalid ID.");
        }
    }

    private void dropStudent() {
        String idStr = JOptionPane.showInputDialog(this, "Enter Course ID to drop student:");
        if (idStr == null) return;
        try {
            int id = Integer.parseInt(idStr);
            boolean success = manager.dropStudent(id);
            if (success) {
                refreshTable();
                JOptionPane.showMessageDialog(this, "❌ Student dropped successfully!");
            } else {
                JOptionPane.showMessageDialog(this, "Drop failed. No students enrolled or course not found.");
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Invalid ID.");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new CourseRegistrationGUI().setVisible(true));
    }
}