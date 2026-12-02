
import java.util.Arrays;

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

        System.out.println(Arrays.toString(a));
        System.out.println(Arrays.deepToString(marks));

        // Arrays.equals(a, b)	Compares corresponding elements in order
        //Arrays.deepEquals(a, b)	Compares nested array contents recursively.
        // Arrays.sort(a)	Sorts the original array in place. Returns void.
        //Arrays.binarySearch(a, key)	Searches a sorted array.
        // Arrays.copyOf(a, newLength)	Creates a separate array, truncating or padding with default values.
        //Arrays.fill(a, value)	Assigns the given value to every slot.

        // 3. equals()
        int[] c = {10, 20, 30};
        int[] d = {10, 20, 30};
        System.out.println("equals: " + Arrays.equals(c, d));//true

        // 4. deepEquals()
        int[][] e = {{10, 20}, {30, 40}};
        int[][] f = {{10, 20}, {30, 40}};
        System.out.println("deepEquals: " + Arrays.deepEquals(e, f));

        // 5. sort()
        int[] g = {50, 10, 40, 20, 30};
        Arrays.sort(g);
        System.out.println("sort: " + Arrays.toString(g));

        // 6. binarySearch()
        int index = Arrays.binarySearch(g, 30);
        System.out.println("binarySearch: " + index);

        // 7. copyOf()
        int[] h = Arrays.copyOf(g, 7);
        System.out.println("copyOf: " + Arrays.toString(h));

        // 8. fill()
        int[] i = {1, 2, 3, 4};
        Arrays.fill(i, 99);
        System.out.println("fill: " + Arrays.toString(i));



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
        PizzaSize selected = PizzaSize.MEDIUM;
        //PizzaSize selected = null; also compiles because enums are reference types


    }
}
