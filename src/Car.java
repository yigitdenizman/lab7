public class Car {
    private String plateNumber;
    private String brand;
    private String color;

    public Car(String plateNumber, String brand, String color) {
        this.plateNumber = plateNumber;
        this.brand = brand;
        this.color = color;
    }

    public String getPlateNumber() {
        return plateNumber;
    }

    public void setPlateNumber(String plateNumber) {
        this.plateNumber = plateNumber;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    @Override
    public String toString() {
        return plateNumber + " - " + brand + " - " + color;
    }
}
