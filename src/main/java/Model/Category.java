package Model;

public class Category {
    private int cateId;
    private String cateName;
    private String icon;

    // Constructor mặc định (không tham số)
    public Category() {
    }

    // Constructor đầy đủ tham số
    public Category(int cateId, String cateName, String icon) {
        this.cateId = cateId;
        this.cateName = cateName;
        this.icon = icon;
    }

    // Constructor với cateName và icon (dùng khi thêm mới, cateId tự động tăng)
    public Category(String cateName, String icon) {
        this.cateName = cateName;
        this.icon = icon;
    }

    // Getter và Setter cho cateId
    public int getCateId() {
        return cateId;
    }

    public void setCateId(int cateId) {
        this.cateId = cateId;
    }

    // Getter và Setter cho cateName
    public String getCateName() {
        return cateName;
    }

    public void setCateName(String cateName) {
        this.cateName = cateName;
    }

    // Getter và Setter cho icon
    public String getIcon() {
        return icon;
    }

    public void setIcon(String icon) {
        this.icon = icon;
    }
}