public class Vehicle 
{
    //Fields
    private String model;
    private String type;
    private String company;
    private String repairType;

    //Default constructor
    public Vehicle()
    {
        model = "";
        type = "";
        company = "";
        repairType = " ";
    }

    //Overloaded constructor
    public Vehicle(String company, String model, String type)
    {
    this.company = company;
    this.model = model;
    this.type = type;
    this.repairType = "Pothole";  //default value
    }

    //Getter methods
    public String getCompany()
    {
        return company;
    }

    public String getType()
    {
        return type;
    }

    public String getModel()
    {
        return model;
    }

    public boolean assignedToMechanic(){
        return true;
    }

    public String getRepairType() {
        return repairType;
    }
}
