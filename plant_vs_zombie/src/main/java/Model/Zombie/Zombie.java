package Model.Zombie;

public abstract class Zombie {

    private int health;
    private double xPosition;
    private final int row;
    private final double speed;
    private final int damage;
    private final double attackCooldown;

    public Zombie(int health, double speed, int damage, double attackCooldown,int row) {
        this.health = health;
        this.speed = speed;
        this.damage = damage;
        this.attackCooldown = attackCooldown;
        this.row = row;
    }

    abstract public void attack();

    public synchronized int getHealth() {
        return health;
    }

    public double getSpeed() {
        return speed;
    }

    public int getDamage() {
        return damage;
    }

    public double getAttackCooldown() {
        return attackCooldown;
    }

    public double getXPosition() {
        return xPosition;
    }

    public int getRow() {
        return row;
    }

    public void setXPosition(double xPosition) {
        this.xPosition = xPosition;
    }

    public synchronized void setHealth(int health) {
        this.health = health;
    }

}
