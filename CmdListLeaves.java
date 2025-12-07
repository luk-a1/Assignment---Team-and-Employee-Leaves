public class CmdListLeaves implements Command {
    @Override
    public void execute(String[] cmdParts){
        try{
            if(cmdParts.length != 2)
                throw new ExInsufficientArguments();
            
            Company cp = Company.getInstance();
            Employee employee = cp.findEmployee(cmdParts[1]);
            cp.listLeaves(employee.getName());
        }
        catch(ExInsufficientArguments e){
            System.out.println(e.getMessage());
        }
        catch(ExEmployeeNotFound e){
            System.out.println(e.getMessage());
        }
    }
}
