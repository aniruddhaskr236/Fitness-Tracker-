CREATE DATABASE fitness_tracker;
USE fitness_tracker;
CREATE TABLE users (
    user_id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100),
    email VARCHAR(100) UNIQUE,
    password VARCHAR(100)
);

CREATE TABLE categories (
    category_id INT AUTO_INCREMENT PRIMARY KEY,
    category_name VARCHAR(50)
);

CREATE TABLE exercises (
    exercise_id INT AUTO_INCREMENT PRIMARY KEY,
    exercise_name VARCHAR(100),
    category_id INT,
    FOREIGN KEY (category_id) REFERENCES categories(category_id)
);

CREATE TABLE workout_logs (
    log_id INT AUTO_INCREMENT PRIMARY KEY,
    user_id INT,
    exercise_id INT,
    sets INT,
    reps INT,
    weight INT,
    workout_date DATE,
    FOREIGN KEY (user_id) REFERENCES users(user_id),
    FOREIGN KEY (exercise_id) REFERENCES exercises(exercise_id)
);
INSERT INTO categories (category_name) VALUES
('Chest'),
('Back'),
('Shoulders'),
('Legs'),
('Arms');
INSERT INTO exercises (exercise_name, category_id) VALUES
('Bench Press',1),
('Incline Dumbbell Press',1),
('Deadlift',2),
('Pull Ups',2),
('Overhead Press',3),
('Lateral Raise',3),
('Squat',4),
('Leg Press',4),
('Bicep Curl',5),
('Tricep Pushdown',5);
