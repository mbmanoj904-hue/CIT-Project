public class Unary {
    public static void main(String[] args){
        int x=5;
        System.out.println("Orginal:"+x);
        //x++(post increment)
        System.out.println("Post Increment:"+(x++));
        System.out.println("After Increment:"+x);
        System.out.println("Pre Increment:"+(++x));
        System.out.println("Predecrement:"+(--x));
        System.out.println("Postdecrement:"+(x--));
    }
}
