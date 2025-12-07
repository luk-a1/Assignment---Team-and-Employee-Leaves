import java.util.*;

public class Company{
    private ArrayList<Employee> allEmployees;
    private ArrayList<Team> allTeams;

    private static Company instance = new Company();

    private Company(){
        allEmployees = new ArrayList<>();
        allTeams = new ArrayList<>();
    }

    public static Company getInstance(){
        return instance;
    }

    public void listAllTeams(){
        Team.listTeams(allTeams); 
    }

    public void listAllEmployees(){
        Employee.listEmployees(allEmployees);
    }

    public Employee createEmployee(String aName, int anAnnualLeaveNumber){
        Employee e = new Employee(aName, anAnnualLeaveNumber);
        allEmployees.add(e);
        Collections.sort(allEmployees);
        return e;
    }

    public Team createTeam(String aTeamName, String aLeaderName) throws ExEmployeeNotFound{
        Team t = null;
        Employee e = Employee.searchEmployee(allEmployees, aLeaderName);
        t = new Team(aTeamName, e);
        allTeams.add(t);
        Collections.sort(allTeams);
        return t;
    }

    public void removeTeam(Team t){
        allTeams.remove(t);
    }

    public void addTeam(Team t){
        allTeams.add(t);
        Collections.sort(allTeams);
    }

    public boolean teamExists(String aName){
        for(Team t:allTeams){
            if(t.getTeamName().equals(aName))
                return true;
        }
        return false;
    }

    public Team findTeam(String aName){
        for(Team t:allTeams)
            if(t.getTeamName().equals(aName))
                return t;
        return null;
    }

    public void addEmployee(Employee e){
        allEmployees.add(e);
        Collections.sort(allEmployees);
    }

    public void removeEmployee(Employee e){
        allEmployees.remove(e);
    }

    public int countHeadPositions(Employee e){
        int count = 0;
        for(Team t:allTeams)
            if(t.isHead(e.getName()))
                count++;
        return count;
    }

    public void removeEmployee(String aName){
        try{
            Employee e = Employee.searchEmployee(allEmployees, aName);
            removeEmployee(e);
        }catch(ExEmployeeNotFound e){
            System.out.print(e.getMessage());
        }
    }

    public Employee findEmployee(String aName) throws ExEmployeeNotFound{
        for(Employee e:allEmployees) 
            if(e.getName().equals(aName))
                return e;
        throw new ExEmployeeNotFound();
    }

    public boolean employeeExists(String aName){
        for(Employee e:allEmployees)
            if(e.getName().equals(aName))
                return true;
        return false;
    }

    public void listAllRoles(String aName){
        boolean isinteam = false;
        for(Team t:allTeams)
            if(t.employeeMemberOfTheTeam(aName)){
                isinteam = true;
                if(t.isHead(aName))
                    System.out.printf("%s (Head of Team)\n", t.getTeamName());
                else
                    System.out.printf("%s\n", t.getTeamName());
            }

        if(!isinteam)
            System.out.println("No role");
    }

    public void listTeamMembers(){
        for(Team t:allTeams){
            System.out.printf("%s:\n", t.getTeamName());
            t.listTeamMembers();
        }
    }

    public void listLeaves(String aName) throws ExEmployeeNotFound{
        findEmployee(aName).printAllLeaves();
    }

    public void listAllLeaves(){
        for(Employee e:allEmployees){
            System.out.println(e.getName() + ":");
            e.printAllLeaves();
        }
    }
}