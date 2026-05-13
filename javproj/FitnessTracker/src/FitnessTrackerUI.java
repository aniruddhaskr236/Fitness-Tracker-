import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class FitnessTrackerUI extends JFrame {

    JComboBox<String> exerciseDropdown;

    JTextField setsField;
    JTextField repsField;
    JTextField weightField;

    JButton saveButton;

    JTable historyTable;
    DefaultTableModel tableModel;

    workoutservice workoutservice;

    public FitnessTrackerUI() {

        workoutservice = new workoutservice();

        setTitle("Fitness Tracker");

        setSize(700, 400);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLayout(new BorderLayout());

        // INPUT PANEL
        JPanel categoryPanel = new JPanel();

        categoryPanel.setLayout(new FlowLayout());
        JButton chestButton = new JButton("Chest");
        JButton backButton = new JButton("Back");
        JButton shouldersButton = new JButton("Shoulders");
        JButton legsButton = new JButton("Legs");
        JButton armsButton = new JButton("Arms");
        JPanel inputPanel = new JPanel();

        categoryPanel.add(chestButton);
        categoryPanel.add(backButton);
        categoryPanel.add(shouldersButton);
        categoryPanel.add(legsButton);
        categoryPanel.add(armsButton);
        inputPanel.setLayout(new GridLayout(5, 2, 10, 10));

        // Exercise Dropdown

        inputPanel.add(new JLabel("Exercise:"));

        String[] exercises = {
                "Bench Press",
                "Incline Dumbbell Press",
                "Deadlift",
                "Pull Ups",
                "Overhead Press",
                "Lateral Raise",
                "Squat",
                "Leg Press",
                "Bicep Curl",
                "Tricep Pushdown"
        };

        exerciseDropdown = new JComboBox<>(exercises);

        inputPanel.add(exerciseDropdown);

        // Sets

        inputPanel.add(new JLabel("Sets:"));

        setsField = new JTextField();

        inputPanel.add(setsField);

        // Reps

        inputPanel.add(new JLabel("Reps:"));

        repsField = new JTextField();

        inputPanel.add(repsField);

        // Weight

        inputPanel.add(new JLabel("Weight:"));

        weightField = new JTextField();

        inputPanel.add(weightField);

        // Button

        saveButton = new JButton("Save Workout");

        inputPanel.add(saveButton);

        add(inputPanel, BorderLayout.NORTH);
        add(categoryPanel, BorderLayout.SOUTH);
        // TABLE

        String[] columns = {
                "Exercise",
                "Sets",
                "Reps",
                "Weight",
                "Date"
        };

        tableModel = new DefaultTableModel(columns, 0);

        historyTable = new JTable(tableModel);

        JScrollPane scrollPane = new JScrollPane(historyTable);

        add(scrollPane, BorderLayout.CENTER);

        // BUTTON ACTION

        saveButton.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {

                String selectedExercise = (String) exerciseDropdown.getSelectedItem();

                int exerciseId = getExerciseId(selectedExercise);

                int sets = Integer.parseInt(setsField.getText());

                int reps = Integer.parseInt(repsField.getText());

                double weight = Double.parseDouble(weightField.getText());

                workoutservice.addWorkout(
                        1,
                        exerciseId,
                        sets,
                        reps,
                        weight);

                loadWorkoutHistory();

                JOptionPane.showMessageDialog(
                        null,
                        "Workout Saved!");
            }
        });
        chestButton.addActionListener(e -> {

            exerciseDropdown.removeAllItems();

            exerciseDropdown.addItem("Bench Press");
            exerciseDropdown.addItem("Incline Dumbbell Press");
        });

        backButton.addActionListener(e -> {

            exerciseDropdown.removeAllItems();

            exerciseDropdown.addItem("Deadlift");
            exerciseDropdown.addItem("Pull Ups");
        });

        shouldersButton.addActionListener(e -> {

            exerciseDropdown.removeAllItems();

            exerciseDropdown.addItem("Overhead Press");
            exerciseDropdown.addItem("Lateral Raise");
        });

        legsButton.addActionListener(e -> {

            exerciseDropdown.removeAllItems();

            exerciseDropdown.addItem("Squat");
            exerciseDropdown.addItem("Leg Press");
        });

        armsButton.addActionListener(e -> {

            exerciseDropdown.removeAllItems();

            exerciseDropdown.addItem("Bicep Curl");
            exerciseDropdown.addItem("Tricep Pushdown");
        });
        // Load existing workouts

        loadWorkoutHistory();

        setVisible(true);
    }

    public int getExerciseId(String exerciseName) {

        switch (exerciseName) {

            case "Bench Press":
                return 1;

            case "Incline Dumbbell Press":
                return 2;

            case "Deadlift":
                return 3;

            case "Pull Ups":
                return 4;

            case "Overhead Press":
                return 5;

            case "Lateral Raise":
                return 6;

            case "Squat":
                return 7;

            case "Leg Press":
                return 8;

            case "Bicep Curl":
                return 9;

            case "Tricep Pushdown":
                return 10;

            default:
                return 1;
        }
    }
    // LOAD TABLE DATA

    public void loadWorkoutHistory() {

        tableModel.setRowCount(0);

        ArrayList<workout> workouts = workoutservice.getWorkoutHistory(1);

        for (workout w : workouts) {

            Object[] row = {
                    w.getExerciseName(),
                    w.getSets(),
                    w.getReps(),
                    w.getWeight(),
                    w.getDate()
            };

            tableModel.addRow(row);
        }
    }
}