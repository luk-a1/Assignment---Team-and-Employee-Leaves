
public class ActingPeriod implements Comparable<ActingPeriod>{
    private Team team;
    private LeaveRecord period;

    public ActingPeriod(Team aTeam, LeaveRecord aPeriod){
        team = aTeam;
        period = aPeriod;
    }

    public boolean isForTeam(Team aTeam){
        return team == aTeam;
    }
    @Override
    public String toString(){
        return period.printPeriod();
    }

    public boolean isHead(Employee aHead){
        return team.isHead(aHead.getName());
    }

    public boolean isPeriod(LeaveRecord aRecord){
        return aRecord == this.period;
    }

    @Override
    public int compareTo(ActingPeriod ap){
        return period.compareTo(ap.period);
    }
}
