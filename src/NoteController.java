import java.util.HashMap;
import java.util.Map;

public class NoteController {
    int noteValue;
    Map<Integer,Integer> noteCountMap;

    NoteController(int noteValue){
        this.noteValue=noteValue;
        noteCountMap=new HashMap<>();
    }

    public void setOrAddNoteCount(int noteValue, int val){
        noteCountMap.put(noteValue,val);
    }

    public int getNoteCount(int noteValue){
        return noteCountMap.get(noteValue);
    }

}
