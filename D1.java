// package com.infy;

import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.TreeSet;

//2darrays,datetime,regex,string methods,
public class D1 {

    public static void main(String args[]) {

// 		double re=sqrt(2);//by default its 
// //		char a = "av";
// 		boolean isActive = false;
// 		String n1="dfs";
        // int[] a1= {1,2,2};
        // int []a2=a1;
        // a2[1]=1; //shared memory 
//		for(int i=0;i<3;i++) {
//			System.out.println(a2[i]);
//		}
        // int ba=100;
        // double b=ba; //automatic widening 
        // var g="dfs" ;//need to assign during declaration 
        // g="adw";
//		g=23 //invalid
        //type casting 
//		int baa=(int)b //explicit
        //WrapperClasses:Integer,Boolean,Long,Float...
        //used with collections,generics,utility methods 
//		EG: int abb=Integer.parseInt("213");
        //autoboxing (from primitive to wrapper obj auto 
        // int q=10;
        // Integer in=q;
//		System.out.println(in);
        //unboxing (opposite)
        //int values cannot be used in place of bolean expressions 
        //implicit type convnersion betwen numberic and boolean not possible 
        //boolean = (int)1 ; int c=(int) true /// error 
        //cannot redeclare a local variable in an overllaping local scope 
//		int r=1;
//		if(true) {
//			int r=1; error 
//		}
//		System.out.println(r);
//		System.out.println(010); // 8 (treated as octal literal
//		byte bb=1;byte cc=3;
//		int y=bb+cc;
//		byte y=bb+cc;// + promotes to int
//		System.out.println(y);
        //numeric promotion 
        //byte + byte ->int (same for short+shrot,char+char)
        //
        //byte a =1 ; a+=1 ;  (valid) -> += automatic type casting 
        // not valid -> byte a = a+1 (invalid)
//		int a= 10 ; a+=2.9; System.out.println(a); ->12
        //
//		Customer customer1 = new Customer(999,"K123","Katy",7865l,"21A, Downtown, LA");
        //control strcuturews 
//		if(true) 
//			System.out.println(1);
        // int h=5;
        // ; acts as an empty statement
//		if(true);{
//			System.out.println(h);
//		}
        //default not necessary 
        // int l=10;
//		switch(l){
//			case b://emty - error 
//			
//			System.out.println("here");
//		}
        //also default ccan be placed anywhere in switch sattemnt 
        int a = 1;
//		switch(a) {
//			default :
//				System.out.println("valid");
//			case 1:
//				System.out.println("valid");
//		}

//		int day=2;
//		int result = switch(day){
//			case 1 -> 1;
//			case 2 -> 2;
//			default-> 9;
//		};
//		System.out.println(result);
//		for(int val:a1) { //for Each
//			System.out.println(val);
//		}
        //Strings  (final ,immutable class in java.lang)
        // strip,strip,leading,...trailing
        //
        String s = "Java";
        s.concat("Temp"); // if printed using this , then returns the updated result(not updated string)
//		System.out.println(s); // still Java

        String aa = "Java", bb = "Java";
        String c = new String("Java");
//		System.out.println(aa==bb); // true (same reference
//		System.out.println(aa==c); // false  (diff as  ref(stirng )!== ref(stringpool )
//		System.out.println(aa==c.intern()); // true (if used .intern()) method  
        //.intern() method returns same reference of string if exists already, if not ,
        //registers the string in the pool

//		System.out.println(aa.equals(bb));//true , compares values 
//		System.out.println(aa.equalsIgnoreCase(bb));//true, with case ignored 
//		System.out.println(aa.compareTo(bb)); // compares using lexicographical order 
        //0 -> equal , neg result -> lexico(a) < lexico(b) , 
        // pos result -> lexico(a) > lexico(b) , 
//		System.out.println(Objects.equals(aa,bb));//true (null handling )
//		System.out.println("Java"==aa.intern());// true 
        //if used .intern() on normal string aa, returns the same string reference 
        //methods : 
        String ss = "Java Programming";
//		System.out.println(ss.length());
//		System.out.println(ss.charAt(0)); //char at index
//		System.out.println(ss.substring(0,4)); //[st,end)
//		System.out.println(ss.indexOf("a")); //first occ -> 1
//		System.out.println(ss.lastIndexOf("a")); // last occ -> 10 
//		System.out.println(ss.contains("a"));

        //ss.startsWith() , endsWith()
        //t.isEmpty())
//		System.out.println("starts wih offset: "+ "JAVASE".startsWith("SE",4));
//		System.out.println("starts indexOf with offset: "+ "JAVASE".indexOf("SE",4));
//		System.out.println("last index from index "+"JAVASE".lastIndexOf("A",4)); //till 4 
//		System.out.println("java".repeat(0)); // ""
//		 if supplied -1,IllegalArgumentException
        //transforming 
        //toUpperCase() , toLowerCase(),
//		.trim(" Java")   //Java , same for .strip();
        //.replace("a","o") => all occurrences gets replaced 
        //Q -> "a1b2".replace("\\d","); -> ab 
//		.split(",") // => split by ","
        // "ha".repeat(3); //hahaha
//		System.out.println(Arrays.toString("a,b,c,,".split(",",2)));
        String[] ar = ("Kava,sdf, dasf").split(",", -1);
        String[] arr = ("Kava,sdf, dasf").split(",", 2);
        for (int i = 0; i < ar.length; i++) {
            System.out.println(ar[i]);
        } // ["Kava","sdf","dasf"]
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }// ["Kava","sdfdasf"]
        //strip(regex) return type = String[]

