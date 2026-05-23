package domain.participant;

public class Player extends Participant {

    @Override
    public boolean canReceiveCard() {
        return checkScore() < 21;
    }
}
