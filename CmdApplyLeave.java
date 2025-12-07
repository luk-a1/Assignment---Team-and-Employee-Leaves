public class CmdApplyLeave extends RecordedCommand{
    Employee employee;
    LeaveRecord leave;
    @Override
    public void execute(String[] cmdParts){
        try {
            if(cmdParts.length != 5)
                throw new ExInsufficientArguments();

            Day leavestart = new Day(cmdParts[3]);
            SystemDate sd = SystemDate.getInstance();

            if(sd.numOfDays() > leavestart.numOfDays())
                throw new ExWrongDate(sd.toString());

            Company cp = Company.getInstance();
            employee = cp.findEmployee(cmdParts[1]);

            //if(cp.countHeadPositions(employee) > 0) throw new MissingInput();

            if(cmdParts[2].equals("AL")) leave = new LeaveRecord_AL(cmdParts[3], cmdParts[4]);
            if(cmdParts[2].equals("BL")) leave = new LeaveRecord_BL(cmdParts[3], cmdParts[4]);
            if(cmdParts[2].equals("NL")) leave = new LeaveRecord_NL(cmdParts[3], cmdParts[4]);
            if(cmdParts[2].equals("SL")) leave = new LeaveRecord_SL(cmdParts[3], cmdParts[4]);
            
            employee.addLeave(leave);
            RecordedCommand.addUndoCommand(this);
            RecordedCommand.clearRedoList();
            System.out.println("Done.");

        } catch (ExInsufficientArguments e) {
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
        }
    }

    @Override
    public void undoMe(){
        employee.remove(leave);
        RecordedCommand.addRedoCommand(this);
    }

    @Override 
    public void redoMe(){
        try{
            employee.addLeave(leave);
        } catch(ExInsufficientNumberOfBlockAnnualLeaves e){
        } catch (ExALTypeUsedInsteadOfBL e){
        } catch (ExBLTypeUsedInsteadOfAL e){
        } catch (ExInsufficientBalanceOfSickLeaves e) {
        } catch (ExInsufficientBalanceOfAnnualLeaves e){
        } catch(ExLeaveOverlapped e){
        }

        RecordedCommand.addUndoCommand(this);
    }
    
}
