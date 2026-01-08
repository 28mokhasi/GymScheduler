import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class BlockManager {
private Map<Workout,Integer>lastBlockUsed;
private int currentWeek;
private int currentBlock;
private Map<Integer, Set<Movement>> blockUsedPatterns;

public BlockManager(int x, Map<Workout,Integer> y) {
  currentBlock=x;
  lastBlockUsed=y;
  blockUsedPatterns = new HashMap<>();
}
public void setWeek(int week) {
  currentWeek=week;
}
public boolean eligibilityRule(Workout workout) {
  Integer last = lastBlockUsed.get(workout);
      if( last!=null && last==currentBlock) return false;
      return true;
      
}
public void setBlock(int x) {
  currentBlock=x;
}
public int getCurrentBlock() {
  return currentBlock;
}
public boolean patternRule(Movement movement) {
  return !blockUsedPatterns
      .getOrDefault(currentBlock, new HashSet<>())
      .contains(movement);
}

public void markPatternUsed(Movement movement) {
  blockUsedPatterns
      .computeIfAbsent(currentBlock, k -> new HashSet<>())
      .add(movement);
}

public void markAsUsed(Workout w) {
  lastBlockUsed.put(w, currentWeek);
  Movement pattern = w.getExercises().iterator().next().getMovementPattern();
  markPatternUsed(pattern);
}

}
