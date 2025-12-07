public class CmdStartNewDay extends RecordedCommand{
    private String currentday;
    private String previousday;

    @Override
    public void execute(String[] cmdStrings){
        try {
            if(cmdStrings.length != 2) 
                throw new ExInsufficientArguments();
            currentday = cmdStrings[1];
            previousday = SystemDate.getInstance().toString();

            SystemDate.getInstance().setTheInstance(currentday);
            RecordedCommand.addUndoCommand(this);
            RecordedCommand.clearRedoList();

            System.out.println("Done.");
        } catch (ExInsufficientArguments e) {
            System.out.println(e.getMessage());
        }
    }
    
    @Override
    public void undoMe(){
        SystemDate.getInstance().setTheInstance(previousday);
        RecordedCommand.addRedoCommand(this);
    }

    @Override
    public void redoMe(){
        SystemDate.getInstance().setTheInstance(currentday);
        RecordedCommand.addUndoCommand(this);
    }

    
    
}