        //trim,split
//		String.join("-","A","B") ; //A-B-C
//		String.format("%s scored %d","Ram",8); //Ram scored 8
        //split,replace,replaceAll,replaceFirst,matches, uses regular  expressions
        //matches() checks the whole string , not part of it 
        // string also has isBlank() from Java11
        String text = String.valueOf(123); //converts int to string 
        int num = Integer.parseInt("123"); // converts string to int 
        char[] letters = "java".toCharArray(); // ['j','a','v','a']
//		Integer.parseInt("12A") -> throws NumberFormatException

        //StringBuilder -> mutable 
        StringBuilder sb = new StringBuilder();
        for (int i = 1; i <= 3; i++) {
            sb.append(i);
        }
        String result = sb.toString();
//		System.out.println(result);

        // Questions 
        //compile time constant expression : 
        //joining two literals => ("a" + "L") 
        //joining a final constant variable with constant expression -> 
        //fixed(final constant + "va"
        //runtime concatenation : 
        //when done concatenation with a non constant variable(creates in heap )
        //its memory reference is different from the already existing in pool 
        //eg : "jav"+"a" -> compile time 
        //eg : String prefix="sdf";  prefix+"a" <- runtime string reference created in heap  
        //eg : final String fixed="sdf";  fixed+"a" <- final with concatenation so compile time 
        String y = " JAVA ";
//		System.out.println(10+20+"Java"); //30Java
//		System.out.println('A'+'B'); //65+65 = 131
//		System.out.println(""+'A'+'B'); //AB 
//		System.out.println("Java"+10+20); //Java1020
//		System.out.println(10+"Java"+20); //Java1020 

        //"" concats entire string , char + char->Ascii addition ,
        //goes from left to right 
        //eg : 10+20+"JAVA" -> both no from left , 30 , 30 + string -> string conccat 
        //" Java".contains(" Java") -> contains exactly searches along with the trailing space (doesnt trim) 
//		String input = null ;
//		System.out.println(input.equals("Java")); // no obj null reference -> NullPointerException
//		System.out.println("Java".equals(input));// obj reference valid-> null safe 
//		
//		String input="a.b.c";
//		System.out.println(input.replace(".","-")); //treats "-" literal char sequence ,replaces all occurrences
//		System.out.println(input.replaceAll(".","-")); //treats first argument as regular expression ->(string regex,string replacement)
        // . wildcard matches any char 
        String input = "A,B,,";
        System.out.println(input.split(",").length); //split discards trailing empty strings // 2 
//		System.out.println(input.split(",",-1).length); //a limit of -1 preserves them // 4 

