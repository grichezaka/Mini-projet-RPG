package rpg;

public class Hammer extends Weapon {
    public Hammer() {
        super(20);
    }

    @Override
    public String asciiArt() {
        return "[===]\n | | \n |_|";
    }

    @Override
    public void attack(Destructible d) {
        double ratio = (d instanceof Monster) ? 1.5 : 0.5;
        d.hit(this.damage * ratio);
    }
}
