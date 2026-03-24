package org.example.GUI;

import org.example.Business_Logic.TaskManagement;
import org.example.Business_Logic.Utility;
import org.example.Data_Access.SerializationOperations;
import org.example.Data_Model.*;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.io.IOException;
import java.util.*;
import java.util.List;

public class GUI extends JFrame {

    private TaskManagement tm;
    private Map<Employee, List<Task>> map;
    private JTextArea displayArea;


    private JTextField tfEmpName;
    private JTextField tfStart, tfEnd, tfStatus;
    private JTextField tfAssignEmpId;
    private JTextField tfModifyEmpId, tfModifyTaskId;
    private JTextField tfComplexStatus;
    private JTextField tfSubTaskIds;
    private JTextField tfCalcDurationEmpId;

    private List<Task> createdTasks = new ArrayList<>();



    public GUI(TaskManagement tm) {
        this.tm = tm;
        map = tm.getMap();

        setTitle("Task Management System");
        setSize(900, 800);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));


        displayArea = new JTextArea();
        displayArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(displayArea);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Console "));
        add(scrollPane, BorderLayout.CENTER);


        JPanel controlPanel = new JPanel();
        controlPanel.setLayout(new BoxLayout(controlPanel, BoxLayout.Y_AXIS));
        controlPanel.setBorder(new EmptyBorder(10, 10, 10, 10));


        controlPanel.add(createSectionPanel("Add New Employee",
                new String[]{"Name:"},
                new JTextField[]{tfEmpName = new JTextField()},
                createButton("Add Employee", e -> addEmployeeAction())));


        controlPanel.add(createSectionPanel("Create Simple Task",
                new String[]{"Start:", "End:", "Status:"},
                new JTextField[]{tfStart = new JTextField(), tfEnd = new JTextField(), tfStatus = new JTextField()},
                createButton("Create Task", e -> addTaskAction())));



        controlPanel.add(createSectionPanel("Create Complex Task",
                new String[]{"Status:", "Sub-task IDs:"},
                new JTextField[]{tfComplexStatus = new JTextField(), tfSubTaskIds = new JTextField()},
                createButton("Create Complex", e -> addComplexTaskAction())));


        controlPanel.add(createSectionPanel("Assign Task",
                new String[]{"Target Emp ID:"},
                new JTextField[]{tfAssignEmpId = new JTextField()},
                createButton("Assign Next Task", e -> assignTaskAction())));


        controlPanel.add(createSectionPanel("Modify Status",
                new String[]{"Emp ID:", "Task ID:"},
                new JTextField[]{tfModifyEmpId = new JTextField(), tfModifyTaskId = new JTextField()},
                createButton("Update Status", e -> modifyTaskAction())));


        controlPanel.add(createSectionPanel("Calc Work Duration",
                new String[]{"Emp ID:"},
                new JTextField[]{tfCalcDurationEmpId = new JTextField()},
                createButton("Calculate", e -> calcDurationAction())));


        JPanel globalActions = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        JButton btnView = new JButton("View All Data");
        JButton btnStats = new JButton("Generate Statistics");
        JButton btnFilter = new JButton("Filter > 40h");
        JButton btnSave = new JButton("Save Data");
        JButton btnLoad = new JButton("Load Data");


        btnView.setPreferredSize(new Dimension(180, 40));
        btnStats.setPreferredSize(new Dimension(180, 40));
        btnFilter.setPreferredSize(new Dimension(180, 40));
        btnSave.setPreferredSize(new Dimension(100, 40));
        btnLoad.setPreferredSize(new Dimension(100, 40));

        btnView.addActionListener(e -> viewAction());
        btnStats.addActionListener(e -> statsAction());
        btnFilter.addActionListener(e -> filterAction());
        btnSave.addActionListener(e -> saveData());
        btnLoad.addActionListener(e -> loadData());

        globalActions.add(btnView);
        globalActions.add(btnStats);
        globalActions.add(btnFilter);
        globalActions.add(btnSave);
        globalActions.add(btnLoad);


        add(controlPanel, BorderLayout.WEST);
        add(globalActions, BorderLayout.SOUTH);


        setVisible(true);
    }



    private JPanel createSectionPanel(String title, String[] labels, JTextField[] fields, JButton btn) {
        JPanel section = new JPanel(new GridBagLayout());
        section.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createEtchedBorder(), title, TitledBorder.LEFT, TitledBorder.TOP,
                new Font("Arial", Font.BOLD, 12), Color.BLUE));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(4, 4, 4, 4);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        for (int i = 0; i < labels.length; i++) {
            gbc.gridx = 0; gbc.gridy = i;
            section.add(new JLabel(labels[i]), gbc);
            gbc.gridx = 1;
            fields[i].setPreferredSize(new Dimension(120, 25));
            section.add(fields[i], gbc);
        }

        gbc.gridx = 0;
        gbc.gridy = labels.length;
        gbc.gridwidth = 2;
        section.add(btn, gbc);

        return section;
    }

    private JButton createButton(String text, java.awt.event.ActionListener listener) {
        JButton btn = new JButton(text);
        btn.addActionListener(listener);
        return btn;
    }





    private void addEmployeeAction() {
        try {
            String name = tfEmpName.getText();
            Employee emp = new Employee(name);
            map.put(emp, new ArrayList<>());
            displayArea.append(" Employee Added: " + name + " (ID: " + emp.getIdEmployee() + ")\n");
            tfEmpName.setText("");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Invalid input for Employee!");
        }
    }

    private void addTaskAction() {
        try {
            int start = Integer.parseInt(tfStart.getText());
            int end = Integer.parseInt(tfEnd.getText());
            String status = tfStatus.getText();
            Task task = new SimpleTask(status, end, start);
            createdTasks.add(task);
            displayArea.append(" Task Created: ID " + task.getIdTask() + " (" + start + "-" + end + ")\n");
            tfStart.setText(""); tfEnd.setText(""); tfStatus.setText("");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Invalid input for Task!");
        }
    }

    private void assignTaskAction() {
        try {
            int empId = Integer.parseInt(tfAssignEmpId.getText());
            if (createdTasks.isEmpty()) {
                displayArea.append(" No tasks in queue to assign!\n");
                return;
            }
            Task task = createdTasks.remove(0);
            tm.assignTaskToEmployee(empId, task);
            displayArea.append(" Task " + task.getIdTask() + " assigned to Employee ID " + empId + "\n");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Assignment failed!");
        }
    }

    private void modifyTaskAction() {
        try {
            int empId = Integer.parseInt(tfModifyEmpId.getText());
            int taskId = Integer.parseInt(tfModifyTaskId.getText());
            tm.modifyTaskStatus(empId, taskId);
            displayArea.append(" Modified Task " + taskId + " for Emp " + empId + "\n");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Modification failed!");
        }
    }

