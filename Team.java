import java.util.*;
public class Team implements Comparable<Team>{
    private String teamName;
    private Employee head;
    private Day dateSetup;
    private ArrayList<Employee> teamMembers;
    private ArrayList<ActingPeriod> actingPeriods;

    public Team(String aName, Employee aHead){
        teamName = aName;
        head = aHead;
        dateSetup = SystemDate.getInstance().clone();
        teamMembers = new ArrayList<>();
        teamMembers.add(aHead);
        actingPeriods = new ArrayList<>();
    }

    public static void listTeams(ArrayList<Team> list){
        System.out.printf("%-30s%-10s%-13s\n", "Team Name", "Leader", "Setup Date");
        for(Team t: list)
            System.out.printf("%-30s%-10s%-13s\n", t.teamName, t.head.getName(), t.dateSetup);
    }

    public boolean actingHeadOfTeam(Employee anEmployee){
        return anEmployee.actingHead(this);
    }

    public String getTeamName(){
        return teamName;
    }

    @Override
    public int compareTo(Team another){
        return this.teamName.compareTo(another.teamName);
    }

    
    public boolean employeeMemberOfTheTeam(String aName){
        for(Employee e : teamMembers)
            if(e.getName().equals(aName))
                return true;
        return false;
    }

    public void addNewMember(Employee anEmployee){
        teamMembers.add(anEmployee);
        Collections.sort(teamMembers);
    }

    public void removeMember(Employee anEmployee){
        teamMembers.remove(anEmployee);
    }

    public boolean isHead(String aName){
        return aName.equals(head.getName());
    }

    public void listTeamMembers(){
        for(Employee m:teamMembers){
            if(m == head)
                System.out.printf("%s (Head of Team)\n", m.getName());
            else 
                System.out.printf("%s\n", m.getName());
        }
        boolean actinghead = false;
        if(actingPeriods.size() != 0){
            System.out.println("Acting heads:");
            
            
            /*
            for(Employee m:teamMembers){
                if(m.actingHead(this))
                    m.printActingPeriods(this);
                
                    //System.out.printf("%s: %s\n", m.getActingPeriod(this), m.getName());
            }
            */
        }
        System.out.println("");
    }



}