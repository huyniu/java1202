package bai1202;

public class Computer extends Asset {
    private String cpu;
    private String ram;

    public Computer(String assetCode, String name, double purchasePrice, int yearsOfUse, String cpu, String ram) {
        super(assetCode, name, purchasePrice, yearsOfUse); // Gán thuộc tính chung
        this.cpu = cpu;
        this.ram = ram;
    }

    @Override
    public double getMarketValue() {
        return purchasePrice * Math.pow(0.8, yearsOfUse);
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.printf(" | CPU: %-7s | RAM: %-5s (Máy Tính)\n", cpu, ram);
    }
}