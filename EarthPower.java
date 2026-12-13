package moves;

import ru.ifmo.se.pokemon.SpecialMove;
import ru.ifmo.se.pokemon.Type;
import ru.ifmo.se.pokemon.Pokemon;
import ru.ifmo.se.pokemon.Effect;
import ru.ifmo.se.pokemon.Stat;

public final class EarthPower extends SpecialMove {

    private static final double SPECIAL_DEFENSE_DROP_CHANCE = 0.1;

    public EarthPower() {
        super(Type.GROUND, 90, 100);
    }
    @Override
    protected void applyOppEffects(Pokemon p) {
        if (Math.random() < SPECIAL_DEFENSE_DROP_CHANCE) {
            p.addEffect(new Effect().stat(Stat.SPECIAL_DEFENSE, -1));
        }
    }
    @Override
    protected String describe() {
        return "uses Earth Power";
    }
}