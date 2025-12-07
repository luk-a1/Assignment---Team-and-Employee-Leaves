public class ExEmployeeAlreadyJoinedThisTeam extends Exception {

    public ExEmployeeAlreadyJoinedThisTeam() {
        super("The employee has joined the team already!");
    }

    public ExEmployeeAlreadyJoinedThisTeam(String msg){
        super(msg);
    }
    
}
