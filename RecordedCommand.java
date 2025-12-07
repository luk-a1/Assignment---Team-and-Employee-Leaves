import java.util.*;

public abstract class RecordedCommand implements Command{
    private static ArrayList<RecordedCommand> undolist = new ArrayList<>();
    private static ArrayList<RecordedCommand> redolist = new ArrayList<>();

    public abstract void undoMe();
    public abstract void redoMe();

    public static void undoOneCommand(){
        if(undolist.isEmpty()) System.out.println("Nothing to undo.");
        else undolist.remove(undolist.size()-1).undoMe();
    }
    public static void redoOneCommand(){
        if(redolist.isEmpty()) System.out.println("Nothing to redo.");
        else redolist.remove(redolist.size()-1).redoMe();
    }

    public static void clearRedoList(){redolist.clear();}

    public static void addUndoCommand(RecordedCommand cmd){
        undolist.add(cmd);
    }
    public static void addRedoCommand(RecordedCommand cmd){
        redolist.add(cmd);
    }
    
}
