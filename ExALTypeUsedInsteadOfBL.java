public class ExALTypeUsedInsteadOfBL extends Exception {

    public ExALTypeUsedInsteadOfBL(){
        super("To apply annual leave for 7 days or more, please use the Block Leave (BL) type.");
    }

    public ExALTypeUsedInsteadOfBL(String msg){
        super(msg);
    }
    
}
