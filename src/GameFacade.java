import java.util.*;

class GameFacade {
    private List<GameCharacter> worldCharacters = new ArrayList<>();

    // Спрощене створення персонажа
    public GameCharacter createFullSet(String type) {
        GameCharacter hero;
        switch (type.toLowerCase()) {
            case "human": hero = new Human(); break;
            case "troll": hero = new Troll(); break;
            case "orc": hero = new Orc(); break;
            default: hero = new Human();
        }
        // Автоматично додаємо базове спорядження
        hero = new Sword(hero);
        hero = new Armor(hero);
        worldCharacters.add(hero);
        return hero;
    }

    public void addCustomCharacter(GameCharacter c) {
        worldCharacters.add(c);
    }

    // Перевірка, чи є хтось сильніший 
    public void checkIsAnyoneStronger(GameCharacter hero) {
        System.out.println("\nПеревірка сили для: " + hero.getDescription());
        boolean found = false;
        for (GameCharacter other : worldCharacters) {
            if (other != hero && other.getStrength() > hero.getStrength()) {
                System.out.println("--- " + other.getDescription() + " сильніший!");
                found = true;
            }
        }
        if (!found) System.out.println("--- Наш герой найсильніший!");
    }

    // Перевірка можливості перемогти за X ударів 
    public void checkBeatability(GameCharacter attacker, int hits) {
        System.out.println("\nКого " + attacker.getDescription() + " може побити за " + hits + " ударів:");
        int totalPower = attacker.getStrength() * hits;
        for (GameCharacter target : worldCharacters) {
            if (target != attacker) {
                if (totalPower > target.getProtection()) {
                    System.out.println("--- Може побити: " + target.getDescription());
                }
            }
        }
    }
}