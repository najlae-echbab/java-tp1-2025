

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello world!");
    /*Singleton s1=Singleton.getInstance();
    Singleton s2=Singleton.getInstance();
    s1.Afficher_message();
    s2.Afficher_message();


    //verification
        if (s1==s2){
            System.out.println("s1 et s2 sont la même instance ");

        }else{

            System.out.println("s1 et s2 ne sont pas  la même instance ");
        }
*/
        LaptopFactory LenovoFactory=new LenovoFactory();
        Laptop ideaPad=LenovoFactory.createLaptop(new IdeaPadLaptop());
        Laptop thinkPad=LenovoFactory.createLaptop(new ThinkPadLaptop());
        System.out.println(thinkPad);

        LaptopFactory HPFactory=new HPFactory();
        Laptop EliteBook=HPFactory.createLaptop(new EliteBookLaptop());
        Laptop ProBook=HPFactory.createLaptop(new ProBookLaptop());

        System.out.println(ideaPad.getPrice());
        System.out.println(thinkPad.getPrice());
        System.out.println(EliteBook.getPrice());
        System.out.println(ProBook.getPrice());


    }
}