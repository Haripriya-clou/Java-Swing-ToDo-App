import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class ToDoApp extends JFrame implements ActionListener {

    JTextField taskField;
    JButton addButton;
    JButton deleteButton;

    DefaultListModel<String> taskModel;
    JList<String> taskList;

    public ToDoApp() {

        setTitle("To-Do List App");
        setSize(400, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Top Panel
        JPanel topPanel = new JPanel();

        taskField = new JTextField(20);
        addButton = new JButton("Add Task");

        addButton.addActionListener(this);

        topPanel.add(taskField);
        topPanel.add(addButton);

        add(topPanel, BorderLayout.NORTH);

        // Task List
        taskModel = new DefaultListModel<>();
        taskList = new JList<>(taskModel);

        JScrollPane scrollPane = new JScrollPane(taskList);

        add(scrollPane, BorderLayout.CENTER);

        // Bottom Panel
        JPanel bottomPanel = new JPanel();

        deleteButton = new JButton("Delete Task");

        deleteButton.addActionListener(this);

        bottomPanel.add(deleteButton);

        add(bottomPanel, BorderLayout.SOUTH);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == addButton) {

            String task = taskField.getText().trim();

            if (!task.isEmpty()) {

                taskModel.addElement(task);

                taskField.setText("");
            }

        } else if (e.getSource() == deleteButton) {

            int selectedIndex = taskList.getSelectedIndex();

            if (selectedIndex != -1) {

                taskModel.remove(selectedIndex);

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Please select a task to delete."
                );
            }
        }
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> new ToDoApp());
    }
}