import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TrainingPlan {
private Map<UserGoal,Map<Integer, List<Workout>>> blocks;
public TrainingPlan(List<Workout>strengthWorkouts,List<Workout>fatlossWorkouts,List<Workout>enduranceWorkouts,UserGoal goal) {
  blocks=new HashMap<>();
  if(!strengthWorkouts.isEmpty()) {
  blocks.put(UserGoal.STRENGTH, buildStrengthBlocks(strengthWorkouts));
  }
  if(!fatlossWorkouts.isEmpty()) {
  blocks.put(UserGoal.FAT_LOSS, buildFatLossBlocks(fatlossWorkouts));
  }
  if(!enduranceWorkouts.isEmpty()) {
  blocks.put(UserGoal.ENDURANCE, buildEnduranceBlocks(enduranceWorkouts));
  }
}
public List<Workout> getWorkoutsForWeek(int week, UserGoal goal){
  Map<Integer,List<Workout>>goalBlocks=blocks.get(goal);
  int block=((week-1)/4)%goalBlocks.size()+1;
  return goalBlocks.get(block);
}
public Map<Integer,List<Workout>> buildStrengthBlocks(List<Workout>strengthWorkouts){
  Map<Integer,List<Workout>>blocks=new HashMap<>();
  blocks.put(1, strengthWorkouts);
  //blocks.put(1, List.of(strengthWorkouts.get(0),strengthWorkouts.get(1),strengthWorkouts.get(2)));
  //blocks.put(2, List.of(strengthWorkouts.get(3),strengthWorkouts.get(4),strengthWorkouts.get(5),strengthWorkouts.get(6)));
  //blocks.put(3, List.of(strengthWorkouts.get(6),strengthWorkouts.get(7),strengthWorkouts.get(8)));
  //blocks.put(4, List.of(strengthWorkouts.get(9),strengthWorkouts.get(10),strengthWorkouts.get(11)));
  return blocks;
}
public Map<Integer,List<Workout>> buildFatLossBlocks(List<Workout>fatlossWorkouts){
  Map<Integer,List<Workout>>blocks=new HashMap<>();
  blocks.put(1, List.of(fatlossWorkouts.get(0),fatlossWorkouts.get(1),fatlossWorkouts.get(2)));
  blocks.put(2, List.of(fatlossWorkouts.get(3),fatlossWorkouts.get(4),fatlossWorkouts.get(5)));
  blocks.put(3, List.of(fatlossWorkouts.get(6),fatlossWorkouts.get(7),fatlossWorkouts.get(8)));
  blocks.put(4, List.of(fatlossWorkouts.get(9),fatlossWorkouts.get(10),fatlossWorkouts.get(11)));
  return blocks;
}
public Map<Integer,List<Workout>> buildEnduranceBlocks(List<Workout>enduranceWorkouts){
  Map<Integer,List<Workout>>blocks=new HashMap<>();
  blocks.put(1, List.of(enduranceWorkouts.get(0),enduranceWorkouts.get(1),enduranceWorkouts.get(2)));
  blocks.put(2, List.of(enduranceWorkouts.get(3),enduranceWorkouts.get(4),enduranceWorkouts.get(5)));
  blocks.put(3, List.of(enduranceWorkouts.get(6),enduranceWorkouts.get(7),enduranceWorkouts.get(8)));
  blocks.put(4, List.of(enduranceWorkouts.get(9),enduranceWorkouts.get(10),enduranceWorkouts.get(11)));
  return blocks;
}
}
