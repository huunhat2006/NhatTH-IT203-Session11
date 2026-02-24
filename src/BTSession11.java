import java.util.ArrayList;
import java.util.List;

interface ISkill {
    void useUltimate(GameCharacter target);
}

abstract class GameCharacter {
    protected String name;
    protected int hp;
    protected int attackPower;

    static int count = 0;

    public GameCharacter(String name, int hp, int attackPower) {
        this.name = name;
        this.hp = hp;
        this.attackPower = attackPower;
        count++;
    }

    public abstract void attack(GameCharacter target);

    public void takeDamage(int amount) {
        this.hp -= amount;
        if (hp < 0) {
            hp = 0;
            System.out.println(name + " da bi ha guc!");
        } else {
            System.out.println(name + " mat " + amount + " mau, con lai " + hp + " HP.");
        }
    }

    public void displayInfo() {
        System.out.println("Ten: " + name + " | HP: " + hp);
    }

    public String getName() {
        return name;
    }
}

class Warrior extends GameCharacter implements ISkill {
    private int armor;

    public Warrior(String name, int hp, int attackPower, int armor) {
        super(name, hp, attackPower);
        this.armor = armor;
    }

    @Override
    public void attack(GameCharacter target) {
        System.out.println("[Chien binh] " + name + " tan cong " + target.getName() + "!");
        target.takeDamage(attackPower);
    }

    @Override
    public void useUltimate(GameCharacter target) {
        System.out.println("[Chien binh] " + name + " dung chieu cuoi len " + target.getName() + "!");
        int damage = attackPower * 2;
        target.takeDamage(damage);

        int selfDamage = (int) (hp * 0.1);
        hp -= selfDamage;
        System.out.println(name + " tu mat " + selfDamage + " HP do gang suc.");
    }

    @Override
    public void takeDamage(int amount) {
        int realDamage = Math.max(amount - armor, 0);
        super.takeDamage(realDamage);
    }

    @Override
    public void displayInfo() {
        System.out.println("Ten: " + name + " | HP: " + hp + " | Giap: " + armor);
    }
}

class Mage extends GameCharacter implements ISkill {
    private int mana;

    public Mage(String name, int hp, int attackPower, int mana) {
        super(name, hp, attackPower);
        this.mana = mana;
    }

    @Override
    public void attack(GameCharacter target) {
        System.out.println("[Phap su] " + name + " tan cong " + target.getName() + "!");
        if (mana >= 5) {
            mana -= 5;
            target.takeDamage(attackPower);
        } else {
            target.takeDamage(attackPower / 2);
        }
    }

    @Override
    public void useUltimate(GameCharacter target) {
        System.out.println("[Phap su] " + name + " dung chieu cuoi len " + target.getName() + "!");
        if (mana >= 50) {
            mana -= 50;
            target.takeDamage(attackPower * 4);
            System.out.println(name + " ton 50 mana.");
        } else {
            System.out.println(name + " khong du mana");
        }
    }

    @Override
    public void displayInfo() {
        System.out.println("Ten: " + name + " | HP: " + hp + " | Mana: " + mana);
    }
}

public class BTSession11 {
    public static void main(String[] args) {

        System.out.println("=== DAU TRUONG ANH HUNG ===");

        List<GameCharacter> characters = new ArrayList<>();

        Warrior yasuo = new Warrior("Yasuo", 500, 50, 20);
        Mage veigar = new Mage("Veigar", 300, 25, 200);

        GameCharacter goblin = new GameCharacter("Goblin", 100, 10) {
            @Override
            public void attack(GameCharacter target) {
                System.out.println("[Quai vat] Goblin tan cong!");
                System.out.println("Goblin can trom...");
                target.takeDamage(10);
            }
        };

        characters.add(yasuo);
        characters.add(veigar);
        characters.add(goblin);

        System.out.println("Da khoi tao " + GameCharacter.count + " nhan vat tham gia dau truong.\n");

        yasuo.attack(goblin);
        System.out.println();

        veigar.useUltimate(yasuo);
        System.out.println();

        goblin.attack(veigar);

        System.out.println("\n=== THONG SO SAU LUOT DAU ===");
        for (GameCharacter c : characters) {
            c.displayInfo();
        }
    }
}