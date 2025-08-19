public enum Note {
    THOUSAND(1000), FIVE_HUNDRED(500), HUNDRED(100), FIFTY(50), TWENTY(20), TEN(10);

    private final int cash;

    Note(int cash){
        this.cash=cash;
    }

    public int getCash(){
        return cash;
    }
}
