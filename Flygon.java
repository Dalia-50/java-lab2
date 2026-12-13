package pokemons;
import moves.EarthPower;
import moves.RockTomb;
import moves.Boomburst;
import moves.Roost;

public final class Flygon extends Vibrava {

    public Flygon(String name, int level) {
        super(name, level);

        setStats(80, 100, 80, 80, 80, 100);

        setMove(
                new EarthPower(),
                new RockTomb(),
                new Boomburst(),
                new Roost()
        );
    }
}
