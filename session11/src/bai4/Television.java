package bai4;

public class Television extends Device implements Connectable {

    public Television(int id, String name) {
        super(id, name);
    }

    @Override
    public void turnOn() {
        System.out.println(name + " đang bật TV");
    }

    @Override
    public void turnOff() {
        System.out.println(name + " đang tắt TV");
    }

    @Override
    public void connectWifi() {
        System.out.println(name + " kết nối WiFi để xem YouTube");
    }
}
