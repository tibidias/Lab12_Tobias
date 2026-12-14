import java.util.ArrayList;
public class Main {
    static void main() {
        Hero aria = new Hero("Aria", 5, "Warrior", 1);
        Hero zed = new Hero("Zed", 3, "Mage", 2);
        Champion kai = new Champion("Kai", 9, "Mage", 4, "Meteor Storm");
        Champion rook = new Champion("Rook", 8, "Paladin", 5, "Shield Slam");
        Merchant mira = new Merchant("Mira", 4, "Health Potions");

        ArrayList<Hero> heroes = new ArrayList<Hero>();
        heroes.add(aria);
        heroes.add(zed);
        heroes.add(kai);
        heroes.add(rook);

        ArrayList<Merchant> merchants = new ArrayList<Merchant>();
        merchants.add(mira);


        Party party = new Party(heroes, merchants);

        System.out.print(party.getWarriors());
        System.out.print(party.getMages());
        System.out.println(party.totalAttack(5));
        System.out.print(party.useSpecials());
        System.out.print(party);
        ArrayList<GameCharacter> everyone =
                new ArrayList<GameCharacter>();
        everyone.add(mira);
        everyone.add(aria);
        everyone.add(kai);
        for (GameCharacter c : everyone) {
            System.out.println(c.getName()
                    + " the " + c.getRole()
                    + " attacks for "
                    + c.attack(5));
        }


