public class LeaveRecord_SL extends LeaveRecord{
    public LeaveRecord_SL(String start, String end) {
        super(start, end);
    }

    @Override
    public String toString(){
        return String.format("%s [SL]", super.toString());
    }
}
