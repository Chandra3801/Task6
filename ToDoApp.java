import javax.swing.*;
import java.awt.*;

public class ToDoApp extends JFrame {
    private DefaultListModel<String> taskModel; // Stores the list of tasks
    private JList<String> taskList; // Shows tasks
    private JTextField taskInput; // Box to type tasks
    private JButton addButton; // Button to add task
    private JButton deleteButton; // Button to delete task

    public ToDoApp() {
        setTitle("To-Do List");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // center window

        // Create components
        taskModel = new DefaultListModel<>();
        taskList = new JList<>(taskModel);
        taskInput = new JTextField(20);
        addButton = new JButton("Add Task");
        deleteButton = new JButton("Delete Selected");

        // Panel layout
        JPanel panel = new JPanel(new BorderLayout());

        // Top - task input
        JPanel inputPanel = new JPanel();
        inputPanel.add(taskInput);
        inputPanel.add(addButton);

        // Center - list of tasks
        JScrollPane scrollPane = new JScrollPane(taskList);

        // Bottom - delete button
        JPanel buttonPanel = new JPanel();
        buttonPanel.add(deleteButton);

        panel.add(inputPanel, BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);
        panel.add(buttonPanel, BorderLayout.SOUTH);

        add(panel);

        // Button actions
        addButton.addActionListener(e -> addTask());
        deleteButton.addActionListener(e -> deleteTask());

        setVisible(true);
    }

    // Add a new task
    private void addTask() {
        String task = taskInput.getText().trim();
        if (!task.isEmpty()) {
            taskModel.addElement(task);
            taskInput.setText("");
        }
    }

    // Delete selected task
    private void deleteTask() {
        int selectedIndex = taskList.getSelectedIndex();
        if (selectedIndex != -1) {
            taskModel.remove(selectedIndex);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(ToDoApp::new);
    }
}
