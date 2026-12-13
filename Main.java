import ru.ifmo.se.pokemon.Battle;
import ru.ifmo.se.pokemon.Pokemon;
import pokemons.*;

public final class Main {

    public static void main(String[] args) {

        Battle battle = new Battle();

        Pokemon p1 = new Chatot("Coco", 5);
        Pokemon p2 = new Ferroseed("Seed", 1);
        Pokemon p3 = new Trapinch("Dino", 1);

        Pokemon p4 = new Ferrothorn("Thorn", 40);
        Pokemon p5 = new Vibrava("Vivi", 47);
        Pokemon p6 = new Flygon("Fly", 45);

        battle.addAlly(p1);
        battle.addAlly(p2);
        battle.addAlly(p3);

        battle.addFoe(p4);
        battle.addFoe(p5);
        battle.addFoe(p6);

        battle.go();
    }
}