public class CmdListAllLeaves implements Command{
    @Override
    public void execute(String[] cmdParts){
        try{
            if(cmdParts.length != 1)
                throw new ExInsufficientArguments();
            Company.getInstance().listAllLeaves();
        }catch(ExInsufficientArguments e){
            System.out.println(e.getMessage());
        }
    }
}