//    private void viewAction() {
//        displayArea.setText(" CURRENT DATA VIEW \n");
//        for (Map.Entry<Employee, List<Task>> entry : map.entrySet()) {
//            displayArea.append(" " + entry.getKey().getName() + " (ID: " + entry.getKey().getIdEmployee() + "):\n");
//            if (entry.getValue().isEmpty()){
//                displayArea.append("   [No tasks assigned]\n");
//            }
//            for (Task t : entry.getValue()) {
//                displayArea.append("   - Task " + t.getIdTask() + " | Status: " + t.getStatusTask() + "\n");
//            }
//        }
//    }

    private void viewAction() {
        displayArea.setText(" --- CURRENT DATA VIEW --- \n");
        for (Map.Entry<Employee, List<Task>> entry : map.entrySet()) {
            displayArea.append(" Employee: " + entry.getKey().getName() + " (ID: " + entry.getKey().getIdEmployee() + ")\n");
            for (Task t : entry.getValue()) {
                displayArea.append(getTaskRepresentation(t, 1));
            }
        }
    }



    private String getTaskRepresentation(Task t, int depth) {
        String indent = "    ".repeat(depth);
        StringBuilder sb = new StringBuilder();

        if (t instanceof ComplexTask) {
            ComplexTask ct = (ComplexTask) t;
            sb.append(indent).append("[C] Complex Task ID: ").append(t.getIdTask()).append(" | Status: ").append(t.getStatusTask()).append("\n");
            for (Task subTask : ct.getTasks()) {
                sb.append(getTaskRepresentation(subTask, depth + 1));
            }
        } else {
            sb.append(indent).append("[S] Simple Task ID: ").append(t.getIdTask())
                    .append(" | Status: ").append(t.getStatusTask()).append("\n");
        }
        return sb.toString();
    }

    private void statsAction() {
        displayArea.setText(" PRODUCTIVITY STATISTICS \n");
        Map<String, Map<String, Integer>> stats = Utility.computeTask(map, tm);
        stats.forEach((name, data) -> {
            displayArea.append(" " + name + " -> Completed: " + data.get("Completed") +
                    " | Uncompleted: " + data.get("Uncompleted") + "\n");
        });
    }


    private void calcDurationAction() {
        try {
            int empId = Integer.parseInt(tfCalcDurationEmpId.getText());
            int duration = tm.calculateEmployeeWorkDuration(empId);
            displayArea.append(" Employee ID " + empId + " total completed work duration: " + duration + " hours\n");
            tfCalcDurationEmpId.setText("");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Invalid input! Please enter a valid Employee ID.");
        }
    }


    private void filterAction() {
        displayArea.setText(" EMPLOYEES WITH >= 40 HOURS \n");
        try {
            List<Employee> filteredList = Utility.displayEmployeeGraterWorkDuration40(map, tm);

            if (filteredList.isEmpty()) {
                displayArea.append(" No employees found with work duration >= 40 hours.\n");
            } else {
                for (Employee emp : filteredList) {
                    int duration = tm.calculateEmployeeWorkDuration(emp.getIdEmployee());
                    displayArea.append(" - " + emp.getName() + " (ID: " + emp.getIdEmployee() + ") -> " + duration + " hours\n");
                }
            }
        } catch (Exception e) {
            displayArea.append(" Error calculating filter: Make sure tasks have correct estimated duration.\n");
        }
    }


    private void addComplexTaskAction() {
        try {
            String status = tfComplexStatus.getText();
            String idsText = tfSubTaskIds.getText();
            ComplexTask complexTask = new ComplexTask(status);


            if (idsText != null && !idsText.trim().isEmpty()) {
                String[] ids = idsText.split(",");
                List<Task> tasksToBundle = new ArrayList<>();

                for (String idStr : ids) {
                    int id = Integer.parseInt(idStr.trim());
                    Task found = null;


                    for (Task t : createdTasks) {
                        if (t.getIdTask() == id) {
                            found = t;
                            break;
                        }
                    }

                    if (found != null) {
                        complexTask.addTask(found);
                        tasksToBundle.add(found);
                    } else {
                        displayArea.append(" Warning: Task ID " + id + " not found in unassigned queue.\n");
                    }
                }
                createdTasks.removeAll(tasksToBundle);
            }
            createdTasks.add(complexTask);
            displayArea.append(" Complex Task Created: ID " + complexTask.getIdTask() + " (Contains " + complexTask.getTasks().size() + " sub-tasks)\n");

            tfComplexStatus.setText("");
            tfSubTaskIds.setText("");

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Invalid input! Use comma-separated numbers for IDs (e.g., 1,2,3).");
        }
    }

    private void saveData() {
        try {
            SerializationOperations.serializeData(tm.getMap(), "employee_task_data");
            displayArea.append("Datele au fost salvate!\n");
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Eroare la salvare: " + e.getMessage());
        }
    }


    private void loadData() {
        try {
            Object loadedData = SerializationOperations.deserializeData("employee_task_data");
            Map<Employee, List<Task>> loadedMap = (Map<Employee, List<Task>>) loadedData;

            tm.setMap(loadedMap);
            this.map = tm.getMap();

            int maxEmployeeID =0;
            int maxTaskID =0;

            for (Map.Entry<Employee, List<Task>> entry : loadedMap.entrySet()) {
                if (entry.getKey().getIdEmployee() > maxEmployeeID) {
                    maxEmployeeID = entry.getKey().getIdEmployee();
                }

                for (Task t : entry.getValue()) {
                    if (t.getIdTask() > maxTaskID) {
                        maxTaskID = t.getIdTask();
                    }
                }
            }

            maxEmployeeID++;
            maxTaskID++;
            Employee.setIdCounter(maxEmployeeID);
            Task.setIdcnt(maxTaskID);



            displayArea.append(" Datele au fost încarcate!\n");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Eroare la încarcare: " + e.getMessage());
        }
    }
}