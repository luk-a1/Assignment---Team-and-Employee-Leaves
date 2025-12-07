public class ExEmployeeOnLeave extends Exception{

    public ExEmployeeOnLeave(String aName, String aLeave) {
        super(aName + " is on leave during " + aLeave + "!");
    }

    public ExEmployeeOnLeave(String msg) {
        super(msg);
    }
}
