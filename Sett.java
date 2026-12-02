import java.util.HashSet;
import java.util.Set;
 

public class Sett {

    public static void main(String[] args) {
        
        Set<String> food = new HashSet<>();//no order preserved 
        System.out.println(food.add("Pasta"));      // true
        System.out.println(food.add("Noodles"));    // true
        System.out.println(food.add("Pasta"));      // false
        System.out.println(food.contains("Pasta")); // true
        System.out.println(food.size());            // 2
        System.out.println(food.remove("Burger"));  // false
        System.out.println(food.remove("Pasta"));   // true
        System.out.println(food.isEmpty());         // false
    }

}
