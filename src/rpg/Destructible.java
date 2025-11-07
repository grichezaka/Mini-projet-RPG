package rpg;

public abstract class Destructible {
    protected double life = 100;

    public void hit(double damage) {
        this.life -= damage;
        System.out.println("Vie restante: " + life);
    }

    public boolean isDestroyed() {
        return life <= 0;
    }
}
