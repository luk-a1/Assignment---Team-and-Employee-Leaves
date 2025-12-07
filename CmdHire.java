public class CmdHire extends RecordedCommand {
    private Employee employee;

    @Override
    public void execute(String[] cmdParts){
        try{
            if(cmdParts.length != 3) 
                throw new ExInsufficientArguments();

            int annualleaves = Integer.parseInt(cmdParts[2]);
            String name = cmdParts[1];
            Company cp = Company.getInstance();
            
            if(annualleaves > 300 || annualleaves < 0)
                throw new ExAnnualLeavesOutOfRange();

            if(cp.employeeExists(name))
                throw new ExEmployeeAlreadyExists();

            employee = cp.createEmployee(name, annualleaves);

            RecordedCommand.addUndoCommand(this);
            RecordedCommand.clearRedoList();
            System.out.println("Done.");

        }
        catch(ExInsufficientArguments e){
            System.out.println(e.getMessage());
        }
        catch(ExEmployeeAlreadyExists e){
            System.out.println(e.getMessage());
        }
        catch(ExAnnualLeavesOutOfRange e){
            System.out.println(e.getMessage());
        }
        
    }

    @Override
    public void undoMe(){
        Company.getInstance().removeEmployee(employee);
        RecordedCommand.addRedoCommand(this);
    }

    @Override
    public void redoMe(){
        Company.getInstance().addEmployee(employee);
        RecordedCommand.addUndoCommand(this);
    }
}
