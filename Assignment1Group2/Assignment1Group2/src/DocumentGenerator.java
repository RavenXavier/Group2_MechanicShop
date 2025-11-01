/**
 * This is a Document Generator Class. <p>The purpose of this class 
 * is to generate a Repair Report and Invoice  
 */
public class DocumentGenerator {
    private RepairCostDatabase repairCostDatabase;
    /**
     * Contruct for DocumentGenerator class to create an instance of 
     * the repair cost database
     */
    public DocumentGenerator(){
        repairCostDatabase = new RepairCostDatabase();
    }
    /**
     * Generates a repair report consisting of type and model of vehicle
     * Type of damage to the vehicle either by a pothole or an accident 
     * @param vehicle first variable that stores and access Vehicle type and model
     * @param pothole second variable that stores and access size of pothole
     * @param vehiclePart third variable that stores and access location and 
     * type of damage
     * @return returns the report
     */
    public String generateRepairReport(Vehicle vehicle, int pothole, int vehiclePart){
        String report = "";
        String potholeType = getPotholeType(pothole); 
        String location = getVehiclePart(vehiclePart);

        report += "The vehicle type is: "+ vehicle.getType() + "\n";
        report += "The vehicle model is: "+ vehicle.getModel() + "\n";

        if (potholeType != "Unknown"){
            report += "The vehicle was damaged by a " +  potholeType + " pothole." + "\n";

        }

         if (location != "Unknown"){
            report += "The " +  location + " was damaged." + "\n";

        }
        return report;
    }
    /**
     * 
     * @param vehicle
     * @param pothole
     * @param location
     * @param mechanic
     * @return
     */
    public String generateInvoice(Vehicle vehicle, int pothole, int location, int mechanic){
        String invoice = "";
        int repairCost = repairCostDatabase.getMechanicCost(mechanic, pothole, location, vehicle);
        int repairTime = repairCostDatabase.getMechanicTime(mechanic);
        invoice += "It will cost $" + repairCost + " to repair the vehicle.\n";
        invoice += "It will take the mechanic " + repairTime + " days.\n"; 
        return invoice;
    }
    /**
     * 
     * @param pothole
     * @return
     */
    private String getPotholeType(int pothole){
      String size = "";
      switch (pothole){
        case PotholeConstants.SMALL: 
            size = "Small";
            break;
        case PotholeConstants.MEDIUM: 
            size = "Medium";
            break;
        case PotholeConstants.LARGE: 
            size = "Large";
            break;
        default:
            size = "Unknown";
      }
      return size;
    }
    /**
     * 
     * @param part
     * @return
     */
    private String getVehiclePart(int part){
      String location = "";
      switch (part){
        case VehiclePartConstant.BACK_BUMPER: 
            location = "Back bumper";
            break;
        case VehiclePartConstant.FRONT_BUMPER: 
            location = "Front bumper";
            break;
        case VehiclePartConstant.ROOF: 
            location = "Roof";
            break;
        case VehiclePartConstant.SIDE_DOOR: 
            location = "Side door";
            break;
        default:
            location = "Unknown";
      }
      return location;
    }

    
}
