public class HPFactory implements LaptopFactory{
    @Override
    public Laptop createLaptop(Laptop className) {
        if(className instanceof EliteBookLaptop){
            return new EliteBookLaptop();
        } else if (className instanceof  ProBookLaptop) {
            return new ProBookLaptop();
        } else {
            System.out.println("Type de laptop HP inconnu : " + className);
            return null;
        }
    }
    }

