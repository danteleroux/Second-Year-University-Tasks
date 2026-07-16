//45911398 Dante le Roux CMPG 221 Assignment 1
public class TestVehicle
{
	public static void main(String[] args)
	{
		Vehicle[] vehicles = new Vehicle[4];
		
		vehicles[0] = new Car("Car", "Mercedes", 4, true);
        vehicles[1] = new Motorcycle("Motorcycle", "Yamaha", 2, 125);
        vehicles[2] = new Car("Car", "BMW", 4, false);
        vehicles[3] = new Motorcycle("Motorcycle", "Suzuki", 2, 600);
		
		//output
		System.out.println("____________________________VEHICLE REPORT____________________________");
		
		for (int i = 0; i < vehicles.length; i++)
        {
            Vehicle v = vehicles[i]; // get the actual object
            System.out.println(v); 
            System.out.println("Drive Sound: " + v.driveSound());
            System.out.println("Purpose: " + v.vehiclePurpose());
            System.out.println("____________________________________________________________________\n");
        }
	}
}

		
