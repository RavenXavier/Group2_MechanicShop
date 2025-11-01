public class Mechanic 
{
    //Fields
    private String name;
    private int id;
    private int experience;
    private boolean available;
    
    
    //Default constructor
    public Mechanic()
    {
        name = "";
        id = 0;
        experience = 0;
        available = true;
       
    }

    //Overloaded constructor
    public Mechanic(String name, int experience, int id)
    {
        this.name = name;
        this.experience = experience;
        this.id = id;
        
    }

    //Getter methods
    public String getName()
    {

        return name;
    }

    public int getId()
    {
        return id;
    }

    public int getExperience()
    {
        return experience;
    }

    public boolean isAvailable(){
        return available;
    }

    public void assignVehicle(){
        available = false;
    }

}
