package pokemons;
import moves.Tackle;
import moves.FlashCannon;
import moves.Swagger;
import moves.AerialAce;
public final class Ferrothorn extends Ferroseed {

    public Ferrothorn(String name, int level) {
        super(name, level);

        setStats(74, 94, 131, 54, 116, 20); // HP , attack , defense , Special Attack, Special Defense,Speed
        setMove(
                new Tackle(),
                new FlashCannon(),
                new Swagger(),
                new AerialAce()
        );
    }
}