        //pending : sp
        //split(regex),replaceAll(String regex,String replacement)
        //replaceFirst,matches,replace,contains,indexOf,startswith,equals,trim,strip
//		String t1="FB",t2="Ea";
//		System.out.println(t1.hashCode() == t2.hashCode()); //true  ->hash collision ,Strings still can share 
//		System.out.println(t1.equals(t2));//false 
//		StringBuilder sb1= new StringBuilder("Java");
//		StringBuilder sb2= new StringBuilder("Java");
//		System.out.println(sb1.equals(sb2)); // false -> obj reference different
//		System.out.println("Java".equals(sb1)); //false  same  ->diff
//		System.out.println(sb1.toString().equals(sb2.toString())); //true converts to string and same reference
//		System.out.println("Java".contentEquals(sb1)); //true ->compares char by char 
//		//contentEquals -> method doesn't exist stringBuilder class 
//		System.out.println(" JAVA".stripLeading());
//		System.out.println(" JAVA    ".stripTrailing());
        //strip --> whitespaces from both ends 
        String f = "\t Java SE\n";
//		System.out.println(f);
//		System.out.println(f.stripLeading().equals("Java SE\n")); //true

        //trim : removes only chars with a code oin less than equal to < u\0020
        //such as space,tabline , \n,and \r (whille other remains)  ( other moethod ) 
        //strip : removes all unicode (leading and trailing 
        //
        //Streams
//		lines() -> returns Stream<String> ,recognizes line terminators and leave them out 
        String tt1 = "Java\r\nPython\nEmpty\nSQL\n";
//		tt1.lines().forEach(line->System.out.print("["+line+"] "));

//		Regex Q 
//		String test= "MYS-InfosysLimited-986767676$:in";
//		System.out.println(test.matches("[A-Z]{3}[-][a-zA-Z]{14}[-][0-9]{9}[$][:](com|in)"));
        //arrays 
        //2d arrays 
        //Date (3m)OBjective
        Set<String> hashSet = new HashSet<>();
        //adding a same element after removal , cahnges its order and appends at end 
        // add(prints true), removes(if not returns false),contains,size
        //random insertion order , 0(1), only 1 null insertable 
        hashSet.add(null); //works fine 
//		System.out.println(hashSet.add(null)); //false 

        //iteration 
//		for(String s : hashSet) {
//			System.out.println(s);
//		}
        Set<String> sp = new HashSet<>(); // true 
//		System.out.println(sp.add(null)); //false

        hashSet.add("item1");
        hashSet.add("item2");
//		System.out.println(hashSet.add("item2")); //adding duplicate same  - false
//		System.out.println(hashSet.contains("item1")); //true 
//		System.out.println(hashSet.contains("item4"));//false
//		System.out.println(hashSet.remove("item1")); //true
        Iterator<String> it = hashSet.iterator();
        while (it.hasNext()) {
            String item = it.next();
//			System.out.print(item+" ");
        }

        //linedHashset -> insertion order preserved,o(1) all , atmost 1 null,
        //compares by hashCode() and equals()
        Set<Integer> linkedHash = new LinkedHashSet<>();
        linkedHash.add(1);
        linkedHash.add(2);

//		#2
        Set<Integer> l1 = new LinkedHashSet<>();
        l1.add(1);
        l1.add(2);
//		System.out.println("checking equal");
//		System.out.println(l1==linkedHash); //false  //compares obj reference -> false 
//		System.out.println(Objects.equals(linkedHash, l1)); //true -> same elements not by reference 
//		System.out.println(linkedHash.equals(l1)); //true -> same elements not by reference 

        //TreeSet -> maintains sorted order,0(nlogn) ops , uses compareTo() or 
        // Comparator.compare() 
        //treeset created with Comparator.nullsFirst(Comparator.naturalOrder()) can store one NULL 
        Set<Integer> treeHashSetWith1Null = new TreeSet<>(Comparator.nullsFirst(Comparator.naturalOrder()));

        Set<Integer> treeHashSet = new TreeSet<>();

        //set operations 
        //union -> a.addAll(b) //adds all els from b 
        //intersection -> a.retainAll(b) -> keeps elements common to A & B
        //difference -> a.removeAll(b) -> elements in A not B 
        ///clear -> a.clear() -> removes all 
		//subset check -> a.containsAll(b) -> checks whether b is a subset of A ->false or true
		
		
		//Set.of("A","B") -> create a unmodifiable set 
		
		
		//q -> two unequal strings with same hashcode can enter a hashset -> true 
		//even if hashcode is equal , it compares Object.equals(a,b) where it 
//		checks if any one is null and then a.equals(b) 
		
