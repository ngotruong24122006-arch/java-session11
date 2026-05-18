package bai4;

public class Main {
    public static void main(String[] args) {

        Device[] devices = new Device[] {
                new SmartPhone(1, "iPhone"),
                new Laptop(2, "Dell Laptop"),
                new Television(3, "Samsung TV")
        };

        for (Device d : devices) {

            d.showInfo();

            d.turnOn();

            if (d instanceof Connectable) {
                Connectable c = (Connectable) d;
                c.connectWifi();
            }

            if (d instanceof Chargeable) {
                Chargeable ch = (Chargeable) d;
                ch.charge();
            }

            d.turnOff();

            System.out.println("-------------------");
        }
    }
}
