package moves;

import ru.ifmo.se.pokemon.SpecialMove;
import ru.ifmo.se.pokemon.Type;

public final class Boomburst extends SpecialMove{
    public Boomburst(){
        super(Type.NORMAL , 140 , 100); // Move Type ,Power,Accuracy

    }

    @Override
    protected String describe() {
        return "uses Boomburst";
    }
}
