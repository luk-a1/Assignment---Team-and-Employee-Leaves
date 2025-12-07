import java.util.*;
public class CmdApplyHeadLeave extends CmdApplyLeave{
    ArrayList<Employee> actingheads = new ArrayList<>();
    ArrayList<Team> teams = new ArrayList<>();
    Employee head;
    LeaveRecord leave;

    @Override
    public void execute(String[] cmdParts){
        try{
            if(cmdParts.length < 7)
                    throw new ExInsufficientArguments();

            Day leavestart = new Day(cmdParts[3]);
            SystemDate sd = SystemDate.getInstance();

            if(sd.numOfDays() > leavestart.numOfDays())
                throw new ExWrongDate(sd.toString());

            Company cp = Company.getInstance();
            head = cp.findEmployee(cmdParts[1]);

            if(cmdParts[2].equals("AL")) leave = new LeaveRecord_AL(cmdParts[3], cmdParts[4]);
            if(cmdParts[2].equals("BL")) leave = new LeaveRecord_BL(cmdParts[3], cmdParts[4]);
            if(cmdParts[2].equals("NL")) leave = new LeaveRecord_NL(cmdParts[3], cmdParts[4]);
            if(cmdParts[2].equals("SL")) leave = new LeaveRecord_SL(cmdParts[3], cmdParts[4]);

            Team t;
            Employee emp;

            for(int i = 5;i<cmdParts.length;i+=2){
                t = cp.findTeam(cmdParts[i]);
                emp = cp.findEmployee(cmdParts[i+1]);
                emp.canAddActingPeriod(t, leave);
                actingheads.add(emp);
                teams.add(t);
            }
            head.addLeave(leave);
            for(int i = 5;i<cmdParts.length;i+=2){
                t = cp.findTeam(cmdParts[i]);
                emp = cp.findEmployee(cmdParts[i+1]);
                emp.addActingPeriod(t, leave);
                //System.out.println("Added " + emp.getName()+"\n");
            }

            RecordedCommand.addUndoCommand(this);
            RecordedCommand.clearRedoList();
            System.out.println("Done.");

        } catch(ExInsufficientArguments e){
            System.out.println(e.getMessage());
        } catch(ExWrongDate e){
            System.out.println(e.getMessage());
        } catch (ExEmployeeNotFound e) {
            System.out.println(e.getMessage());
        } catch(ExInsufficientNumberOfBlockAnnualLeaves e){
            System.out.println(e.getMessage());
        } catch (ExALTypeUsedInsteadOfBL e){
            System.out.println(e.getMessage());
        } catch (ExBLTypeUsedInsteadOfAL e){
            System.out.println(e.getMessage());
        } catch (ExInsufficientBalanceOfSickLeaves e) {
            System.out.println(e.getMessage());
        } catch (ExInsufficientBalanceOfAnnualLeaves e){
            System.out.println(e.getMessage());
        } catch(ExLeaveOverlapped e){
            System.out.println(e.getMessage());
        } catch(ExEmployeeOnLeave e){
            System.out.println(e.getMessage());
        }
    }   
    
    @Override
    public void undoMe(){
        head.remove(leave);
        for(int i=0;i<actingheads.size();i++){
            actingheads.get(i).removeActingPeriod(leave, head);
        }
        RecordedCommand.addRedoCommand(this);
    }

    @Override
    public void redoMe(){
        try {
            head.addLeave(leave);
            int i=0;
            
            for(Employee emp:actingheads)
                emp.addActingPeriod(teams.get(i++), leave);
            

        } catch (Exception e) {
        }
    }
}
