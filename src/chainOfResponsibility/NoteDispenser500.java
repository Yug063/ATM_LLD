package chainOfResponsibility;

public class NoteDispenser500 extends NoteDispenser {

    NoteDispenser500(DispenseChain dispenseChain, int noteValue, NoteController noteController){
        super(dispenseChain, Note.FIVE_HUNDRED.getCash(), noteController);
    }
}
