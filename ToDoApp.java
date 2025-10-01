import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * A simple To-Do List application using Java Swing
 * Features:
 * - Add new tasks
 * - Delete selected tasks
 * - View all tasks in a scrollable list
 */
public class ToDoApp extends JFrame {
    // GUI Components
    private JTextField taskInputField;
    private JButton addButton;
    private JButton deleteButton;
    private JList<String> taskList;
    private DefaultListModel<String> listModel;
    private JScrollPane scrollPane;
    
    /**
     * Constructor to initialize the To-Do App
     */
    public ToDoApp() {
        initializeComponents();
        setupLayout();
        setupEventListeners();
        setupWindow();
    }
    
    /**
     * Initialize all GUI components
     */
    private void initializeComponents() {
        // Initialize components
        taskInputField = new JTextField(20);
        addButton = new JButton("Add Task");
        deleteButton = new JButton("Delete Selected");
        
        // Initialize list model and list
        listModel = new DefaultListModel<>();
        taskList = new JList<>(listModel);
        taskList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        taskList.setVisibleRowCount(10);
        
        // Create scroll pane for the list
        scrollPane = new JScrollPane(taskList);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
    }
    
    /**
     * Setup the layout of components
     */
    private void setupLayout() {
        setLayout(new BorderLayout());
        
        // Top panel for input and add button
        JPanel inputPanel = new JPanel(new FlowLayout());
        inputPanel.add(new JLabel("New Task:"));
        inputPanel.add(taskInputField);
        inputPanel.add(addButton);
        
        // Bottom panel for delete button
        JPanel buttonPanel = new JPanel(new FlowLayout());
        buttonPanel.add(deleteButton);
        
        // Add components to main frame
        add(inputPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);
    }
    
    /**
     * Setup event listeners for buttons
     */
    private void setupEventListeners() {
        // Add button listener
        addButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                addTask();
            }
        });
        
        // Delete button listener
        deleteButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                deleteSelectedTask();
            }
        });
        
        // Allow Enter key to add task
        taskInputField.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                addTask();
            }
        });
    }
    
    /**
     * Setup window properties
     */
    private void setupWindow() {
        setTitle("To-Do List Application");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 300);
        setLocationRelativeTo(null); // Center the window
        setResizable(true);
    }
    
    /**
     * Add a new task to the list
     */
    private void addTask() {
        String task = taskInputField.getText().trim();
        
        if (!task.isEmpty()) {
            listModel.addElement(task);
            taskInputField.setText(""); // Clear the input field
            taskInputField.requestFocus(); // Return focus to input field
        } else {
            JOptionPane.showMessageDialog(this, 
                "Please enter a task before adding!", 
                "Empty Task", 
                JOptionPane.WARNING_MESSAGE);
        }
    }
    
    /**
     * Delete the selected task from the list
     */
    private void deleteSelectedTask() {
        int selectedIndex = taskList.getSelectedIndex();
        
        if (selectedIndex != -1) {
            String taskToDelete = listModel.getElementAt(selectedIndex);
            int confirm = JOptionPane.showConfirmDialog(this,
                "Are you sure you want to delete: '" + taskToDelete + "'?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION);
            
            if (confirm == JOptionPane.YES_OPTION) {
                listModel.removeElementAt(selectedIndex);
            }
        } else {
            JOptionPane.showMessageDialog(this,
                "Please select a task to delete!",
                "No Task Selected",
                JOptionPane.WARNING_MESSAGE);
        }
    }
    
    /**
     * Main method to run the application
     */
    public static void main(String[] args) {
        // Create and show the application on Event Dispatch Thread
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new ToDoApp().setVisible(true);
            }
        });
    }
}