public class LeaveRecord_NL extends LeaveRecord{
    public LeaveRecord_NL(String start, String end) {
        super(start, end);
    }

    @Override
    public String toString(){
        return String.format("%s [NL]",super.toString()); 
    }
}
