package rpg;

import java.util.ArrayList;

public class Player {
    private String name;
    private String caste;
    private int xp = 0;
    private int mana = 100;
    private int gold = 100;
    private int potions = 2;
    private ArrayList<Weapon> inventory = new ArrayList<>();
    private int x = 0, y = 0;

    public Player(String name, String caste) {
        this.name = name;
        this.caste = caste;
    }

    public void addWeapon(Weapon w) {
        inventory.add(w);
    }

    public void showInventory() {
        System.out.println("Inventaire de "+name+ ";");
        for (Weapon w : inventory) {
            System.out.println(w);
        }
        System.out.println("Potions: " + potions);
        System.out.println("Or: " + gold);
    }

    public void showStats() {
        System.out.println("Statistiques:");
        System.out.println("Nom: " + name);
        System.out.println("Caste: " + caste);
        System.out.println("XP: " + xp);
        System.out.println("Mana: " + mana);
        System.out.println("or: " + gold);
    }

    public void usePotion() {
        if (potions > 0) {
            potions--;
            mana += 30;
            System.out.println("Potion utilisée Mana: " + mana);
        } else {
            System.out.println("plus de potions");
        }
    }

    public void gainXP(int amount) {
        xp += amount;
    }

    public int getGold() { return gold; }
    public void spendGold(int amount) { gold -= amount; }

    public void move(String direction) {
        switch (direction) {
            case "haut": y--; break;
            case "bas": y++; break;
            case "gauche": x--; break;
            case "droite": x++; break;
        }
    }

    public int getX() { return x; }
    public int getY() { return y; }
}
