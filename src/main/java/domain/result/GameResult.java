package domain.result;

public enum GameResult {
    WIN("승"),
    LOSE("패"),
    PUSH("무승부");

    private String label;

    GameResult(String label){
        this.label = label;
    }

    public String getLabel(){
        return this.label;
    }

    public int dealerWinCount(){
        if(this == LOSE)
            return 1;
        return 0;
    }

    public int dealerLoseCount(){
        if(this == WIN)
            return 1;
        return 0;
    }
}
