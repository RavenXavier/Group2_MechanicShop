public class Shop {
    private Mechanic mechanics[];
    private Vehicle vehicles[];
    private Display output;

    public Shop() {
        mechanics = new Mechanic[DatabaseConstants.TOTAL_MECHANICS];
        vehicles = new Vehicle[DatabaseConstants.TOTAL_VEHICLES];
        output = new Display();
    }

    public void simulate() {
        // Run the simulation.
        setup();
        run();
    }

    private void setup() {
        // This method is called before the run method.
        output.resetIterationCount();   // First line of this method.

        // Initialise the arrays using the DatabaseVM class.
        DatabaseVM data = new DatabaseVM();

        // Load mechanics
        for (int i = 0; i < DatabaseConstants.TOTAL_MECHANICS; i++) {
            MechanicData md = data.mechanic(i);
            mechanics[i] = new Mechanic(md.name(), md.experience(), md.id());
        }

        // Load vehicles
        for (int i = 0; i < DatabaseConstants.TOTAL_VEHICLES; i++) {
            VehicleData vd = data.vehicle(i);
            vehicles[i] = new Vehicle(vd.company(), vd.model(), vd.type());
        }
    }

    private void run() {
        // This is the starting point of the simulation.
        while (output.getIterationCount() < 10) { // Adjust as needed
            output.outputIteractionCount();       // First line of the loop.

            // Example: Output each mechanic + vehicle pairing (if available)
            for (int i = 0; i < DatabaseConstants.TOTAL_MECHANICS; i++) {
                if (i < vehicles.length && mechanics[i] != null && vehicles[i] != null) {
                    output.outputDataRow(
                        mechanics[i].getName(),
                        vehicles[i].getType(),
                        vehicles[i].getModel(),
                        2,      // Placeholder: totalDays (later calculate from mechanic.experience())
                        500     // Placeholder: totalCost (later calculate using rules)
                    );
                }
            }

            output.incrementIterationCount();     // Last line of the loop.
        }
    }
}
