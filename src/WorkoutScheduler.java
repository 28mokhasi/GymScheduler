import java.time.LocalDate;
import java.util.Collection;
import java.util.Set;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.LinkedList;
import java.util.ArrayList;


public class WorkoutScheduler {
   private Map<Workout, Set<Workout>> adjacencyList =  new HashMap<>();
   private Map<Workout, Integer> inDegree =  new HashMap<>();
   
   public WorkoutScheduler(Collection<Workout> workouts) {
     for(Workout x : workouts) {
       adjacencyList.put(x,new HashSet<>());
       inDegree.put(x, 0);
     }
     
   }
   public void addEdges(Workout from, Workout to) {
     if(!adjacencyList.get(from).contains(to)) {
       adjacencyList.get(from).add(to);
       inDegree.put(to, inDegree.get(to)+1);
     }
   }
   public void buildEdges() {
     for(Workout x : adjacencyList.keySet()) {
       for(Workout y : adjacencyList.keySet()) {
         if(x==y) {
           continue;
         }
         boolean overlap=false;
         for(Exercise a : x.getExercises()) {
           for(Exercise b : y.getExercises()) {
             for(MuscleGroups c: a.getMuscleGroups()) {
               for(MuscleGroups d: b.getMuscleGroups()) {
                 if(c==d) {
                   overlap=true;
                 }
                 
               if(overlap==true) {break;}}
               if(overlap==true) {break;}}
             if(overlap==true) {break;}}
           if(overlap==true) {break;}}
         if(!overlap) {continue;}
         if(x.getFatigue()>=y.getFatigue()) {
           addEdges(x,y);
         }else {
           addEdges(y,x);
       }
         }
     }
   }
   
   public ArrayList<Workout> topologicalSort(){
     Map<Workout, Integer> update = new HashMap<>();
     update.putAll(inDegree);
     LinkedList<Workout> queue =  new LinkedList<>();
     ArrayList<Workout> wkList = new ArrayList<Workout>();
     for(Workout item : update.keySet()) {
       if(update.get(item)==0) {
         queue.add(item);
       }
     }
     while(!queue.isEmpty()) {
       Workout x = queue.pop();
       wkList.add(x);
       for (Workout y :adjacencyList.get(x)) {
         update.put(y, update.get(y)-1);
         if(update.get(y)==0) {
           queue.add(y);
         }
       }
       
       }
     if(wkList.size()==adjacencyList.keySet().size()) {
       return wkList;
     }
     
    return null;
     
   }
   
   
}
