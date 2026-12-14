import java.util.ArrayList;

public class Party {
    private ArrayList<Hero> heroes = new ArrayList<>();
    private ArrayList<Merchant> merchants = new ArrayList<>();

    public Party(ArrayList<Hero> heroes, ArrayList<Merchant> merchants){
        this.heroes = heroes;
        this.merchants = merchants;
    }
    public String getWarriors(){

        String end = "";

        for(int i = 0; i < heroes.size(); i++){
            if(heroes.get(i).getHeroClass().equalsIgnoreCase("Warrior")){
                end += heroes.get(i).toString() + "\n";
            }
        }

        return end;
    }
    public String getMages(){

        String end = "";

        for(int i = 0; i < heroes.size(); i++){
            if(heroes.get(i).getHeroClass().equalsIgnoreCase("Mage")){
                end += heroes.get(i).toString() + "\n";
            }
        }

        return end;
    }
    public int totalAttack(int power){
        int totalPower = 0;
        for(int i = 0; i < heroes.size(); i++){
            totalPower += heroes.get(i).attack(power);
        }
        return totalPower;
    }
    public String useSpecials(){
        String specials = "";
        for(int i = 0; i < heroes.size(); i++){
            specials += heroes.get(i).useSpecial();
        }
        return specials;
    }
    @Override
    public String toString(){
        String heroesOut = "";
        for(int i = 0; i < heroes.size(); i++){
            heroesOut += "\n" + heroes.get(i);
        }
        String merchantsOut = "";
        for(int i = 0; i < merchants.size(); i++){
            merchantsOut += "\n" + merchants.get(i);
        }

        return "HEROES" + heroesOut + "\nMERCHANTS" + merchantsOut + "\n";
    }
}
