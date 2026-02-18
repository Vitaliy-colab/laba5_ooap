public class Main {
    public static void main(String[] args) {
        GameFacade game = new GameFacade();

        // Створюємо різних персонажів через Фасад
        GameCharacter myHero = game.createFullSet("human"); // Людина + Меч + Обладунки

        // Створюємо сильного ворога вручну через Декоратори
        GameCharacter bossOrc = new Orc();
        bossOrc = new Sword(bossOrc);
        bossOrc = new MetalShield(bossOrc);
        game.addCustomCharacter(bossOrc);

        // Створюємо слабкого троля
        game.addCustomCharacter(new Troll());

        System.out.println("Всі персонажі в грі:");
        System.out.println(myHero);
        System.out.println(bossOrc);

        // Виконуємо завдання варіанту
        game.checkIsAnyoneStronger(myHero);
        game.checkBeatability(myHero, 1);
        game.checkBeatability(myHero, 5);
    }
}