		//wherease q.euals(b) doesnt check null first -> NullPointerException if null 
		
		
//		Q -> can two sets be equal if they print in different order : yes 
		//eg : Set<Integer> a = new LinkedHashSet<>(List.of(3,2,1));
//		 Set<Integer>b = new TreeSet<>(List.of(1,2,3));
		//here a.equals(b) & a.hashCode() == b.hashCode() both are true as sum of its elemtn 
		//hashcode , comparing them is independent of their iteration order 
		
		
		//q -> what happens if you change a field used in hashcode() after inserting the object
		//pending 
		
		//q -> TreeSet<Object> doesnt let us mix an Integer and a string
//		Set<Object>s = new TreeSet<>();
//		s.add(10);    // s.add("10"); <- throws error
		
		String n = "\t \n";
        System.out.println(n.isEmpty()); //checks length includnig empty spaces 
        System.out.println(n.strip().isEmpty());//strips blank spaces and isempty() = 0
        System.out.println(n.isBlank()); // checks whether string is only empty or contains white spaces 

        // Integer score = null; //unboxing needs a value (non null) 
        // System.out.println(score); // null
        // int marks = score;         //java.lang.NullPointerException:
        // parseInt(), valueOf(), and intValue()
        //Integer.parseInt("123") takes a String as input and 
        // converts it into a primitive int value (123).
        //Integer.valueOf("123") takes a String as input and 
        // returns an Integer wrapper object representing 123
        Integer phoneNo = 33123434;
        long primiiveLong = phoneNo.longValue(); // Intger -> long 
        Long wrappedLong = primiiveLong; //Integer->long->Long  
        Long z = 1L * phoneNo; //works 

        //wrong ways invalid (compile error ) :
        // Long x = (Long)phoneNo ;
        // Long x = 1LL*phoneNo; 
        //Character Methods : 
        Character letter = 'A';
        Character.isDigit('5');         // true

        Character.isUpperCase(letter);  // true, checks for uppercase
        //if char null -> NullPointerException(for iSuppercase())

        Character.isLowerCase(letter);  // false
        Character.toLowerCase('B');     // 'b'
        letter.toString();              // "A" (String)
        letter.charValue();             // 'A' (primitive char)

        Character aaaa = 'A';
        Character bbbb = 'b';

        System.out.println(Character.compare('A', 'b')); // -33
        System.out.println(aaaa.compareTo(bbbb));              // -33
        //compareTo ,compare -> calculates difference 
        // 65 ->A , 97 -> a 

        Integer ab = 128;
        Integer baa = 128;

        System.out.println(ab == baa);

        Integer aaab = 127;
        Integer baaa = 127;
        Integer caaa = 128;
        Integer daaa = 128;

        // Java maintains a cache of Integer objects 
        // from -128 to 127, and it reuses those objects 
        // whenever the same values are autoboxed.
        System.out.println(aaab == baaa);      // true 
        System.out.println(caaa == daaa);      // usually false, identity is not guaranteed
        System.out.println(caaa.equals(daaa)); // true
        System.out.println(caaa == 128);    // true, c is unboxed to int
        // c is an Integer wrapper object.
        // 128 is a primitive int.
        // Java automatically converts c from Integer to primitive int.
        // This automatic conversion is called unboxing.

        // Q , does this compile ? 
        // List<Number> values = new ArrayList<Integer>();
        //Although Integer is a subtype of Number, List<Integer> is a different type from List<Number>. Use List<Number> values = new ArrayList<>(); 
        // if you want to add both Integer and Double values to the same list


        //start from arrays topic in depth + obj
























    }
}

class Customer {

    public String customerId;
    public String customerName;
    public long contactNumber;
    public String address;
    public int id;

    public Customer() {
        System.out.println("Parameterless constructor called");

    }

    public Customer(int id, String customerId, String customerName, long contactNumber,
            String address) {
        this(); //calls default constrcutor 
        System.out.println("printing this obj " + this); //com.infy.Customer@hashstring
        this.customerId = customerId;
        this.customerName = customerName;
        this.contactNumber = contactNumber;
        this.address = address;
        this.id = id;
    }
//	@Override
//	public String toString() {
//		return "customString";
//	}

    @Override
    public int hashCode() {
        return id;
    }

    public void displayCustomerName() {
        System.out.println("Customer Name : " + customerName);
    }

    public void displayCustomerDetails() {
        System.out.println("Displaying customer details \n***********");
        System.out.println("Customer Id : " + customerId);

        //this is used to invoke method
        this.displayCustomerName();
    }
}
