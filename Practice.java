
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.BiFunction;
import java.util.function.BinaryOperator;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.IntUnaryOperator;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.function.UnaryOperator;
import java.util.function.BinaryOperator;
import java.util.function.DoubleBinaryOperator;

public class Practice {

    public static void main(String[] args) {

        //contd from arrays....
        //fixed size length
        //left size array declarion and right side, size declartion 
        // int[]a  OR int a[] both valid 
        int[] arr = new int[3];//initially all values 0 
        int[] arr1 = {1, 2, 3};

        //now this stores reference types not actual string themselves
        String[] names = {"Rahul", "Amit", "Priya"};

        //eg : 
        // Account[] accounts = new Account[2]; //initially contains null
        // accounts[0] = new Account();
        //default values iniitialized are 
        //float,dobuel -> 0.0 , inrt -> 0 ,boolean ->false,String[],Intger[]->null
        //if accessed any outer array index,throws : 
        // ArrayIndexOutOfBoundsException
        // array has .length and not method
        int[][] grid = new int[2][3];
        grid[0][1] = 5; // First row, second column
        grid[1][0] = 8; // Second row, first column

        // for (int i = 0; i < 2; i++) {
        //     for (int j = 0; j < 3; j++) {
        //         System.out.print(grid[i][j]+" ");
        //     }
        //     System.out.println();
        // }
        // System.out.println();
        //rows can have jagged array ,(different length)
        int[][] marks = {
            {10, 20},
            {30},
            {40, 50, 60}
        };

        // for(int row = 0; row < marks.length; row++) {
        //     for (int col = 0; col < marks[row].length; col++) {
        //         System.out.print(marks[row][col] + " ");
        //     }
        //     System.out.println();
        // }
        //other way to create
        // int[][] rows = new int[2][]; // Outer array only. Both row references are null.
        // rows[0] = new int[3];       // Allocate the first row
        // rows[1] = new int[1];       // Allocate the second row
        //Reading rows[0][0] before allocating rows[0] would throw NullPointerException
        //concepts ; 
        int[] a = {10, 20};
        int[] b = a;       // Both variables refer to the same array
        b[0] = 99;
        // System.out.println(a[0]); // 99

        int[] copy = a.clone();   // A separate array
        copy[0] = 7;
        // System.out.println(a[0]); // 99

        // System.out.println(Arrays.toString(a));
        // System.out.println(Arrays.deepToString(marks));
        // Arrays.equals(a, b)	Compares corresponding elements in order
        //Arrays.deepEquals(a, b)	Compares nested array contents recursively.
        // Arrays.sort(a)	Sorts the original array in place. Returns void.
        //Arrays.binarySearch(a, key)	Searches a sorted array.
        // Arrays.copyOf(a, newLength)	Creates a separate array, truncating or padding with default values.
        //Arrays.fill(a, value)	Assigns the given value to every slot.
        // 3. equals()
        int[] c = {10, 20, 30};
        int[] d = {10, 20, 30};
        // System.out.println("equals: " + Arrays.equals(c, d));//true

        // 4. deepEquals()
        int[][] e = {{10, 20}, {30, 40}};
        int[][] f = {{10, 20}, {30, 40}};
        // System.out.println("deepEquals: " + Arrays.deepEquals(e, f));

        // 5. sort()
        int[] g = {50, 10, 40, 20, 30};
        Arrays.sort(g);
        // System.out.println("sort: " + Arrays.toString(g));

        // 6. binarySearch()
        int index = Arrays.binarySearch(g, 30);
        // System.out.println("binarySearch: " + index);

        // 7. copyOf()
        int[] h = Arrays.copyOf(g, 7);
        // System.out.println("copyOf: " + Arrays.toString(h));

        // 8. fill()
        int[] i = {1, 2, 3, 4};
        Arrays.fill(i, 99);
        // System.out.println("fill: " + Arrays.toString(i));

        ///new int[-1]	Compiles, then throws NegativeArraySizeException
        /// 
        /// 
        /// int[] a = {1, 2}; 
        // int[] b = {1, 2}; 
        // Is a == b true?	
        // False. 
        // They are separate array objects. Arrays.equals(a, b) is true.


        // int[] a = {1, 2}; for (int x : a) x *= 2; What’s in a?
        //values modifies

        // Q -> Arrays.asList(new int[]{1, 2, 3}).size()
        // the size is 1, as entire int[] is an single array 

        //fix : Arrays.asList(1, 2, 3).size()


        int myArray2[] = {10, 20, 30};

        //start from here :
        //enums : 
        enum PizzaSize {
            SMALL, MEDIUM, LARGE
        }
        // PizzaSize size = PizzaSize.MEDIUM;
        //PizzaSize selected = null; also compiles because enums are reference types
        //AS IT  is reference 

        //== compares whether both references point to the same enum constant
        //Java compares two references. It is perfectly valid to compare a null reference with an object reference
        // System.out.println(size == PizzaSize.MEDIUM);// true
        // System.out.println(size.equals(PizzaSize.MEDIUM)); // true
        // size = null;
        // System.out.println(size == PizzaSize.MEDIUM);      // false
        // size.equals(PizzaSize.MEDIUM);                  // NullPointerException

        //methods : 
        // for (PizzaSize p :PizzaSize.values()){
        //     System.out.println(p);
        // }
        // System.out.println(PizzaSize.valueOf("MEDIUM"));//string -> enum constants(case sensitive)
        // System.out.println(PizzaSize.MEDIUM.toString());
        // System.out.println(PizzaSize.MEDIUM.name()); //returs name of enum -> MEDIUM (returns a String )
        // System.out.println(PizzaSize.MEDIUM.ordinal()); //prints 1
        // System.out.println(PizzaSize.SMALL.compareTo(PizzaSize.LARGE)); //subtracts ordinal position
        //By default, toString() returns the same value as name().
        //can override toString() but not name() method 
        enum Pizzza {
            Small(100, 10.0), MEDIUM(250, 20.5), LARGE(390, 30.2);
            private final int price;
            private final double discountPrice;

            Pizzza(int price, double discountPrice) {
                this.price = price;
                this.discountPrice = discountPrice;
            }

            public int getPrice() {
                return price;
            }

            public double getDiscountPercent() {
                return discountPrice;
            }
        }
        // Pizzza p1 = Pizzza.LARGE;
        // System.out.println(p1);//large
        // System.out.println(Arrays.toString(p1.Small.values()));//small medium large

        //q  -> 
        // What is PizzaSize.values().length? ->3 (returns arrays )
        // Does PizzaSize.valueOf("large") return LARGE? -> 
        //No. It throws IllegalArgumentException because the lookup is case-sensitive.
        //What does PizzaSize.LARGE.compareTo(PizzaSize.SMALL) tell you?
        //poitive as large ordinal is greater 
        //If you override MEDIUM.toString() to display "Medium size", does PizzaSize.valueOf("Medium size") work?
        //No. valueOf() still expects "MEDIUM", the declared name
        //What does PizzaSize s = null; System.out.println(s == PizzaSize.SMALL); print?
        //false as refernce compaison works evn when s is null 
        //java lambdas 
        //A functional interface can absolutely be declared inside a class
        //functional interface is an interface that contains exactly one abstract method
        //Use functional interfaces when you want to pass behavior (logic) as an argument to a method.
        //adv : You can change the behavior of a method without changing the method itself.
        //Outside a class (top-level interface).
        // Inside a class (member interface).
        // Inside another interface
        //eg-1
        @FunctionalInterface
        interface Operation {

            double add(double a, double b);
        }
        Operation addd = (x, y) -> x + y;
        // System.out.println(addd.add(2.0, 3.0));

        //eg-2 
        // 
        // class Calculator {

        //     @FunctionalInterface
        //     interface Operation {
        //         double calculate(double a, double b);
        //     }

        //     static double doOperation(double a, double b, Operation operation) {
        //         return operation.calculate(a, b);
        //     }

        //     public static void main(String[] args) {
        //         Operation add = (x, y) -> x + y;
        //         Operation subtract = (x, y) -> x - y;
        //         Operation multiply = (x, y) -> x * y;
        //         Operation divide = (x, y) -> x / y;

        //         // System.out.println(doOperation(12, 4, multiply));          // 48.0
        //         // System.out.println(doOperation(12, 4, (x, y) -> x / y));   // 3.0
        //     }
        // }


        //type A : function  – Take input and return outpu
        //Method used: apply()
        Function<String,Integer> returnLen = s -> s.length() ;
        System.out.println(returnLen.apply("lllll"));

        //tpye B. Predicate – Check a condition
        Predicate<Integer>even = n -> n%2 == 0 ;
        System.out.println(even.test(3)); //false 

        //tpye c : Supplier – Produce a value
        //Use when: You don't have any input, but want to generate or return a value.

        Supplier<Double> random = () -> Math.random();
        System.out.println(random.get());


        //type  D. Consumer – Accept a value and perform an action
        //You want to perform an operation on a value but don't need to return anything.

        Consumer<String>print =s-> System.out.println("consumer printed "+s);
        print.accept("Java");


        //type E. BiFunction – Take two inputs and return a result
        //You need two inputs and want to produce a result.

        BiFunction<Integer, String, String> result =(n, s) -> s + n;
        //firstArg :firstinput , secondArg:secondInput, third : return type 
        System.out.println(result.apply(3, "A"));

        //F. UnaryOperator – Input and output have the same type
        //Use when: You want to modify a value but keep its type unchanged

        UnaryOperator<String> change = s -> s.strip();
        System.out.println(change.apply(" Java "));

        //type F. BinaryOperator – Two inputs of the same type, same output type
        BinaryOperator<Integer> addBi = (at, bt) -> at + bt;
        System.out.println(addBi.apply(10, 20));


        //H. DoubleBinaryOperator – Work with two primitive doubles
        //You want to perform calculations using two double values
        DoubleBinaryOperator mul = (ah,bh)->ah+bh;
        System.out.println(mul.applyAsDouble(10.0, 20.0));


        //egs : 
        Predicate<Integer> greaterThan40 = n -> n > 40;

    Predicate<Integer> lessThan90 = n -> n < 90;

    Predicate<Integer> res =
        greaterThan40.and(lessThan90);

    System.out.println(res.test(60));
    System.out.println(res.test(95));
    Predicate<Integer> positive = n -> n > 0;

    System.out.println(positive.negate().test(5));
            Function<String, String> upper =
        s -> s.toUpperCase();

    Function<String, String> addText =
        s -> s + " JAVA";

    Function<String, String> finalResult =
        upper.andThen(addText);

    System.out.println(finalResult.apply("hello"));

    // Capturing outside variables

    // This is an important Java interview and exam topic.

    // A lambda can access local variables declared outside it.

    // But the local variable must be final or effectively final.
    // Example 1: Effectively final variable
    // java

    
    // int bonus = 10;
    // IntUnaryOperator addBonus =
    // marks -> marks + bonus;
    // System.out.println(addBonus.applyAsInt(50));
    //  //60 output 

    // //but in this eg : 
    // int bonus = 10;

    // IntUnaryOperator addBonus =
    //     marks -> marks + bonus;
    // bonus = 20;  // Error
    // Because the lambda captures bonus, and we later reassign it.
    // Java does not allow this.

    //EG : 
    List<String> saved = new ArrayList<>();

Consumer<String> save =
    name -> saved.add(name);

save.accept("Kai");
save.accept("Raj");

System.out.println(saved);

// Output:
// text

// [Kai, Raj]

// Why does this work?

// Because:
// java

// saved.add(name);

// Changes the contents of the list, not the reference stored in saved.

// Think of it this way:

//     Reassigning the local variable is not allowed.

//     Modifying the object it refers to is allowed (provided the object supports modification).

// Example 4: What about this keyword?

// Inside a lambda, this refers to the enclosing object.

// It does not refer to a new object created for the lambda.
// 7. Method References (::)

// Method references are a shorter way of writing certain lambda expressions.

// Suppose you have:
// java

// s -> Integer.parseInt(s)

// You can write:
// java

// Integer::parseInt

// Both do the same thing.

// There are four common types.
// A. Static method reference
// java

// Function<String, Integer> convert =
//     Integer::parseInt;

// System.out.println(convert.apply("100"));

// Output:
// text

// 100

// Equivalent lambda:
// java

// s -> Integer.parseInt(s)

// B. Instance method reference on a specific object
// java

// Consumer<String> print =
//     System.out::println;

// print.accept("Hello Java");

// Output:
// text

// Hello Java

// Equivalent lambda:
// java

// s -> System.out.println(s)

// Here, System.out is the existing object.
// C. Instance method reference on the input object
// java

// Function<String, Integer> length =
//     String::length;

// System.out.println(length.apply("Java"));

// Output:
// text

// 4

// Equivalent lambda:
// java

// s -> s.length()

// Here, the input String itself becomes the object on which length() is called.
// D. Constructor reference
// java

// Supplier<ArrayList<String>> list =
//     ArrayList::new;

// ArrayList<String> result = list.get();

// result.add("Java");

// System.out.println(result);

// Output:
// text

// [Java]

// Equivalent lambda:
// java

// () -> new ArrayList<>()

// 8. Method references can receive arguments

// Java automatically passes the arguments to the referenced method.

// Example 1:
// java

// ToIntFunction<String> decimal =
//     Integer::parseInt;

// System.out.println(decimal.applyAsInt("12"));

// Output:
// text

// 12

// Example 2:
// java

// IntBinaryOperator max = Math::max;

// System.out.println(max.applyAsInt(4, 7));

// Output:
// text

// 7

// But what if you want to pass an additional fixed argument?

// For example, convert a binary string into an integer.
// java

// ToIntFunction<String> binary =
//     s -> Integer.parseInt(s, 2);

// System.out.println(binary.applyAsInt("101"));

// Output:
// text

// 5

// Why not simply use Integer::parseInt?

// Because we need to supply an additional argument 2, which specifies the number system.

// A lambda is more suitable here.












    }
}
