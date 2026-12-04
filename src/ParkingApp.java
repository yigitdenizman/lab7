public class ParkingApp {
    public static void main(String[] args) {
        ParkingLot lot = new ParkingLot(5);

        // 5 arabayi verilen sirayla park et
        lot.parkCar(new Car("06 ABC 101", "Toyota", "White"));
        lot.parkCar(new Car("06 ABC 102", "Honda", "Black"));
        lot.parkCar(new Car("06 ABC 103", "Ford", "Blue"));
        lot.parkCar(new Car("06 ABC 104", "BMW", "Gray"));
        lot.parkCar(new Car("06 ABC 105", "Renault", "Red"));

        // arabalari, son arabayi ve bos yeri yazdir
        lot.printCars();
        System.out.println("Last: " + lot.getLastCar());
        System.out.println("Free: " + lot.getAvailableSpaces());

        // altinci arabayi park etmeyi dene, otopark dolu
        lot.parkCar(new Car("06 ABC 106", "Fiat", "Green"));

        // ortadaki 06 ABC 102'yi cikar: 105, 104, 103 gecici tasinir sonra geri konur
        System.out.println("Removed: " + lot.removeCar("06 ABC 102"));
        lot.printCars();

        // olmayan plakayi cikarmayi dene, sira degismemeli
        System.out.println("Missing: " + lot.removeCar("06 ABC 999"));
        lot.printCars();

        // son arabayi cikar, kalanlari ve bos yeri yazdir
        System.out.println("Removed last: " + lot.removeLastCar());
        lot.printCars();
        System.out.println("Free: " + lot.getAvailableSpaces());

        // bos otoparktan cikarmayi dene
        ParkingLot empty = new ParkingLot(5);
        System.out.println("Empty pop: " + empty.removeLastCar());
        System.out.println("Empty search: " + empty.removeCar("06 ABC 101"));
    }
}
