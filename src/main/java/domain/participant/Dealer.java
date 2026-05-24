package domain.participant;

public class Dealer extends Participant{
    public Dealer(String name){
        super(name);
    }

    @Override
    public boolean canReceiveCard(){
        return checkScore() <= 16;
    }
}
