public class App {
    public static void main(String[] args) throws Exception {
       Hero hero = new Hero("Anas");
       Enemy enemy = new Enemy("Jokowow");

       hero.attack();
       enemy.attack();
    }
}
