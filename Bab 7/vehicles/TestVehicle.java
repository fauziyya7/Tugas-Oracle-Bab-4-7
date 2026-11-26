package vehicles;

public class TestVehicle {
    public static void main(String[] args) {
        System.out.println("Manufacturer: " + Vehicle.MAKE);
        System.out.println("Number of vehicles manufactured: " + Vehicle.numVehicles);

        Vehicle vehicle1 = new Vehicle("Vision");
        System.out.println(vehicle1.toString());

        Vehicle vehicle2 = new Vehicle("Edict");
        System.out.println(vehicle2.toString());

        // Nomor 2a & 2b: Ubah static variable MAKE lewat instance & tampilkan ulang
        vehicle2.setMake("Seer");
        System.out.println("\n--- Setelah MAKE diubah menjadi Seer ---");
        System.out.println(vehicle1.toString());
        System.out.println(vehicle2.toString());

        // Nomor 4d & 4e: Object Engine bernama vehicle3
        Vehicle.Engine vehicle3 = new Vehicle.Engine("Fortune");
        System.out.println("\nVehicle number " + vehicle3.getChassisNo()
                + " is a " + vehicle3.getModel()
                + " model and has an engine capacity of " + Vehicle.Engine.getCapacity() + "cc");

        // Catatan 4f: vehicle1 dan vehicle2 bertipe Vehicle, bukan Vehicle.Engine,
        // sehingga tidak memiliki method khusus Engine seperti getCapacity().
        System.out.println("Number of vehicles manufactured: " + Vehicle.numVehicles);
    }
}