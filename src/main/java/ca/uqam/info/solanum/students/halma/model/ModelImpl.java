import ca.uqam.info.solanum.inf2050.f24halma.model.Board;
import ca.uqam.info.solanum.inf2050.f24halma.model.Field;
import ca.uqam.info.solanum.inf2050.f24halma.model.FieldException;
import ca.uqam.info.solanum.inf2050.f24halma.model.ModelReadOnly;

import java.util.Set;

public class ModelImpl implements ModelReadOnly{
    @Override
    public Board getBoard() {

    }

    @Override
    public int getCurrentPlayer() {
        return 0;
    }

    @Override
    public Set<Field> getPlayerFields(int i) {
            return Set.of();
    }

    @Override
    public String[] getPlayerNames() {
        return new String[0];
    }

    @Override
    public boolean isClear(Field field) throws FieldException {
        return false;
    }
}