package org.example.bicycle;

public class Bicycle {
    private String id;
    private String tagNo;
    private String ownerName;
    private int color;

    public Bicycle() {
        id = "B0001";
        this.color = 777;
        this.ownerName = "";
    }

    public Bicycle(String id, String o) {
        this.id = id;
        this.color = 777;
        this.ownerName = o;
    }

    public Bicycle(String name) {
        this.ownerName = name;
    }

    public String getTagNo() {
        return this.tagNo;
    }

    public void setTagNo(String tagNo) {
        this.tagNo = tagNo;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
    }

    public int getColor() {
        return this.color;
    }

    public void setColor(int color) {
        this.color = color;
    }

    public String getId() {
        return this.id;
    }

    public String toString() {
        return "ownerName = " + ownerName +
                "\ncolor = " + color +
                "\nid = " + id;
    }
}

