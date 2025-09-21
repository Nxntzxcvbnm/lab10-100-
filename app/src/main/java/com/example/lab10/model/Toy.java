package com.example.lab10.model;

public class Toy {
    private int toyId;
    private String toyName;
    private String toyImage;
    private int toyPrice;
    private String toyType;

    public Toy() {
    }

    public Toy(int toyId, String toyName, String toyImage, int toyPrice, String toyType) {
        this.toyId = toyId;
        this.toyName = toyName;
        this.toyImage = toyImage;
        this.toyPrice = toyPrice;
        this.toyType = toyType;
    }

    public int getToyId() {
        return toyId;
    }

    public void setToyId(int toyId) {
        this.toyId = toyId;
    }

    public String getToyName() {
        return toyName;
    }

    public void setToyName(String toyName) {
        this.toyName = toyName;
    }

    public String getToyImage() {
        return toyImage;
    }

    public void setToyImage(String toyImage) {
        this.toyImage = toyImage;
    }

    public int getToyPrice() {
        return toyPrice;
    }

    public void setToyPrice(int toyPrice) {
        this.toyPrice = toyPrice;
    }

    public String getToyType() {
        return toyType;
    }

    public void setToyType(String toyType) {
        this.toyType = toyType;
    }

    @Override
    public String toString() {
        return "Toy{" +
                "toyId=" + toyId +
                ", toyName='" + toyName + '\'' +
                ", toyImage='" + toyImage + '\'' +
                ", toyPrice=" + toyPrice +
                ", toyType='" + toyType + '\'' +
                '}';
    }
}
