package pokemons;
import ru.ifmo.se.pokemon.Pokemon;
import ru.ifmo.se.pokemon.Type;
import moves.Tackle;
import moves.FlashCannon;
import moves.Swagger;

public class Ferroseed extends Pokemon {

    public Ferroseed(String name, int level) {
        super(name, level);

        setType(Type.GRASS, Type.STEEL);

        setStats(44, 50, 91, 24, 86, 10); // HP , attack , defense , Special Attack, Special Defense,Speed
        setMove(
                new Tackle(),
                new FlashCannon(),
                new Swagger()
        );
    }
}
