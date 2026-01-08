import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class WorkoutPlacer {
private Workout[] schedule;
enum DayType {
  HEAVY,MEDIUM,LIGHT,REST
}

  public Workout[] weeklySchedule(int trainingDays,List<Workout>lightList,
      List<Workout>mediumList, List<Workout>heavyList,UserGoal goal ){
    
   int h = heavyList.size();
   int m=mediumList.size();
   int l=lightList.size();
   schedule=new Workout[7];
   DayType prev = DayType.REST;
   int restDays = 7-trainingDays;
   int consecutiveWorkouts=0;
   int minStreakBeforeRest=0;
   switch(goal) {
     case STRENGTH:minStreakBeforeRest=2;break;
     case FAT_LOSS:minStreakBeforeRest=1;break;
     case ENDURANCE:minStreakBeforeRest=Integer.MAX_VALUE;
     break;
   }
   for(int i=0;i<7;i++) {
     int daysLeft=7-i;
     int workoutsLeft=h+m+l;
     boolean mustRest=(daysLeft==workoutsLeft);
     boolean earlyRest = daysLeft>workoutsLeft;
     
     boolean canRest=!mustRest && prev != DayType.REST && consecutiveWorkouts>=minStreakBeforeRest;
     if(canRest) {
       schedule[i]=null;
       prev=DayType.REST;
       consecutiveWorkouts=0;
       continue;
     }
     if(prev==DayType.REST && h>0) {
       schedule[i]=heavyList.remove(0);
       h--;
       consecutiveWorkouts++;
       prev=DayType.HEAVY;
     }
     else if(prev==DayType.HEAVY && m>0) {
       schedule[i]=mediumList.remove(0);
       m--;
       consecutiveWorkouts++;
       prev=DayType.MEDIUM;
     }
     else if(prev==DayType.MEDIUM && l>0) {
       schedule[i]=lightList.remove(0);
       l--;
       consecutiveWorkouts++;
       prev=DayType.LIGHT;
     }
     
     else if(h>0) {
       schedule[i]=heavyList.remove(0);
       h--;
       consecutiveWorkouts++;
       prev=DayType.HEAVY;
     }
     else if(m>0) {
       schedule[i]=mediumList.remove(0);
       m--;
       consecutiveWorkouts++;
       prev=DayType.MEDIUM;
     }
     else if(l>0) {
       schedule[i]=lightList.remove(0);
       l--;
       consecutiveWorkouts++;
       prev=DayType.LIGHT;
     }
     else {
       schedule[i]=null;
       consecutiveWorkouts=0;
       prev=DayType.REST;
     }
   }
   return schedule;
  }
}


/**
for(int i=0;i<trainingDays;i++) {
if(heavyDayIndices.contains(i) && schedule[i]==null) {
  for(Workout x: heavyList) {
    if(!Arrays.asList(schedule).contains(x)) {
    schedule[i]=x;
    break;
    }
  }
}
}

for(int i=0;i<trainingDays;i++) {
if(schedule[i]==null) {
for(Workout x: lightList) {
  if(!Arrays.asList(schedule).contains(x)) {
    schedule[i]=x;
    break;
  }
}
}
}

for(int i=0;i<trainingDays;i++) {
if(schedule[i]==null) {
for(Workout x: mediumList) {
  if(!Arrays.asList(schedule).contains(x)) {
    schedule[i]=x;
    break;
  }
}
}
}


return schedule;
**/