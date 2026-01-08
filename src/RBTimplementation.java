import java.util.HashMap;
import java.util.Map;
import java.util.Set;
public class RBTimplementation {
  private Node root;
  
  public RBTimplementation() {
     root=null;
    
  }
  
  public Node getRoot() {
    return root;
  }
  
  public void insert(Workout w) {
    int k=w.getFatigue();
    Node n = new Node(k,w);
    if(root==null) {
      root=n;
      n.setColor(false);
      return;
    }
    Node current=root;
    Node parent = null;
    while(current!=null) {
      if(n.getFatigue()>current.getFatigue()) {
        parent=current;
        current=current.getRight();
      }
      else if(n.getFatigue()<current.getFatigue()) {
        parent =current;
        current=current.getLeft();
      }
      else if(n.getFatigue()==current.getFatigue())  {
        current.addWorkouts(w);
        return;
      }
    }
    if(parent.getFatigue()>n.getFatigue()) {
      parent.setLeft(n);
      n.setParent(parent);
      n.setColor(true);
    }else {
      parent.setRight(n);
      n.setParent(parent);
      n.setColor(true);
    }
    fixAfterInsert(n);
    root.setColor(false);
    
    
  }

  public void fixAfterInsert(Node n) {
    while(n!=root && n.getParent().isRed()) {
      Node parent=n.getParent();
      Node grandparent= parent.getParent();
      Node uncle;
      if(grandparent.getLeft()==parent) {
         uncle = grandparent.getRight();
      }
      else {
         uncle=grandparent.getLeft();
      }
      if((uncle!=null && uncle.isRed())) {
        parent.setColor(false);
        uncle.setColor(false);
        grandparent.setColor(true);
        n=grandparent;
        continue;
      }
      boolean checkInner1 = grandparent.getLeft()==parent;
      boolean checkInner2 = parent.getRight()==n;
      boolean checkInner3 = grandparent.getRight()==parent;
      boolean checkInner4 = parent.getLeft()==n;
      if((uncle==null || !uncle.isRed()) && checkInner1 && checkInner2) {
          rotateLeft(parent);
          n=parent;
        }
      else if((uncle==null || !uncle.isRed()) && checkInner3 && checkInner4) {
          rotateRight(parent);
          n=parent;
      }
      if((uncle==null || !uncle.isRed()) && ((grandparent.getLeft()==parent && parent.getLeft()==n)||
          (grandparent.getRight()==parent && parent.getRight()==n))) {
        parent.setColor(false);
        grandparent.setColor(true);
        if(grandparent.getLeft()==parent && parent.getLeft()==n) {
          rotateRight(grandparent);
        }
        else if(grandparent.getRight()==parent && parent.getRight()==n) {
          rotateLeft(grandparent);
        }
      }
      
    }
    root.setColor(false);
    
  }
  public void rotateLeft(Node x) {
    Node y=x.getRight();
    Node temp=y.getLeft();
    x.setRight(temp);
    if(temp!=null) {
      temp.setParent(x);
    }
    y.setParent(x.getParent());
    if(root==x) {
      root=y;
    }
    else {
      if(x.getParent().getLeft()==x) {
        x.getParent().setLeft(y);
      }
      else {
        x.getParent().setRight(y);
      }
    }
    y.setLeft(x);
    x.setParent(y);
  }
  
  public void rotateRight(Node x) {
    Node temp1=x.getLeft();
    Node temp2 = temp1.getRight();
    x.setLeft(temp2);
    if(temp2!=null) {
      temp2.setParent(x);
    }
    temp1.setParent(x.getParent());
    if(root==x) {
      root=temp1;
    }else {
      if(x.getParent().getLeft()==x) {
        x.getParent().setLeft(temp1);
      }
      else {
        x.getParent().setRight(temp1);
      }
    }
    temp1.setRight(x);
    x.setParent(temp1);
  }
  
  
  
}
