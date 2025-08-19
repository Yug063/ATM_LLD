package chainOfResponsibility;

public class NoteDispenser1000 extends NoteDispenser {

    NoteDispenser1000(DispenseChain dispenseChain, int noteValue, NoteController noteController){
        super(dispenseChain, Note.THOUSAND.getCash(), noteController);
    }
}
