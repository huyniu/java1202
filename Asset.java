package bai1202;

public abstract class Asset {
    protected String assetCode;
    protected String name;
    protected double purchasePrice;
    protected int yearsOfUse; // Thêm số năm sử dụng để tính khấu hao

    public Asset(String assetCode, String name, double purchasePrice, int yearsOfUse) {
        this.assetCode = assetCode;
        this.name = name;
        this.purchasePrice = purchasePrice;
        this.yearsOfUse = yearsOfUse;
    }

    public String getAssetCode() {
        return assetCode;
    }

    public void setPurchasePrice(double purchasePrice) {
        this.purchasePrice = purchasePrice;
    }

    public abstract double getMarketValue();

    public void displayInfo() {
        System.out.printf("Mã TS: %-5s | Tên: %-15s | Giá gốc: %,.0f VNĐ | Đã dùng: %d năm",
                assetCode, name, purchasePrice, yearsOfUse);
    }
}