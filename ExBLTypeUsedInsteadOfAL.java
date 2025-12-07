public class ExBLTypeUsedInsteadOfAL extends Exception {
    public ExBLTypeUsedInsteadOfAL(){
        super("To apply annual leave for 6 days or less, you should use the normal Annual Leave (AL) type.");
    }

    public ExBLTypeUsedInsteadOfAL(String msg){
        super(msg);
    }


}
