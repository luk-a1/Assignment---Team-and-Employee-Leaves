public class LeaveRecord_AL extends LeaveRecord {

    public LeaveRecord_AL(String start, String end) {
        super(start, end);
    }
    
    @Override
    public String toString(){
        return String.format("%s [AL]",super.toString()); 
    }

}
