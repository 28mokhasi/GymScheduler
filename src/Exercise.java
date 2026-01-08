import java.util.Set;
public class Exercise {
  private String name;
  private Set<MuscleGroups> muscleGroups; //must have at least 1 muscle group
  private Movement movementPattern;
  private int intensityValue; //must be positive
  private int fatigue; 
  private boolean compoundVsIsolation;
  private Movement pattern;

  public Exercise(String name,Set<MuscleGroups> muscleGroups,int intensityValue,
      int fatigue,boolean compoundVsIsolation,Movement pattern ) {
    this.name=name;
    this.muscleGroups=muscleGroups;
    this.intensityValue=intensityValue;
    this.fatigue=fatigue;
    this.compoundVsIsolation=compoundVsIsolation;
    this.pattern=pattern;
  }
  
  public Set<MuscleGroups> getMuscleGroups(){
    return muscleGroups;
  }
  public boolean isCompound() {
    return this.compoundVsIsolation;
  }
  public Movement getMovementPattern() {
    return this.pattern;
  }
  public int getIntensity() {
    return this.intensityValue;
  }
  public String getName() {
    return this.name;
  }
}
