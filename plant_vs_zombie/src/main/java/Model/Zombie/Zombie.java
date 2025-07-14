package Model.Zombie;

import Controller.Zombie.ZombieController;

public abstract class Zombie {

    private int health;
    private double xPosition;
    private final int row;
    private final double speed;
    private final int damage;
    private final double attackCooldown;
    private final double spawnTime;
    public ZombieController controller;

    public Zombie(int health, double speed, int damage,
                  double attackCooldown, int row, double spawnTime) {
        this.health = health;
        this.speed = speed;
        this.damage = damage;
        this.attackCooldown = attackCooldown;
        this.row = row;
        this.spawnTime = spawnTime;
    }

    abstract void addZombieToController();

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

    public double getSpawnTime() {
        return spawnTime;
    }

}
