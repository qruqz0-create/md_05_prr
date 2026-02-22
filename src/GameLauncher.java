public class GameLauncher {
    public static void main(String[] args) {
        // Создание снаряжение
        Weapon sword = new Weapon("Двуручный меч", 25);
        Armor plate = new Armor("Латная броня", 40);

        // Созданием оригинального персонажа
        Character original = new Character(100, sword, plate);

        // навыки
        original.addSkill(new Skill("Рывок"));
        original.addSkill(new Skill("Блок щитом"));
        original.addSkill(new Skill("Смертельный удар"));

        // Клонируем персонажа
        Character clone = original.clone();

        // Вывод
        System.out.println("=== ОРИГИНАЛ ===");
        original.showInfo();

        System.out.println("\n=== КЛОН ===");
        clone.showInfo();

        System.out.println("\n Программа успешно выполнена!");
        System.out.println("Оригинал и клон созданы независимо друг от друга.");
    }
}
