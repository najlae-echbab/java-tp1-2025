import java.awt.font.LayoutPath;

public class LenovoFactory implements LaptopFactory {
    @Override
    public Laptop createLaptop(Laptop laptop){
        if(laptop instanceof  IdeaPadLaptop){
            return new IdeaPadLaptop();
        } else if (laptop instanceof  ThinkPadLaptop) {
            return new ThinkPadLaptop();
            
        }else {
            System.out.println("type inconnu"+laptop);
            return null;
        }

    }

}
