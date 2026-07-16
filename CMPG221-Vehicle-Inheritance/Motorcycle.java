//45911398 Dante le Roux CMPG 221 Assignment 1
public class Motorcycle extends Vehicle
{
	private int motorcycleCC; 
	
	public Motorcycle(String pType, String pBrand, int pWheelsAmnt, int pMotorcycleCC)
	{
		super(pType, pBrand, pWheelsAmnt);
		this.motorcycleCC = pMotorcycleCC;
	}
	
	//get methods
	public int getMotorcycleCC()
	{
		return motorcycleCC;
	}
	//set methods
	public void setMotorcycleCC(int PMotorcycleCC)
	{
		this.motorcycleCC = PMotorcycleCC;
	}

	@Override
	public String driveSound()
	{
		return "Nrhhhhhhhhh";
	}
	
	@Override
	public String vehiclePurpose()
	{
		return "Used for fun and fast travel!";
	}
	
	@Override
	public String toString()
	{
		return super.toString() + ", Motorcycle Engine CC: " + motorcycleCC;
	}
	
	
	
	
}

	
