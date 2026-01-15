package designPattern;


class EnemyNPC implements Cloneable{

    private String name;
    private int speed;
    private String damage;

    public EnemyNPC(String name, int speed, String damage) {
        this.name = name;
        this.speed = speed;
        this.damage = damage;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getSpeed() {
        return speed;
    }

    public void setSpeed(int speed) {
        this.speed = speed;
    }

    public String getDamage() {
        return damage;
    }

    public void setDamage(String damage) {
        this.damage = damage;
    }

    @Override
    protected Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    @Override
    public String toString() {
        return "EnemyNPC{" +
                "name='" + name + '\'' +
                ", speed=" + speed +
                ", damage='" + damage + '\'' +
                '}';
    }
}
public class Prototype_Design_Pattern {

    public static void main(String[] args) throws CloneNotSupportedException {

        EnemyNPC enemyOne = new EnemyNPC("zombie",50,"intermediate");

        EnemyNPC enemyTwo = (EnemyNPC) enemyOne.clone();
        enemyTwo.setName("Screamer");
        enemyTwo.setSpeed(90);
        enemyTwo.setDamage("light");

        EnemyNPC enemyThree = (EnemyNPC) enemyOne.clone();
        enemyThree.setName("Brawler");
        enemyThree.setSpeed(10);
        enemyThree.setDamage("Heavy");

        EnemyNPC enemyFour = (EnemyNPC) enemyOne.clone();


        System.out.println("E1 Specs :"+enemyOne+" "+enemyOne.hashCode());
        System.out.println("E2 Specs :"+enemyTwo+" "+enemyTwo.hashCode());
        System.out.println("E3 Specs :"+enemyThree+" "+enemyThree.hashCode());
        System.out.println("E3 Specs :"+enemyFour+" "+enemyFour.hashCode());

    }
}
