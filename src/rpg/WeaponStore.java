package rpg;

import java.util.ArrayList;

public class WeaponStore {
    private ArrayList<Weapon> inventory = new ArrayList<>();
    private ArrayList<Integer> prices = new ArrayList<>();

    public WeaponStore() {
        inventory.add(new Axe()); prices.add(30);
        inventory.add(new Hammer()); prices.add(50);
        inventory.add(new Bow()); prices.add(40);
    }

    public void displayWeapons() {
        System.out.println("🛒 Bienvenue à la Forge de chaos");
        for (int i = 0; i < inventory.size(); i++) {
            System.out.println(i + ": " + inventory.get(i));
            System.out.println(inventory.get(i).asciiArt());
            System.out.println("Prix: " + prices.get(i) + " pièces d'or\n");
        }
    }

    public Weapon buyWeapon(int index, Player player) {
        if (index >= 0 && index < inventory.size()) {
            int price = prices.get(index);
            if (player.getGold() >= price) {
                player.spendGold(price);
                return inventory.get(index);
            } else {
                System.out.println("Pas assez d'or !");
            }
        }
        return null;
    }
}
