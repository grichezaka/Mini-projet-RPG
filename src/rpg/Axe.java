package rpg;

public class Axe extends Weapon {
    public Axe() {
        super(10);
    }

    @Override
    public String asciiArt() {
        return "<|>\n | \n/ \\";
    }

    @Override
    public void attack(Destructible d) {
        double ratio = (d instanceof Monster) ? 0.8 : 1.2;
        d.hit(this.damage * ratio);
    }
}
