public class ExInsufficientBalanceOfSickLeaves extends Exception {

    public ExInsufficientBalanceOfSickLeaves(int daysLeft) {
        super("Insufficient balance of sick leaves. " + daysLeft + " days left only!");
    }
    
    public ExInsufficientBalanceOfSickLeaves(String msg){
        super(msg);
    }

}
