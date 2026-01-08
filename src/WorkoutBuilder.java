import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class WorkoutBuilder {
private List<Exercise> exercisePool;
public WorkoutBuilder(List<Exercise> pool) {
  this.exercisePool=pool;
}
public Workout buildWorkout(String name,Movement targetPattern,int targetFatigue) {
  Set<Exercise>selected = new HashSet<>();
  int fatigue=0;
  Exercise primary=null;
  for(Exercise e: exercisePool) {
    if(e.isCompound() && e.getMovementPattern()==targetPattern) {
      selected.add(e);
      primary=e;
      fatigue+=e.getIntensity()*2;
      break;
    }
  }
  if(primary==null) {
    throw new IllegalStateException("No compound exercise");
  }
  for(Exercise e: exercisePool) {
    if(fatigue>=targetFatigue) break;
    if(!selected.contains(e) && e.getMuscleGroups().stream().anyMatch(primary.getMuscleGroups()::contains)) {
      selected.add(e);
      if(e.isCompound()) {
        fatigue+=e.getIntensity()*2;
      }else {
      fatigue+=e.getIntensity();
      }
    }
  }
  return new Workout(name,fatigue,selected);
}
}
