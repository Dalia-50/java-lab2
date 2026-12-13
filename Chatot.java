package pokemons;
import ru.ifmo.se.pokemon.Pokemon;
import ru.ifmo.se.pokemon.Type;
import moves.Boomburst;
import moves.NightShade;
import moves.Agility;
import moves.Growl;
public final class Chatot extends Pokemon {

    public Chatot(String name, int level) {
        super(name, level);

        setType(Type.NORMAL, Type.FLYING);
        setStats(76, 65, 45, 92, 42, 91); // hp, attack , defense, special attack,special defense , speed
        setMove(
                new NightShade(),
                new Agility(),
                new Growl(),
                new Boomburst()
        );
    }
}
