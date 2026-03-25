class Animal{

}
class Tiger{

}

public class Instanceof {
    public static void main(String[] args){
        Animal an=new Animal();
        Animal as=new Animal();
        Tiger tg=new Tiger();
        System.out.println(an instanceof Animal);
        System.out.println(as instanceof Animal);
        System.out.println(tg instanceof Tiger);
    }
}
