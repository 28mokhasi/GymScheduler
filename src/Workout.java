import java.util.Set;
public class Workout {
private String name;
private Set<Exercise> exercises;
private int fatigue;
private Set<UserGoal> supportedGoals;

public Workout(String name,int fatigue,Set<Exercise> exercises) {
  this.name=name;
  this.exercises=exercises;
  this.fatigue=fatigue;
}

public Set<Exercise> getExercises(){
  return exercises;
}
public int getFatigue() {
  return fatigue;
}
public String getName() {
  return name;
}

public boolean matchesGoal(UserGoal goal) {
  if(supportedGoals.contains(goal)) {
    return true;
  }
  return false;
}
}
