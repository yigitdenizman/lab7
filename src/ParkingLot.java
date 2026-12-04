import java.util.LinkedList;

public class ParkingLot {
    private LinkedList<Car> cars;
    private int capacity;

    public ParkingLot(int capacity) {
        this.capacity = capacity;
        cars = new LinkedList<>(); // bos otopark
    }

    public void parkCar(Car car) {
        if (isFull()) {
            System.out.println("Parking lot is full.");
            return;
        }
        cars.push(car); // son giren araba en uste (girise en yakin yere)
    }

    public Car removeLastCar() {
        if (cars.isEmpty()) {
            return null;
        }
        return cars.pop(); // en ustteki arabayi cikar ve dondur
    }

    public Car getLastCar() {
        return cars.peek(); // liste bossa null dondurur
    }

    public boolean isFull() {
        return cars.size() >= capacity;
    }

    public Car removeCar(String plateNumber) {
        // onu kapatan arabalari gecici olarak bu ikinci stack'e tasiyoruz
        LinkedList<Car> temp = new LinkedList<>();
        Car found = null;

        while (!cars.isEmpty()) {
            Car top = cars.pop();
            if (top.getPlateNumber().equals(plateNumber)) {
                found = top; // aranan araba bulundu, geri koymuyoruz
                break;
            }
            temp.push(top); // yolu kapatan araba gecici stack'e
        }

        // gecici stack'teki arabalari geri koy. stack oldugu icin eski sirayla geri gelirler
        // araba bulunamadiysa butun arabalar temp'e gecmisti, hepsi geri gelir
        while (!temp.isEmpty()) {
            cars.push(temp.pop());
        }

        return found; // bulunamadiysa null
    }

    public void printCars() {
        // giristen arkaya dogru yazdirir, listeyi degistirmez (pop kullanmiyoruz)
        if (cars.isEmpty()) {
            System.out.println("Parking lot is empty.");
            return;
        }
        for (Car car : cars) {
            System.out.println(car);
        }
    }

    public int getAvailableSpaces() {
        return capacity - cars.size();
    }
}
