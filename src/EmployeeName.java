import java.util.*;

public class EmployeeName extends App{

  ArrayList<String> names = new ArrayList<String>();

  public void Addname(String name) {
    
    this.names.add(name);

    
  }

  public void printNames() {
   
    String name = names.get(0);
      System.out.println(name);
    
  }




}
