package chainOfResponsibility;

public class NoteDispenser20 extends NoteDispenser {

    NoteDispenser20(DispenseChain dispenseChain, int noteValue, NoteController noteController){
        super(dispenseChain, Note.TWENTY.getCash(), noteController);
    }
}
