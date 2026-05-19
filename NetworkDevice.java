package bai1202;

public class NetworkDevice extends Asset {
    private int numberOfPorts;

    public NetworkDevice(String assetCode, String name, double purchasePrice, int yearsOfUse, int numberOfPorts) {
        super(assetCode, name, purchasePrice, yearsOfUse);
        this.numberOfPorts = numberOfPorts;
    }

    // Khấu hao 10% mỗi năm. Công thức: Giá trị = Giá gốc * (1 - 0.1)^số năm
    @Override
    public double getMarketValue() {
        return purchasePrice * Math.pow(0.9, yearsOfUse);
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.printf(" | Số cổng: %-3d (Thiết Bị Mạng)\n", numberOfPorts);
    }
}