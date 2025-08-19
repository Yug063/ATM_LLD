package chainOfResponsibility;

public class NoteDispenser50 extends NoteDispenser {

    NoteDispenser50(DispenseChain dispenseChain, int noteValue, NoteController noteController){
        super(dispenseChain, Note.FIFTY.getCash(), noteController);
    }
}
