public class CmdAddTeamMember extends RecordedCommand{
    Team team;
    Employee employee;

    @Override
    public void execute(String[] cmdParts){
        try{
            if(cmdParts.length != 3) 
                throw new ExInsufficientArguments();

        Company cp = Company.getInstance();
        team = cp.findTeam(cmdParts[1]);
        employee = cp.findEmployee(cmdParts[2]);

        if(team == null)
            throw new ExTeamNotFound();

        if(team.employeeMemberOfTheTeam(employee.getName()))
            throw new ExEmployeeAlreadyJoinedThisTeam();
        
        team.addNewMember(employee);
        RecordedCommand.addUndoCommand(this);
        RecordedCommand.clearRedoList();
        System.out.printf("Done.\n");

        }
        catch(ExEmployeeNotFound e){
            System.out.println(e.getMessage());
        }
        catch(ExTeamNotFound e){
            System.out.println(e.getMessage());
        }
        catch(ExEmployeeAlreadyJoinedThisTeam e){
            System.out.println(e.getMessage());
        }
        catch(ExInsufficientArguments e){
            System.out.println(e.getMessage());
        }
    }

    @Override
    public void redoMe(){
        team.addNewMember(employee);
        RecordedCommand.addUndoCommand(this);
    }

    @Override
    public void undoMe(){
        team.removeMember(employee);
        RecordedCommand.addRedoCommand(this);
    }
}
