public class ExLeaveOverlapped extends Exception{

    public ExLeaveOverlapped(LeaveRecord aLeave) {
        super("Leave overlapped: The leave period " + aLeave.toString() + " is found!");
    }

    public ExLeaveOverlapped(String msg){
        super(msg);
    }
        
}
