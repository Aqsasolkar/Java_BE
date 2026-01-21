public class TypeCastingExample {
    public static void main(String[] args){
        byte a = 46;
        double b;
        b=a ; // implicit data type cast
        System.out.println(b);

        double c=45.5;
        double e = 145.5;
        byte d,f;
        //d= c; compilation error ; use explicit
        d = (byte)c; // explicit type cast - data loss of precision
        f = (byte)e; // round robin tech
        System.out.println(d);
        System.out.println(f);

    }
}

//output
//46.0
// 45
//-111