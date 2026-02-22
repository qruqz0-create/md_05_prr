public class Skill {

    private String name;

    public Skill(String name) {
        this.name = name;
    }

    public Skill clone() {
        return new Skill(name);
    }
}