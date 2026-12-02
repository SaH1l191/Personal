opencode -s ses_dc85bc557ffeAqJtlC4D9On8qk




Java is a high-level, class-based, object-oriented programming language


Code execution steps :
Main.class (bytecode : intermediate representation of Java code.)
it helps Java achieve platform independence.
stored inside .class files.
Intermediate instructions understood by the JVM

Machine Code
CPU Instructions
Native instructions executed by your processor

the compiler is called Javac.

JVM
Java Virtual Machine.
It is a virtual execution environment that runs Java bytecode.
execute bytecode on the underlying OS

2nd step : 
Bytecode Verifier
checks whether the bytecode follows JVM rules and is structurally valid.

Runtime Data Areas
These are memory areas used by the JVM.
Heap,stack,PC Register,Method Area,Native Method Stack

Execution Engine
responsible for executing bytecode
It mainly has : 
Interpreter: Executes bytecode instructions.
JIT Compiler: Compiles frequently executed code into native machine code for faster execution


Java manages memory automatically(garbage collection)


so JDK has : 
JRE (which is jvm + library classes )
it has JVM , and JIT 

java has Data types : 
int,boolean,char,double,float

Java data types are divided into 2 main categories:

1.Primitive Data Types
byte : 1byte => -2^8  to 2^7 -1 
short : 2bytes => 
int - 4 bytes  =>  -2³¹ to 2³¹ - 1
long 8 bytes  = >  -2⁶³ to 2⁶³ - 1
char 2 byte s
float 4 bytes
double 8 bytes 
boolean  

2.non primitive types  ( stores reference types , can be null)
string 
Array
Object
Class
Interface


by default 5.8 is a double(larger precsion) , use 5.8f instead of 5 to typecast to float


Type casting (higher to lower)

tricky eg : 
float f=5.6f
int t=(int)f 

//output will be 5,instead of 6, bcz extra info will be discarded 


eg : 
byte a = 10
byte b = 20
int res = a * b (Result = 30) type promotion 


arrays : 
int a[][] = new int[3][3]

we can also type : 
int a[][] = new int [3][] //jagged array 
a[0] =new int[2]
a[1] =new int[3]
a[2] =new int[4]

also we can iterate like this 
for(int n[]=a){
    for(int m:n){
        System.out.println(m)
    }
}








// complete OOPS 

additional concept in oop : 
    while in object creation : 
    we can also do  new A().show() ; //valid syntax(actual line which creates objects)

Java does not support multiple inheritance through classes


concept : during  the child classs constructor cretion , it calls parent class contruction using  super() (default automatically ) -> try egs of class a,b(child),c(superchild) constructor calling

Q2. follow up , using super() explicitly and call parent's parametrized constructor instead of defualt super() ( try eg )

Q3. try with using this() keyword in ech constructor 

when printd the newly created obj  and when we try to print it , it prints the class name and the @ followed by some hex code ,(using toString method ) and 
or define a string method toString in that class to override the behaviour 
& we have toHexCode() function to override the default one 


q. bool equal = A.equals(B) were A is clss obj1 and B is class obj2 
it compares by hexadecimal so it gives falsse 
//manaually override using equals function in that obj as follows : 

@Override 
public boolean equals(Laptop other){
    if(this.model.equals(other.model) && ..other properties) retrn tre
    or return false 
}
 where laptop is the class and model,properties of the laptop 
 or include other checks like 
 /getClass() or obj != null , 



another concept below : 

//upcasting 
class A {
    public void show1(){
        System.out.println("A");
    }
}
class B extends A{
    public void show2(){
        System.out.println("B");
    }
}
class temp {
    public static void main(String args[]){
        A obj =(A) new B(); //upcasting 
        obj.show1();
        // obj.show2(); // This will cause a compile-time error because obj is of type A, which doesn't have a show2 method


        //upcasting eg 
        B obj1 = (B) obj; //downcasted obj from A to B
        obj1.show1(); //this works 
    }
}



packages
by default access modifier , its Package-private (accessible within the same package ) 
public eyword can be accesed anywhere
private : only with its class , not even 

protected : Same package + eligible subclass access outside the package.



auto boxing : (assigning the wrapper class , the primitive value )
eg : 
(wrapper clas of int )Integer a = 10 (primitive)
//behind the scene : java auto does Integer obj = Integer.valueOf(a);


//innner class 
consider 
class C { 
    public void show1(){
        System.out.println("A");
    }

    class D {
        public void show2(){
            System.out.println("B");
        }
    }
}

to create and access class D ,
we need , to acccess 
A obj = new A();
obj.show1();
A.B obj1 = obj.new B();
obj.1.show2();

if we use static in the inner class : 
static class  B{}

then we create obj of B using : 
A.B obj1 = new A.B();

//note : outer class cannot be static 


anonymous inner class 

suppose class : 
class C { 
    public void show1(){
        System.out.println("print");
    }
}
A obj = new A(){
    public void show1(){
        System.out.println("new print ");
    }
};


also similar way,we can instantiate abstract class using : 
abstract class A {
    public abstract void show();
}
A obj = new A(){
    public void show(){ print show }
};
obj.show();



interface
//by default , method are public abstract 
//can define the vars , but it is final & static 


//we can direclt acces the variables too
interface A { 
    int age = 10
}
print A.age

class -> class , interface -> interface => extends 
interface -> class -> implements 










learn oops + java fundamentals file 


























































