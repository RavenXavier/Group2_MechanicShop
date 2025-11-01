import java.util.HashMap;
/**
 * THis is the RepairCostDatabase class. <p>
 * The purpose of the class is to map and create a database
 * of the cost for the mechanic shop services
 */
public class RepairCostDatabase {
    
    private record modelCompanyType(String company, String model, String type){};
    private HashMap<modelCompanyType, Integer> vehicleModelTypeRepairMap;
    private HashMap<Integer, Integer> mechanicExpCostMap;
    private HashMap<Integer, Integer> mechanicExpTimeMap;
    private HashMap<Integer, Integer> potholeCostMap;
    private HashMap<Integer, Integer> accidentCostMap;

    /**
     * 
     */
    public RepairCostDatabase(){
        initialiseVehicleModelTypeRepairMap();
        initialiseMechanicExpCostMap();
        initialiseMechanicExpTimeMap();
        initialisePotholeCostMap();
        initialiseAccidentCostMap();
    }
    /**
     * 
     */
    private void initialiseVehicleModelTypeRepairMap(){
        vehicleModelTypeRepairMap = new HashMap<>();
        vehicleModelTypeRepairMap.put(new modelCompanyType("Super Cars","Car", "Sedan"),100);
        vehicleModelTypeRepairMap.put(new modelCompanyType("EV Corp" ,"Car", "Electric"),300);
        vehicleModelTypeRepairMap.put(new modelCompanyType("EV Corp","Car", "Hybrid"),200);
    }
    /**
     * 
     */
    private void initialiseMechanicExpCostMap(){
        mechanicExpCostMap = new HashMap<>();
        mechanicExpCostMap.put(DatabaseConstants.NOVICE, 10);
        mechanicExpCostMap.put(DatabaseConstants.INTERMEDIATE, 40);
        mechanicExpCostMap.put(DatabaseConstants.EXPERT, 100);
    }
    /**
     * 
     */
    private void initialiseMechanicExpTimeMap(){
        mechanicExpTimeMap = new HashMap<>();
        mechanicExpTimeMap.put(DatabaseConstants.NOVICE, 15);
        mechanicExpTimeMap.put(DatabaseConstants.INTERMEDIATE, 10);
        mechanicExpTimeMap.put(DatabaseConstants.EXPERT, 2);
    }
    /**
     * 
     */
    private void initialisePotholeCostMap(){
        potholeCostMap = new HashMap<>();
        potholeCostMap.put(PotholeConstants.SMALL, 50);
        potholeCostMap.put(PotholeConstants.MEDIUM, 100);
        potholeCostMap.put(PotholeConstants.LARGE, 200);
    }
    /**
     * 
     */
    private void initialiseAccidentCostMap(){
        accidentCostMap = new HashMap<>();
        accidentCostMap.put(VehiclePartConstant.BACK_BUMPER, 50);
        accidentCostMap.put(VehiclePartConstant.FRONT_BUMPER, 100);
        accidentCostMap.put(VehiclePartConstant.ROOF, 500);
        accidentCostMap.put(VehiclePartConstant.SIDE_DOOR, 300);
    }
    /**
     * 
     * @param mechanic
     * @param pothole
     * @param location
     * @param vehicle
     * @return
     */
    public int getMechanicCost(int mechanic, int pothole, int location, Vehicle vehicle){
        int potholeRepairCost = potholeCostMap.get(pothole);
        int accidentRepairCost = accidentCostMap.get(location);
        int mechanicRepairCost = mechanicExpCostMap.getOrDefault(mechanic,0) * 8 * mechanicExpTimeMap.getOrDefault(mechanic,1);
        int vehicleTypeCost = vehicleModelTypeRepairMap.getOrDefault(new modelCompanyType(vehicle.getCompany(),vehicle.getModel(), vehicle.getType()),0);
        int total = potholeRepairCost + accidentRepairCost + mechanicRepairCost + vehicleTypeCost;
        return total;
    }
    
    public int getMechanicTime(int mechanic){
        return mechanicExpTimeMap.get(mechanic);
    }
}
