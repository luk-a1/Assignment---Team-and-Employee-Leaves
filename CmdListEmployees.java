public class CmdListEmployees implements Command{

    @Override
    public void execute(String[] cmdParts){
        try{
            if(cmdParts.length != 1)
                throw new ExInsufficientArguments();

            Company.getInstance().listAllEmployees();
        }
        catch(ExInsufficientArguments e){
            System.out.println(e.getMessage());
        }
    }

}