

class main{ 
    public static void main(String[] args){
    
        String t = "sahil";
        // t.concat(" haldankar") // string immutable so unchangeable
        String t1="sahil";
        System.out.println(t==t1); // true

        String t2 = new String("sahil");
        System.out.println(t==t2); // false

        t1 = t1 + "kumar";
        System.out.println(t==t1); // false

        //mutable String builder 
        StringBuilder sb = new StringBuilder("sahil");
        System.out.println(t==sb.toString()); // false
        System.out.println(sb.capacity()); // default 16 + 5 = 21 
        sb.append("kumar");

        //string buffer is thread safe , and string builder is not thread safe
        StringBuffer sb1 = new StringBuffer("sahil");

            

    }
}