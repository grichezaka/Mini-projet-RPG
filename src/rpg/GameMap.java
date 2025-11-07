package rpg;

public class GameMap {
    private Object[][] map = new Object[5][5];

    public GameMap() {
        map[1][1] = new Monster();
        map[2][2] = new Obstacle();
        map[0][1] = new Monster();
        map[1][3] = new Obstacle();
        map[3][3] = new Monster();
    }

    public Object getCell(int x, int y) {
        if (x >= 0 && x < 5 && y >= 0 && y < 5) {
            return map[x][y];
        }
        return null;
    }

    public void displayMap(Player player) {
        System.out.println("Carte du donjon :");
        for (int y = 0; y < 5; y++) {
            for (int x = 0; x < 5; x++) {
                if (player.getX() == x && player.getY() == y) {
                    System.out.print("dragon");
                } else if (map[x][y] instanceof Monster) {
                    System.out.print("gobelin");
                } else if (map[x][y] instanceof Obstacle) {
                    System.out.print("squelette");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
}
