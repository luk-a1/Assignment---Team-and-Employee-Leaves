public class Day implements Cloneable, Comparable<Day>{
	
	private int year;
	private int month;
	private int day;
    private static final String MonthNames = "JanFebMarAprMayJunJulAugSepOctNovDec";
	
	//Constructor
	public Day(int y, int m, int d) {
		this.year=y;
		this.month=m;
		this.day=d;
	}

    public Day(String aDay){ 
        set(aDay);
    }
	
	// check if a given year is a leap year
	static public boolean isLeapYear(int y)
	{
		if (y%400==0)
			return true;
		else if (y%100==0)
			return false;
		else if (y%4==0)
			return true;
		else
			return false;
	}
	 
	// check if y,m,d valid
	static public boolean valid(int y, int m, int d)
	{
		if (m<1 || m>12 || d<1) return false;
		switch(m){
			case 1: case 3: case 5: case 7:
			case 8: case 10: case 12:
					 return d<=31; 
			case 4: case 6: case 9: case 11:
					 return d<=30; 
			case 2:
					 if (isLeapYear(y))
						 return d<=29; 
					 else
						 return d<=28; 
		}
		return false;
	}

	@Override
	public String toString() {
		return String.format("%d-%s-%d", day, MonthNames.substring((month-1)*3, month*3), year);
	}

    public void set(String sDay){
        String[] sDayParts = sDay.split("-");
        this.day = Integer.parseInt(sDayParts[0]);
        this.month = MonthNames.indexOf(sDayParts[1])/3+1;
        this.year = Integer.parseInt(sDayParts[2]);
    }

    @Override
    public Day clone(){
        Day copy = null;
        try{
            copy = (Day)super.clone();
        }
        catch(CloneNotSupportedException e){
            System.out.println("You can't clone");
        }
        return copy;
    }

	public int numOfDays(){
		int days = day;

		for(int i=1;i<year;i++)
			if(isLeapYear(i)) 
				days += 366;
			else 
				days += 365;

		for(int i=1;i<month;i++)
			switch(i){
				case 1: case 3: case 5: case 7:
				case 8: case 10: case 12:
						days += 31; 
						break;
				case 4: case 6: case 9: case 11:
						days += 30; 
						break;
				case 2:
						if (isLeapYear(year)){
							days += 29; 
							break;
						}
						else{
							days += 28;
							break;
						} 
				default: break;
			}

		return days;
	}

	@Override
	public int compareTo(Day another){

		long thisdate = this.numOfDays();
		long anotherdate = another.numOfDays();//another.year*10000+another.month*100 + another.day;

		if(thisdate == anotherdate){
			//System.out.println(this.numOfDays() +" == "+ another.numOfDays());
			return 0;
		}
		if(thisdate < anotherdate){
			//System.out.println();
			return -1;
		}
		//System.out.println(this.numOfDays() + " > " + another.numOfDays());
		return 1;
	}
}