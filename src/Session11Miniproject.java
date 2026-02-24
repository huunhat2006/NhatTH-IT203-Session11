

abstract class Drink {

    private String id;
    private String name;
    private double price;

    Drink(String id, String name, double price) {
        this.id=id;
        this.name=name;
        this.price=price;
    }

    void displayInfo() {
        System.out.println("Ma:" + id + ":Ten:" + name + ":Gia goc:" + price);
    }

    abstract double calculatePrice();

    protected double getPrice() {
        return price;
    }
}

interface IMixable {
    void mix();
}

class Coffee extends Drink {
    private boolean hasMilk;

    Coffee(String id, String name, double price){
        super(id,name,price);
    }

    @Override
    double calculatePrice() {
        if (hasMilk) {
            return super.getPrice() + 5000;
        } else {
            return super.getPrice();
        }
    }

    @Override
    void displayInfo() {
        if (hasMilk) {
            System.out.println("Co sua");
        } else {
            System.out.println("Het sua");
        }
    }
}

class FruitJuice extends Drink implements IMixable{
    private int discountPercent;

    FruitJuice(String id, String name, double price){
        super(id,name,price);
    }

    @Override
    double calculatePrice() {
        return super.getPrice() - (super.getPrice() * discountPercent / 100);
    }

    @Override
    public void mix() {
        System.out.println("Dang ep trai cay tuoi...");
    }
}



public class Session11Miniproject {
    public static void main(String[] args) {
        Drink[] drinks = new Drink[3];
        drinks[0] = new Coffee("001", "Bac siu", 30000);
        drinks[1] = new FruitJuice("002", "Nuoc cam", 40000);
        drinks[2] = null;

        for (int i = 0; i < drinks.length; i++) {
            if (drinks[i] != null) {

            }
        }
    }
}
