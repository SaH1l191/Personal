public class one {
    public static void main(String[] args){
        // System.out.println("sdf");
        A obj = new A();
        obj.price =23;
        System.out.println(obj);
    }
}

class A{
    int price;

    void printPrice(){
        System.out.println("sdafdsfs");
    }
    @Override
    public String toString(){
        return "hi from obj";
    }
    @Override
    public int hashcode(){
        return 999;
    }
}

