public class ExInsufficientNumberOfBlockAnnualLeaves extends Exception {
    
    public ExInsufficientNumberOfBlockAnnualLeaves(int annualDaysLeft, int nonBlockDaysLeft){
        super("The annual leave is invalid.\nThe current balance is " + annualDaysLeft + " days only.\nThe employee has not taken any block leave yet.\nThe employee can take at most "+nonBlockDaysLeft+" days of non-block annual leave\nbecause of the need to reserve 7 days for a block leave.");
    }

    public ExInsufficientNumberOfBlockAnnualLeaves(String msg){
        super(msg);
    }

}
