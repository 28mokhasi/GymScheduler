import java.util.ArrayList;
import java.util.List;

public class Node {
private int fatigue;
private List<Workout> workouts = new ArrayList<>();
private boolean isRed;
private Node left;
private Node right;
private Node parent;

public Node(int f, Workout w) {
  fatigue=f;
  isRed=true;
  workouts.add(w);
  left=null;
  right=null;
  parent=null;
}

public void setColor(boolean x) {
  isRed=x;
}
public boolean isRed() {
  if(this.isRed) {
    return true;
  }else {
    return false;
  }
}

public Node getRight() {
  return right;
}
public Node getLeft() {
  return left;
}
public Node getParent() {
  return parent;
}
public int getFatigue() {
  return fatigue;
}
public void addWorkouts(Workout w) {
  workouts.add(w);
}
public void setParent(Node parent) {
  this.parent=parent;
}
public void setRight(Node right) {
  this.right=right;
}
public void setLeft(Node left) {
  this.left=left;
}
public List<Workout> returnWorkouts(){
  return this.workouts;
}

}
