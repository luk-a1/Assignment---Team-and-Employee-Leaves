public class CmdSetupTeam extends RecordedCommand {
    private Team t;

    @Override
    public void execute(String[] cmdParts){
        try{
            if(cmdParts.length != 3) 
                throw new ExInsufficientArguments();

            Company cp = Company.getInstance();
            Employee e = cp.findEmployee(cmdParts[2]);

            if(cp.teamExists(cmdParts[1]))
                throw new ExTeamAlreadyExists();

            t = Company.getInstance().createTeam(cmdParts[1], e.getName());
            RecordedCommand.addUndoCommand(this);
            RecordedCommand.clearRedoList();
            System.out.println("Done.");
            
        }catch(ExInsufficientArguments e){
            System.out.println(e.getMessage());
        }catch(ExEmployeeNotFound e){
            System.out.println(e.getMessage());
        }catch(ExTeamAlreadyExists e){
            System.out.println(e.getMessage());
        }
    }

    @Override
    public void undoMe(){
        Company.getInstance().removeTeam(t);
        RecordedCommand.addRedoCommand(this);
    }

    @Override
    public void redoMe(){
        Company.getInstance().addTeam(t);
        RecordedCommand.addUndoCommand(this);
    }
}
