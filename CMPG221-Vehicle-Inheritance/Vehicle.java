//45911398 Dante le Roux CMPG 221 Assignment 1
// Vehicle Superclass
public abstract class Vehicle 
{
	private String type; // car or motorcycle
	private String brand; //Mercedes, BMW etc
	private int wheelsAmnt; // motorcycle has 2 wheels, car has 4 
	
	public Vehicle(String pType, String pBrand, int pWheelsAmnt)
	{
		this.type = pType;
		this.brand = pBrand;
		this.wheelsAmnt = pWheelsAmnt;
	}
	//get methods
	public String getType()
	{
		return type;
	}
	public String getBrand()
	{
		return brand;
	}
	public int getWheelAmnt()
	{
		return wheelsAmnt;
	}
	
	//set methods
	public void setType(String type)
	{
		this.type = type;
	}
	public void setBrand(String brand)
	{
		this.brand = brand;
	}
	public void setWheelsAmnt(int wheelsAmnt)
	{
		this.wheelsAmnt = wheelsAmnt;
	}
	
	//Override prewritten toString method to fit my requirements
	@Override
	public String toString() 
	{
		return "Type: " + type + " Brand: "+ brand + ", Wheels: " +wheelsAmnt;
	}
	
	//abstract classes
	public abstract String driveSound();
	public abstract String vehiclePurpose();
}
		
	
	
