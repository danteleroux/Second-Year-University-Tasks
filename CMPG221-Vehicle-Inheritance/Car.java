//45911398 Dante le Roux CMPG 221 Assignment 1
public class Car extends Vehicle
{
	private boolean isElectric; //creating a boolean
		
	public Car(String pType, String pBrand, int pWheelsAmnt, boolean PIsElectric)
	{
		super(pType, pBrand, pWheelsAmnt);
		this.isElectric = PIsElectric;
	}
	//get methods
	public boolean getIsElectric()
	{
		return isElectric;
	}
	//set methods
	public void setIsElectric(boolean PIsElectric)
	{
		this.isElectric = PIsElectric;
	}
	
	//Override abstract methods
	@Override
	public String driveSound()
	{
		if(isElectric==true)
		{
			return "Whirrrrr";
		}
		else
		{
			return "VROOOOOOM!";
		}	
	}
	@Override
	public String vehiclePurpose()
	{
		return "Used for daily commuting and family transport.";
	}
	
	//override the toString method
	public String toString()
	{
		//Declare variable for whether car is electric or not
		String AnsIsElectric;
		
		//assign value to variable
		if (isElectric == true)
		{
			AnsIsElectric = "Yes";
		}
		else
		{
			AnsIsElectric = "No";
		}
		
		return super.toString() + ", Electric: " + AnsIsElectric;
	}
	
		
}
