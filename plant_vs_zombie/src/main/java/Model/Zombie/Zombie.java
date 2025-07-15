package Model.Zombie;

import Controller.Zombie.ZombieController;

public abstract class Zombie {

    private int health;
    private int predictedHealth;
    private double xPosition;
    private final int row;
    private final double speed;
    private final int damage;
    private final double attackCooldown;
    private final double spawnTime;
    protected ZombieController controller;
    private final double[] initialYPos;


    public Zombie(int health, double speed, int damage,
                  double attackCooldown, int row, double spawnTime) {
        this.health = health;
        this.predictedHealth = health;
        this.speed = speed;
        this.damage = damage;
        this.attackCooldown = attackCooldown;
        this.row = row;
        this.spawnTime = spawnTime;

        initialYPos = new double[]{45,180,335,450,610};
        xPosition = 1460.0;

        addZombieToController();
    }

    abstract void addZombieToController();

    public synchronized int getHealth() {
        return health;
    }

    public synchronized int getPredictedHealth() {
        return predictedHealth;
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

    public ZombieController getController() {
        return controller;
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

    public synchronized void setPredictedHealth(int predictedHealth) {
        this.predictedHealth = predictedHealth;
    }

    public double getSpawnTime() {
        return spawnTime;
    }

    public double[] getInitialYPos() {
        return initialYPos;
    }

}
