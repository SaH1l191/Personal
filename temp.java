package Personal;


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


class E { 
    public void show1(){
        System.out.println("print");
    }
}




class temp {
    public static void main(String args[]){
        A obj =(A) new B(); //upcasting 
        // obj.show1();
        // obj.show2(); // This will cause a compile-time error because obj is of type A, which doesn't have a show2 method


        B obj1 = (B) obj; //downcasted obj from A to B
        // obj1.show1();


        //autoboxing   (assigning a primitive value to an object of wrapper class)
        Integer a = new Integer(10); //this wont work 
        // System.out.println(a); //[deprecation] Integer(int) in Integer has been deprecated
        a = Integer.valueOf(a);
        System.out.println(a); //now it would work 

        Integer a1 = 10 ;//autoboxing
        //java auto does the conversion for us

        //unboxing
        Integer ob = 20;
        int b = ob ; //unboxing



        C o = new C();
        o.show1();
        C.D obj12 = o.new D();
        obj12.show2();


        //anonymous class
        E u = new E(){
            public void show1(){
                System.out.println("new print ");
            }
        };
        u.show1();
    }   
}