package rpg;

public abstract class Weapon {
    protected double damage;

    public Weapon(double damage) {
        this.damage = damage;
    }

    public abstract String asciiArt();

    public void attack(Destructible d) {
        d.hit(this.damage);
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + " ⚔️ | Dégâts : " + damage;
    }
}

