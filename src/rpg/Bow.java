package rpg;

public class Bow extends Weapon {
    public Bow() {
        super(15);
    }

    @Override
    public String asciiArt() {
        return("  )>\n /|\n/ |");
    }

    @Override
    public void attack(Destructible d) {
        double ratio = (d instanceof Monster) ? 1.0 : 0.7;
        d.hit(this.damage * ratio);
    }
}
