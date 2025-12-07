abstract class LeaveRecord implements Comparable<LeaveRecord> {
    Day startdate;
    Day enddate;

    public LeaveRecord(String aStartDate, String anEndDate){
        startdate = new Day(aStartDate);
        enddate = new Day(anEndDate);
    }

    @Override
    public String toString(){
        return String.format("%s to %s", startdate.toString(), enddate.toString());
    }

    public String printPeriod(){
        return String.format("%s to %s", startdate.toString(), enddate.toString());
    }

    public int timeOnLeave(){
        return enddate.numOfDays() - startdate.numOfDays() + 1;
    }

    @Override
    public int compareTo(LeaveRecord another){
        return this.startdate.compareTo(another.startdate);
    }

    public boolean isOverlapping(LeaveRecord another){
        int anotherend = another.enddate.numOfDays();
        int anotherstart = another.startdate.numOfDays();
        int thisstart = this.startdate.numOfDays();
        int thisend = this.enddate.numOfDays();
        return ((anotherstart <= thisend && anotherstart >= thisstart) ||
            (anotherend <= thisend && anotherend >= thisstart) ||
            (anotherend <= thisend && anotherstart >= thisend) ||
            (anotherend >= thisend && anotherstart <= thisstart));
    }

}
