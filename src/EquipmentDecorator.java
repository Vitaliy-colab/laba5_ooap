// Абстрактний декоратор
abstract class EquipmentDecorator extends GameCharacter {
    protected GameCharacter character;
    public EquipmentDecorator(GameCharacter character) {
        this.character = character;
    }
}

// Декоратори сили (Зброя)
class Sword extends EquipmentDecorator {
    public Sword(GameCharacter c) { super(c); }
    public String getDescription() { return character.getDescription() + " + Меч"; }
    public int getStrength() { return character.getStrength() + 7; }
    public int getProtection() { return character.getProtection(); }
}

class Bow extends EquipmentDecorator {
    public Bow(GameCharacter c) { super(c); }
    public String getDescription() { return character.getDescription() + " + Лук"; }
    public int getStrength() { return character.getStrength() + 5; }
    public int getProtection() { return character.getProtection(); }
}

// Декоратори захисту (Броня та Щити)
class Armor extends EquipmentDecorator {
    public Armor(GameCharacter c) { super(c); }
    public String getDescription() { return character.getDescription() + " + Обладунки"; }
    public int getStrength() { return character.getStrength(); }
    public int getProtection() { return character.getProtection() + 10; }
}

class MetalShield extends EquipmentDecorator {
    public MetalShield(GameCharacter c) { super(c); }
    public String getDescription() { return character.getDescription() + " + Металевий щит"; }
    public int getStrength() { return character.getStrength(); }
    public int getProtection() { return character.getProtection() + 8; }
}