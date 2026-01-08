import java.util.HashMap;
import java.time.LocalDate;
public class RecoveryTracker {
private HashMap<MuscleGroups,LocalDate>lastTrained;
public RecoveryTracker() {
  lastTrained=new HashMap<>();
}

public void recordSession(TrainingSession session) {
  Workout workout=session.getWorkout();
  LocalDate date = session.getDate();
  
  for(Exercise x : workout.getExercises()) {
    for(MuscleGroups muscle: x.getMuscleGroups()) {
      lastTrained.put(muscle, date);
    }
  }
}

public boolean recoveryCheck(Workout workout) {
  for(Exercise exercise: workout.getExercises()) {
    for(MuscleGroups muscle: exercise.getMuscleGroups()) {
      if(lastTrained.get(muscle)!=null && lastTrained.get(muscle).plusDays(2).isAfter(LocalDate.now())) {
        return false;
      }
    }
  }
  return true;
}




}
