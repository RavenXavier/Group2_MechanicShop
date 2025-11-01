public class TestDocumentGenerator {
    public static void main(String[] args) {
        //create sample vehicle
        Vehicle vehicle = new Vehicle("Super Cars", "Car", "Sedan");

         // Define sample inputs
        int potholeSize = PotholeConstants.MEDIUM;
        int damagedPart = VehiclePartConstant.FRONT_BUMPER;
        int mechanicId = DatabaseConstants.NOVICE;

        // Create DocumentGenerator instance
        DocumentGenerator generator = new DocumentGenerator();

        // Generate and print repair report
        String report = generator.generateRepairReport(vehicle, potholeSize, damagedPart);
        System.out.println("--- Repair Report ---");
        System.out.println(report);

        // Generate and print invoice
        String invoice = generator.generateInvoice(vehicle, potholeSize, damagedPart, mechanicId);
        System.out.println("--- Invoice ---");
        System.out.println(invoice);
    }

}