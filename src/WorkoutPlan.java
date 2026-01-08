import java.util.HashMap;
import java.util.List;
import java.util.Set;

public class WorkoutPlan {
public static void main(String [] args) {
  Exercise backSquat = new Exercise
     ("Back Squat", Set.of(MuscleGroups.LEGS,MuscleGroups.CORE),9,5,true,Movement.SQUAT);
  
  Exercise frontSquat = new Exercise
      ("Back Squat", Set.of(MuscleGroups.LEGS,MuscleGroups.CORE),6,3,true,Movement.SQUAT);
  
  Exercise romanianDeadlift = new Exercise
      ("Romanian Deadlift", Set.of(MuscleGroups.LEGS,MuscleGroups.BACK),6,3,true,Movement.SQUAT);
  
  Exercise deadlift = new Exercise
      ("Deadlift", Set.of(MuscleGroups.BACK,MuscleGroups.LEGS,MuscleGroups.CORE,MuscleGroups.GRIP),9,5,true,Movement.HINGE);
  
  Exercise benchPress = new Exercise
      ("Bench Press", Set.of(MuscleGroups.CHEST,MuscleGroups.TRICEPS,MuscleGroups.SHOULDERS),8,4,true,Movement.PUSH);
  
  Exercise overheadPress = new Exercise
      ("Overhead Press", Set.of(MuscleGroups.TRICEPS,MuscleGroups.SHOULDERS),8,4,true,Movement.PUSH);
  
  Exercise pullUps = new Exercise
      ("Pull-Ups", Set.of(MuscleGroups.BACK,MuscleGroups.BICEPS),4,2,false,Movement.PULL);
  
  Exercise barbellRow = new Exercise
      ("Barbell Row", Set.of(MuscleGroups.BACK,MuscleGroups.BICEPS,MuscleGroups.GRIP),6,3,true,Movement.PULL);
  
  Exercise bicepCurls = new Exercise
      ("Bicep Curls", Set.of(MuscleGroups.BICEPS),2,1,false,Movement.PULL);
  
  Exercise tricepPushdowns = new Exercise
      ("Tricep Pushdowns", Set.of(MuscleGroups.TRICEPS),3,1,false,Movement.PUSH);
  
  Exercise cardioIntervals = new Exercise
      ("Cardio Intervals", Set.of(MuscleGroups.CARDIO),7,2,false,Movement.CARDIO);
  
  Exercise coreStability = new Exercise
      ("Core Stability", Set.of(MuscleGroups.CORE),4,1,false,Movement.CORE);
  
  Exercise inclineBench = new Exercise
      ("Incline Bench", Set.of(MuscleGroups.TRICEPS,MuscleGroups.CHEST,MuscleGroups.SHOULDERS),6,3,true,Movement.PUSH);
  
  Exercise latPulldown = new Exercise
      ("Lat Pulldown", Set.of(MuscleGroups.BACK,MuscleGroups.BICEPS),3,2,false,Movement.PULL);
  
  Exercise lateralRaises = new Exercise
      ("Incline Bench", Set.of(MuscleGroups.TRICEPS,MuscleGroups.CHEST),7,3,true,Movement.HINGE);
  
  Exercise legCurl = new Exercise
      ("Leg Curl", Set.of(MuscleGroups.LEGS),3,1,false,Movement.HINGE);
  
  List<Exercise> allExercises = List.of(backSquat,frontSquat,deadlift,benchPress,
      overheadPress,pullUps,barbellRow,bicepCurls,tricepPushdowns,cardioIntervals,coreStability,inclineBench,latPulldown,
      lateralRaises,legCurl);
  
  WorkoutBuilder builder = new WorkoutBuilder(allExercises);
  
  
  
  List<Workout> strengthWorkouts= List.of(
      builder.buildWorkout("Back Squat Strength", Movement.SQUAT, 8),
      builder.buildWorkout("Deadlift Strength", Movement.HINGE, 8),
      builder.buildWorkout("Bench Strength", Movement.PUSH, 7),
      builder.buildWorkout("Overhead Press Strength", Movement.PUSH, 6),

      builder.buildWorkout("Front Squat Strength", Movement.SQUAT, 7),
      builder.buildWorkout("Romanian Deadlift Strength", Movement.HINGE, 6),
      builder.buildWorkout("Incline Bench Strength", Movement.PUSH, 7),
      builder.buildWorkout("Pull Strength(Row)", Movement.PULL, 7),


      builder.buildWorkout("Pull Strength(Pull-Up)", Movement.PULL, 7),
      builder.buildWorkout("Pause Squat Strength", Movement.SQUAT, 6),
      builder.buildWorkout("Tempo Squat Strength", Movement.SQUAT, 6),
      builder.buildWorkout("Close Grip Bench Strength", Movement.PUSH, 6),
      builder.buildWorkout("Chest Supported Row Strength", Movement.PULL, 5)
      
      );
  

  
TrainingPlan plan= new TrainingPlan(strengthWorkouts,List.of(),List.of(),UserGoal.STRENGTH);

  
  int trainingDays=5;
  UserGoal goal=UserGoal.STRENGTH;
  BlockManager bm= new BlockManager(0, new HashMap<Workout,Integer>());

  
  for(int week=1;week<=8;week++) {
    int block=((week-1)/4)+1;
    bm.setWeek(week);
    bm.setBlock(block);
    System.out.println("Week " + week + " Block: " + block);
    List<Workout>weeklyPool=plan.getWorkoutsForWeek(week, goal);
    //System.out.println("Workouts in this block");
    //for(Workout w : weeklyPool) {
      //System.out.println("- "+w.getName());
    //}
    RBTimplementation rbt=new RBTimplementation();
    for(Workout w : weeklyPool) {
      rbt.insert(w);
    }
    WorkoutSelector selector = new WorkoutSelector(rbt,trainingDays,bm,goal);
    selector.RBTtraversal(trainingDays);
    WorkoutPlacer placer = new WorkoutPlacer();
    Workout[]Schedule=placer.weeklySchedule
        (trainingDays, selector.getLightList(), selector.getMediumList(), selector.getHeavyList(),UserGoal.STRENGTH);
    for(Workout w:Schedule) {
      if(w!=null) {
        bm.markAsUsed(w);
      }
    }
    for(int i=0;i<Schedule.length;i++) {
      System.out.println("Day " + (i+1) + ":");
      if(Schedule[i]==null) {
        System.out.println(" REST");
      }else {
        Workout w=Schedule[i];
        System.out.println("  " + w.getName());
        
        for(Exercise e: w.getExercises()) {
          System.out.println(" --" + e.getName());
        }
      }
      }
    }
  }
  
  
 

}
