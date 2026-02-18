// Абстрактний клас персонажа
abstract class GameCharacter {
    protected String description = "Невідомий персонаж";

    public String getDescription() {
        return description;
    }

    public abstract int getStrength();
    public abstract int getProtection();

    @Override
    public String toString() {
        return getDescription() + " (Сила: " + getStrength() + ", Захист: " + getProtection() + ")";
    }
}

// Конкретні реалізації персонажів
class Human extends GameCharacter {
    public Human() { description = "Людина"; }
    public int getStrength() { return 5; } // Найслабші
    public int getProtection() { return 5; }
}

class Troll extends GameCharacter {
    public Troll() { description = "Троль"; }
    public int getStrength() { return 10; } // Середні
    public int getProtection() { return 10; }
}

class Orc extends GameCharacter {
    public Orc() { description = "Орк"; }
    public int getStrength() { return 15; } // Найсильніші
    public int getProtection() { return 15; }
}