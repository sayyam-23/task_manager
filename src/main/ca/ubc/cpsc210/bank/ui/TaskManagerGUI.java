package ca.ubc.cpsc210.bank.ui;

import ca.ubc.cpsc210.bank.model.EventLog;
import ca.ubc.cpsc210.bank.model.Task;
import ca.ubc.cpsc210.bank.model.TaskList;
import persistence.JsonReader;
import persistence.JsonWriter;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowEvent;
import java.io.IOException;

public class TaskManagerGUI extends JFrame implements ActionListener {
    private TaskList taskList;
    private DefaultListModel<String> listModel;
    private JList<String> taskJList;
    private JTextField taskInput;
    private JsonWriter jsonWriter;
    private JsonReader jsonReader;

    // Panels for switching screens
    private JPanel welcomePanel;
    private JPanel mainPanel;

    /**
     * Creates the Task Manager GUI window.
     * Loads the welcome screen first, sets up file saving/loading,
     * and prepares the task management screen.
     */
    public TaskManagerGUI() {
        super("Task Manager");

        taskList = new TaskList();
        jsonWriter = new JsonWriter("./data/tasks.json");
        jsonReader = new JsonReader("./data/tasks.json");

        setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);
        setPreferredSize(new Dimension(500, 450));
        setLayout(new CardLayout());

        buildWelcomePanel(); // creates welcome screen
        buildMainPanel(); // creates task screen

        add(welcomePanel, "WELCOME");
        add(mainPanel, "MAIN");

        ((CardLayout) getContentPane().getLayout()).show(getContentPane(), "WELCOME");

        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    /**
     * Sets up the welcome screen with a background, logo, and start button.
     */
    private void buildWelcomePanel() {
        ImageIcon bgIcon = new ImageIcon("ProjectStarter/src/main/ca/ubc/cpsc210/bank/ui/images/background.png");
        JLabel bgLabel = new JLabel(bgIcon);
        bgLabel.setLayout(new BorderLayout());

        ImageIcon logoIcon = new ImageIcon("ProjectStarter/src/main/ca/ubc/cpsc210/bank/ui/images/taskmanagerlogo.png");
        JLabel logoLabel = new JLabel(logoIcon);
        logoLabel.setHorizontalAlignment(SwingConstants.CENTER);

        JLabel welcomeText = new JLabel("Welcome to Task Manager!");
        welcomeText.setHorizontalAlignment(SwingConstants.CENTER);
        welcomeText.setFont(new Font("Arial", Font.BOLD, 22));
        welcomeText.setForeground(Color.WHITE);

        JButton startButton = new JButton("Start");
        startButton.setFont(new Font("Arial", Font.PLAIN, 18));
        startButton.addActionListener(e -> {
            ((CardLayout) getContentPane().getLayout()).show(getContentPane(), "MAIN");
            askToLoadTasksOnStartup();
        });

        bgLabel.add(logoLabel, BorderLayout.NORTH);
        bgLabel.add(welcomeText, BorderLayout.CENTER);
        bgLabel.add(startButton, BorderLayout.SOUTH);

        welcomePanel = new JPanel(new BorderLayout());
        welcomePanel.add(bgLabel, BorderLayout.CENTER);
    }

