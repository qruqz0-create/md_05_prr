import java.util.ArrayList;
import java.util.List;

public class Character {
    private int health;
    private Weapon weapon;
    private Armor armor;
    private List<Skill> skills = new ArrayList<>();

    public Character(int health, Weapon weapon, Armor armor) {
        this.health = health;
        this.weapon = weapon;
        this.armor = armor;
    }

    public void addSkill(Skill skill) {
        skills.add(skill);
    }

    public Character clone() {
        Character copy = new Character(
                health,
                weapon.clone(),
                armor.clone()
        );

        for (Skill s : skills) {
            copy.addSkill(s.clone());
        }

        return copy;
    }

    //метод для демонстрации
    public void showInfo() {
        System.out.println("Health: " + health);
        System.out.println("Skills: " + skills.size());
    }
}
