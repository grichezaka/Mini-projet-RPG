package rpg;

import java.util.Scanner;
import java.util.Random;

public class MainGame {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random rand = new Random();

        System.out.println("Bienvenue dans le donjon de chaos !");
        System.out.println("Choisis ton nom de héros:");
        String name = scanner.nextLine();

        System.out.println(" Choisis ta caste (Sorcier / Elfe / Guerrier):");
        String caste = scanner.nextLine();

        Player player = new Player(name, caste);
        WeaponStore store = new WeaponStore();
        GameMap map = new GameMap();

        System.out.println("Salut " + name + "! Choisis ton arme pour le combat:");
        store.displayWeapons();
        int choice = scanner.nextInt();
        Weapon weapon = store.buyWeapon(choice, player);
        player.addWeapon(weapon);

        while (true) {
            System.out.println("\nPosition actuelle: (" + player.getX() + "," + player.getY() + ")");
            System.out.println("Choisir une action: déplacement / inventaire / statistique / potion");
            String action = scanner.next();

            if (action.equals("déplacement")) {
                System.out.println("Direction (haut/bas/gauche/droite):");
                String dir = scanner.next();
                player.move(dir);
                Object cell = map.getCell(player.getX(), player.getY());

                if (cell instanceof Destructible) {
                    System.out.println("tu as rencontré un " + cell);
                    System.out.println(" Attaquer ou fuir ?");
                    String combat = scanner.next();
                    if (combat.equals("attaquer")) {
                        weapon.attack((Destructible) cell);
                        int xpGain = rand.nextInt(20) + 10;
                        player.gainXP(xpGain);
                        System.out.println("Tu as gagné" + xpGain + " XP!");
                    } else {
                        System.out.println("Tu as pris la fuite !");
                    }
                }

                if (player.getX() == 4 && player.getY() == 4) {
                    System.out.println("tu as réussi à sortir du donjon !");
                    break;
                }

            } else if (action.equals("inventaire")) {
                player.showInventory();
            } else if (action.equals("statistique")) {
                player.showStats();
            } else if (action.equals("potion")) {
                player.usePotion();
            }
        }
    }
}
