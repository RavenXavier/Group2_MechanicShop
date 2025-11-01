/**
 * This the AssignMechanic class. <p>
 * The purpose of the class is to assign any available mechanic to a vehicle
 */
public class AssignMechanic {
    private Mechanic[] mechanic;
    private WaitListManager waitList;
    private Vehicle[] vehicle;
    /**
     * 
     * @param mechanic
     */
   public AssignMechanic(){
    this.mechanic = new Mechanic[DatabaseConstants.TOTAL_MECHANICS];
    for(int i = 0; i< this.mechanic.length; i++){
       this.mechanic[i] =new Mechanic();
    }
    this.vehicle = new Vehicle[DatabaseConstants.TOTAL_VEHICLES];
    for (int j = 0; j < this.vehicle.length; j++){
        this.vehicle[j] = new Vehicle();
    }
    this.waitList = new WaitListManager();
   }

   public void assignVehicleToMechanic(){
    for (int v = 0; v < vehicle.length; v++){
        boolean assigned = false;
        for (int m = 0; m < mechanic.length; m++){
            if(mechanic[m].isAvailable()){
                mechanic[m].assignVehicle();
                vehicle[v].assignedToMechanic();
                assigned = true;
                break;
            }
        }
        if (!assigned){
            waitList.addToWaitList();
        }
    }
   }
}
