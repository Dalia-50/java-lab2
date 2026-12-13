package pokemons;
import ru.ifmo.se.pokemon.Type;
import moves.EarthPower;
import moves.RockTomb;
import moves.Boomburst;
public class Vibrava extends Trapinch {

    public Vibrava(String name, int level) {
        super(name, level);

        setType(Type.GROUND, Type.DRAGON);

        setStats(50, 70, 50, 50, 50, 70);
        setMove(
                new EarthPower(),
                new RockTomb(),
                new Boomburst()
        );
    }
}