    /**
     * Sets up the main task manager UI:
     * text input, list display, and control buttons.
     */
    private void buildMainPanel() {
        mainPanel = new JPanel(new BorderLayout());

        JPanel topPanel = new JPanel();
        taskInput = new JTextField(20);
        JButton addButton = new JButton("Add Task");
        addButton.setActionCommand("add");
        addButton.addActionListener(this);

        topPanel.add(taskInput);
        topPanel.add(addButton);
        mainPanel.add(topPanel, BorderLayout.NORTH);

        listModel = new DefaultListModel<>();
        taskJList = new JList<>(listModel);
        mainPanel.add(new JScrollPane(taskJList), BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel();
        JButton markCompleteButton = new JButton("✅ Complete Task");
        JButton removeButton = new JButton("🗑 Delete Task");
        JButton saveButton = new JButton("💾 Save");
        JButton loadButton = new JButton("📂 Load");

        markCompleteButton.setActionCommand("mark");
        removeButton.setActionCommand("remove");
        saveButton.setActionCommand("save");
        loadButton.setActionCommand("load");

        markCompleteButton.addActionListener(this);
        removeButton.addActionListener(this);
        saveButton.addActionListener(this);
        loadButton.addActionListener(this);

        bottomPanel.add(markCompleteButton);
        bottomPanel.add(removeButton);
        bottomPanel.add(saveButton);
        bottomPanel.add(loadButton);
        mainPanel.add(bottomPanel, BorderLayout.SOUTH);
    }

    /**
     * Asks the user if they want to load tasks from file at startup.
     * If YES, loads tasks and shows them in the list.
     */
    private void askToLoadTasksOnStartup() {
        int option = JOptionPane.showConfirmDialog(
                this,
                "Load previous tasks?",
                "Load Tasks",
                JOptionPane.YES_NO_OPTION);

        if (option == JOptionPane.YES_OPTION) {
            try {
                taskList = jsonReader.read();
                for (Task t : taskList.getTasks()) {
                    listModel.addElement(t.toString());
                }
                JOptionPane.showMessageDialog(this, "Tasks loaded!");
            } catch (IOException e) {
                JOptionPane.showMessageDialog(this, "No saved file found.");
            }
        }
    }

    /**
     * When the user tries to close the window,
     * we ask if they want to save their tasks first.
     */
    @Override
    protected void processWindowEvent(WindowEvent e) {
        if (e.getID() == WindowEvent.WINDOW_CLOSING) {
            int option = JOptionPane.showConfirmDialog(
                    this,
                    "Save tasks before exiting?",
                    "Save Tasks",
                    JOptionPane.YES_NO_OPTION);
            if (option == JOptionPane.YES_OPTION) {
                jsonWriter.write(taskList);
                JOptionPane.showMessageDialog(this, "Tasks saved!");
            }
            System.out.println("Event log:");
            for (ca.ubc.cpsc210.bank.model.Event ev : EventLog.getInstance()) {
                System.out.println(ev.toString());
            }

            System.exit(0);
        }
        super.processWindowEvent(e);
    }

    /**
     * Handles button clicks for add, mark, remove, save, and load.
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        String cmd = e.getActionCommand();

        switch (cmd) {
            case "add":
                addTask();
                break;
            case "mark":
                markTaskComplete();
                break;
            case "remove":
                removeTask();
                break;
            case "save":
                saveTasks();
                break;
            case "load":
                loadTasks();
                break;
        }
    }

    /**
     * Adds a task to the task list and updates the display.
     */
    private void addTask() {
        String desc = taskInput.getText();
        if (!desc.isEmpty()) {
            Task newTask = new Task(desc);
            taskList.addTask(newTask);
            listModel.addElement("[ ] " + desc);
            taskInput.setText("");
        }
    }

    /**
     * Marks the selected task as complete and updates the list display.
     */
    private void markTaskComplete() {
        int index = taskJList.getSelectedIndex();
        if (index != -1) {
            taskList.markTaskComplete(index);
            Task t = taskList.getTasks().get(index);
            listModel.set(index, "[✓] " + t.getDescription());
        }
    }

    /**
     * Removes the selected task from the list.
     */
    private void removeTask() {
        int index = taskJList.getSelectedIndex();
        if (index != -1) {
            taskList.removeTask(index);
            listModel.remove(index);
        }
    }

    /**
     * Saves all current tasks to file.
     */
    private void saveTasks() {
        jsonWriter.write(taskList);
        JOptionPane.showMessageDialog(this, "Tasks saved!");
    }

    /**
     * Loads tasks from file and refreshes the display.
     */
    private void loadTasks() {
        try {
            taskList = jsonReader.read();
            listModel.clear();
            for (Task t : taskList.getTasks()) {
                listModel.addElement(t.toString());
            }
            JOptionPane.showMessageDialog(this, "Tasks loaded!");
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Error loading tasks.");
        }
    }

    public static void main(String[] args) {
        new TaskManagerGUI();
    }
}
