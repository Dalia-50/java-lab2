package moves;
import ru.ifmo.se.pokemon.StatusMove;
import ru.ifmo.se.pokemon.Type;
import ru.ifmo.se.pokemon.Pokemon;
import ru.ifmo.se.pokemon.Stat;

public final class Roost extends StatusMove {

    public Roost() {
        super(Type.FLYING, 0, 100);
    }

    @Override
    protected void applySelfEffects(Pokemon p) {
        double missingHP = p.getStat(Stat.HP) - p.getHP();
        int healing = (int) Math.min(
                p.getStat(Stat.HP) / 2,
                missingHP
        );

        if (healing > 0) {
            p.setMod(Stat.HP, -healing);
        }
    }

    @Override
    protected String describe() {
        return "uses Roost";
    }
}