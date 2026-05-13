import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

public class workoutservice {

    public void addWorkout(int userId, int exerciseId, int sets, int reps, double weight) {

        try {

            Connection conn = DBConnection.getConnection();

            String query = "INSERT INTO workout_logs (user_id, exercise_id, sets, reps, weight, workout_date) VALUES (?, ?, ?, ?, ?, CURDATE())";

            PreparedStatement ps = conn.prepareStatement(query);

            ps.setInt(1, userId);
            ps.setInt(2, exerciseId);
            ps.setInt(3, sets);
            ps.setInt(4, reps);
            ps.setDouble(5, weight);

            ps.executeUpdate();

            System.out.println("Workout saved successfully!");

        } catch (Exception e) {

            e.printStackTrace();

        }
    }
    public ArrayList<workout> getWorkoutHistory(int userId) {

    ArrayList<workout> workouts = new ArrayList<>();

    try {

        Connection conn = DBConnection.getConnection();

        String query = """
            SELECT e.exercise_name, w.sets, w.reps, w.weight, w.workout_date
            FROM workout_logs w
            JOIN exercises e ON w.exercise_id = e.exercise_id
            WHERE w.user_id = ?
        """;

        PreparedStatement ps = conn.prepareStatement(query);

        ps.setInt(1, userId);

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {

            workout workout = new workout(
                    rs.getString("exercise_name"),
                    rs.getInt("sets"),
                    rs.getInt("reps"),
                    rs.getInt("weight"),
                    rs.getString("workout_date")
            );

            workouts.add(workout);
        }

    } catch (Exception e) {

        e.printStackTrace();
    }

    return workouts;
}
}