public class workout {

    private String exerciseName;
    private int sets;
    private int reps;
    private int weight;
    private String date;

    public workout(String exerciseName, int sets, int reps, int weight, String date) {

        this.exerciseName = exerciseName;
        this.sets = sets;
        this.reps = reps;
        this.weight = weight;
        this.date = date;
    }

    public String getExerciseName() {
        return exerciseName;
    }

    public int getSets() {
        return sets;
    }

    public int getReps() {
        return reps;
    }

    public int getWeight() {
        return weight;
    }

    public String getDate() {
        return date;
    }
}