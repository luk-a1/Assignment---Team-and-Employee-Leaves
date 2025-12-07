public class LeaveRecord_BL extends LeaveRecord{

    public LeaveRecord_BL(String start, String end) {
        super(start, end);
    }
    @Override
    public String toString(){
        return String.format("%s [BL]",super.toString()); 
    }
}
