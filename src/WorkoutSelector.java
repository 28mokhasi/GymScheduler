import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class WorkoutSelector {
  private RBTimplementation RBT;
  private int trainingDays;
  private BlockManager bM;
  private List<Workout>lightList= new ArrayList<Workout>(); 
  private List<Workout>heavyList= new ArrayList<Workout>();   
  private List<Workout>mediumList= new ArrayList<Workout>(); 
  private int maxAllowedLight =0;
  private int maxAllowedMedium =0;
  private int maxAllowedHeavy =0;
  private UserGoal goal;
  private Set<Movement> usedPatterns = new HashSet<>();

  
  

  public WorkoutSelector(RBTimplementation RBT, int days, BlockManager blockManager,UserGoal goal) {
    this.RBT=RBT;
    trainingDays=days;
    bM=blockManager;
    this.goal=goal;
  }
  public boolean goalOriented(Workout w) {
    switch(goal) {
      case STRENGTH: return classify(w)>=2;
      case FAT_LOSS: return classify(w)!=3;
      case ENDURANCE: return classify(w)==1 || classify(w)==2;
    }
    return false;
  }
  
  
  public void RBTtraversal(int days) {
    lightList.clear();
    heavyList.clear();
    mediumList.clear();
    usedPatterns.clear();

    
    if(days<=3) {
      maxAllowedLight=0;
      maxAllowedMedium=1;
      maxAllowedHeavy=2;
    }
    else if(days==4) {
      maxAllowedLight=0;
      maxAllowedMedium=2;
      maxAllowedHeavy=2;
    }
    else if(days==5) {
      maxAllowedLight=0;
      maxAllowedMedium=1;
      maxAllowedHeavy=4;
    }
    else if(days==6) {
      maxAllowedLight=2;
      maxAllowedMedium=2;
      maxAllowedHeavy=2;
    }
    
    /**
    switch(goal) {
      case STRENGTH: maxAllowedHeavy=4;maxAllowedMedium=3;maxAllowedLight=2;break;
      case FAT_LOSS: maxAllowedHeavy=4;maxAllowedMedium=3;maxAllowedLight=3;break;
      case ENDURANCE: maxAllowedHeavy=4;maxAllowedMedium=2;maxAllowedLight=4;break;
      
    }
     **/
    traverseLH(RBT.getRoot());
    traverseHL(RBT.getRoot());
    traverseMid(RBT.getRoot());
  }
  public int classify(Workout w) {
    int x=w.getFatigue();
    boolean isC=false;
    boolean hasBigCompound=false;
    for(Exercise y : w.getExercises()) {
      if(y.isCompound() && y.getIntensity()>=3) {
        hasBigCompound=true;
      }
    }
    if(x>=9 && hasBigCompound) {
      return 3;
    }
    else if(x>=6) {
      return 2;
    }
    else {
      return 1;
    }
  }
  public List<Workout> traverseLH(Node n) {
    if(maxAllowedLight==lightList.size()) {
      return lightList;
    }
    if(n!=null) {
      traverseLH(n.getLeft());
      for(Workout x :n.returnWorkouts()) {
        if(classify(x)==1) {
          if(lightList.size()<maxAllowedLight) {
            if(!lightList.contains(x)) {
              if(!bM.eligibilityRule(x)) continue;
                if(!goalOriented(x)) continue;
                if (usedPatterns.contains(x.getExercises()
                    .iterator().next().getMovementPattern())) {
                continue;
            }
                lightList.add(x);
                usedPatterns.add(
                    x.getExercises().iterator().next().getMovementPattern()
                );

            }
          }
          
        }
      }
      traverseLH(n.getRight());
    }
    return lightList;
  }
  public List<Workout> traverseHL(Node n) {
    if(maxAllowedHeavy==heavyList.size()) {
      return heavyList;
    }
    if(n!=null) {
      traverseHL(n.getRight());
      for(Workout x :n.returnWorkouts()) {
        if(classify(x)==3) {
          if(heavyList.size()<maxAllowedHeavy) {
            if(!heavyList.contains(x)) {
              if(!bM.eligibilityRule(x)) continue;
              if(!goalOriented(x)) continue;
              if (usedPatterns.contains(x.getExercises()
                  .iterator().next().getMovementPattern())) {
              continue;
          }
                heavyList.add(x);
                usedPatterns.add(
                    x.getExercises().iterator().next().getMovementPattern()
                );
              
            }
          }
        }
      }
      traverseHL(n.getLeft());
    }
    return heavyList;
  }
  
  public List<Workout> traverseMid(Node n) {
    if(maxAllowedMedium==mediumList.size()) {
      return mediumList;
    }
    if(n!=null) {
      traverseMid(n.getRight());
    for(Workout x :n.returnWorkouts()) {
      if(classify(x)==2) {
        if(mediumList.size()<maxAllowedMedium) {
          if(!mediumList.contains(x) && !heavyList.contains(x) && !lightList.contains(x)) {
            if(!bM.eligibilityRule(x)) continue;
            if(!goalOriented(x)) continue;
            if (usedPatterns.contains(x.getExercises()
                .iterator().next().getMovementPattern())) {
            continue;
        }
              mediumList.add(x);
              usedPatterns.add(
                  x.getExercises().iterator().next().getMovementPattern()
              );
          }
        }
      }
    }
    traverseMid(n.getLeft());
    }
    return mediumList;
  }
  
  
  public List<Workout> getLightList(){
    return lightList;
  }
  public List<Workout> getMediumList(){
    return mediumList;
  }
  public List<Workout> getHeavyList(){
    return heavyList;
  }
  
  
}

