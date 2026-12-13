package moves;

import ru.ifmo.se.pokemon.Pokemon;
import ru.ifmo.se.pokemon.SpecialMove;
import ru.ifmo.se.pokemon.Type;

public final class NightShade extends SpecialMove {

    public NightShade() {
        super(Type.GHOST, 0, 100);
    }

    @Override
    protected double calcBaseDamage(Pokemon att, Pokemon def) {
        return (att.getLevel() - 2.0) / calcAttDefFactor(att, def);
    }

    @Override
    protected String describe() {
        return "uses Night Shade";
    }

    @Override
    protected double calcTypeEffect(Pokemon att, Pokemon def) {
        return 1.0;
    }

    @Override
    protected void applyOppDamage(Pokemon def, double damage) {
        if (Type.GHOST.getEffect(def.getTypes()) != 0) {
            super.applyOppDamage(def, damage);
        }
    }

    @Override
    protected double calcCriticalHit(Pokemon att, Pokemon def) {
        return 1.0;
    }

    @Override
    protected double calcSameTypeAttackBonus(Pokemon att, Pokemon def) {
        return 1.0;
    }

    @Override
    protected double calcRandomDamage(Pokemon att, Pokemon def) {
        return 1.0;
    }
}