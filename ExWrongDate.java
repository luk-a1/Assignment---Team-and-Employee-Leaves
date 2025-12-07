public class ExWrongDate extends Exception {

    public ExWrongDate(String s) {
        super("Wrong Date. Leave start date must not be earlier than the system date (" + s +  ")!");
    }
    
}
