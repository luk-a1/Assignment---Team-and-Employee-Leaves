public class ExInsufficientBalanceOfAnnualLeaves extends Exception {

    public ExInsufficientBalanceOfAnnualLeaves(int leaveDays) {
        super("Insufficient balance of annual leaves. "+leaveDays+" days left only!");
    }

    public ExInsufficientBalanceOfAnnualLeaves(String msg){
        super(msg);
    }

    
    
}
