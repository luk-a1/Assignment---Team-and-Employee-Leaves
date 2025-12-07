import java.util.*;

public class Employee implements Comparable<Employee>{
    private String name;
    private int annualleaves;
    private int sickleaves = 135;
    private ArrayList<LeaveRecord> leaves;
    private int blockleavescount=0;
    private ArrayList<ActingPeriod> actingperiods;
    
    public Employee(String aName, int anAnnualLeaveNumber){
        name = aName;
        annualleaves = anAnnualLeaveNumber;
        leaves = new ArrayList<>();
        actingperiods = new ArrayList<>();
    }
    
    public String getName(){
        return name;
    }
     
    public static Employee searchEmployee(ArrayList<Employee> list, String nameToSearch) throws ExEmployeeNotFound{
        for(Employee e:list) 
            if(e.getName().equals(nameToSearch))
                return e;
        throw new ExEmployeeNotFound();
    }
    
    public static void listEmployees(ArrayList<Employee> list){
        for(Employee e:list)
            System.out.printf("%s (Entitled Annual Leaves: %d days)\n", e.name, e.annualleaves);
    }

    @Override
    public int compareTo(Employee another){
        return this.name.compareTo(another.name);
    }

    public void printAllLeaves(){
        if(leaves.isEmpty())
            System.out.println("No leave record");
        else for(LeaveRecord l:leaves)
                System.out.printf("%s\n", l.toString());
        
    }

    public boolean hasEnoughSickLeaves(int sldays){
        return sickleaves >  sldays;
    }

    public boolean hasEnoughAnnualLeaves(int aldays){
        return annualleaves > aldays;
    }

    public boolean actingHead(Team aTeam){
        for(ActingPeriod ap:actingperiods)
            if(ap.isForTeam(aTeam))
                return true;
        return false;
    }

    public String getActingPeriod(Team aTeam){
        for(int i=0;i<actingperiods.size();i++){
            if(actingperiods.get(i).isForTeam(aTeam)){
                return actingperiods.get(i).toString();
            }
        }
        return null;
    }

    public void printActingPeriods(Team aTeam){
        for(ActingPeriod ap: actingperiods){
            if(ap.isForTeam(aTeam))
                System.out.printf("%s: %s\n", ap.toString(), this.name);
        }
    }

    //we need to deduct the number of leaves if its 
    public void addLeave(LeaveRecord aLeave) throws ExInsufficientBalanceOfSickLeaves, ExInsufficientBalanceOfAnnualLeaves, ExALTypeUsedInsteadOfBL, ExBLTypeUsedInsteadOfAL, ExInsufficientNumberOfBlockAnnualLeaves,ExLeaveOverlapped{
        
        int leavetime = aLeave.timeOnLeave();

        for(int i=0;i<leaves.size();i++){
            if(aLeave.isOverlapping(leaves.get(i)))
                throw new ExLeaveOverlapped(leaves.get(i));
        }
        
        if(aLeave instanceof LeaveRecord_AL ){
            if(leavetime > 6)
                throw new ExALTypeUsedInsteadOfBL();

            if(blockleavescount == 0 && annualleaves - leavetime < 7)
                throw new ExInsufficientNumberOfBlockAnnualLeaves(annualleaves, annualleaves-7);

            if(leavetime <= annualleaves) annualleaves -= leavetime;
            else throw new ExInsufficientBalanceOfAnnualLeaves(annualleaves);
        }

        if(aLeave instanceof LeaveRecord_BL){
            if(leavetime < 7)
                throw new ExBLTypeUsedInsteadOfAL();

            if(leavetime <= annualleaves) annualleaves -= leavetime;
            else throw new ExInsufficientBalanceOfAnnualLeaves(annualleaves);
            
            blockleavescount++;
        }

        if(aLeave instanceof LeaveRecord_SL)
            if(leavetime <= sickleaves) sickleaves -= leavetime;
            else throw new ExInsufficientBalanceOfSickLeaves(sickleaves);

        leaves.add(aLeave);
        Collections.sort(leaves);
    }

    public void addActingPeriod(Team aTeam, LeaveRecord aLeave){
        actingperiods.add(new ActingPeriod(aTeam, aLeave));
        Collections.sort(actingperiods);
    }

    public void canAddActingPeriod(Team aTeam, LeaveRecord aLeave) throws ExEmployeeOnLeave{
        for(int i=0;i<leaves.size();i++)
            if(aLeave.isOverlapping(leaves.get(i)))
                throw new ExEmployeeOnLeave(this.getName(), leaves.get(i).toString());
    }

    public void removeActingPeriod(LeaveRecord aLeave, Employee aHead){
        for(int i=0;i<actingperiods.size();i++)
            if(actingperiods.get(i).isHead(aHead) && actingperiods.get(i).isPeriod(aLeave))
                actingperiods.remove(i);
    }

    public void remove(LeaveRecord aLeave){
        leaves.remove(aLeave);
        if(aLeave instanceof LeaveRecord_AL)
            annualleaves+=aLeave.timeOnLeave();
        if(aLeave instanceof LeaveRecord_BL){
            annualleaves+=aLeave.timeOnLeave();
            blockleavescount--;
        }
        if(aLeave instanceof LeaveRecord_SL)
            sickleaves+=aLeave.timeOnLeave();
    }
}