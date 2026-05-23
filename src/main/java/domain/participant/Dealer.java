package domain.participant;

public class Dealer extends Participant{

    @Override
    public boolean canReceiveCard(){
        return checkScore() <= 16;
    }
}
