public class GameCharacter {
    private String name;
    private int level;

    public GameCharacter(String name, int level){
        this.name = name;
        if (level < 1){
            this.level = 1;
        }else{
            this.level = level;
        }

    }
    public String getName(){
        return name;
    }
    public int getLevel(){
        return level;
    }
    public int attack(int power){
        if (power > 10){
            power = 10;
        }else if (power < 1){
            power = 1;
        }
        return power * 2;
    }
    public String getRole(){
        return "Adventurer";
    }
    public String toString(){
        return getName() + " (Lv " + getLevel() + ") - " + getRole();
    }
}
