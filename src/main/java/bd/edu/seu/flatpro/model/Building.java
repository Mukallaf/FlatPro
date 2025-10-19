package bd.edu.seu.flatpro.model;

public class Building {
    protected String ownerId;
    protected String ownerName;
    protected String password;

    public Building() {
    }

    public Building(String ownerId, String ownerName, String password) {
        this.ownerName = ownerName;
        this.ownerId = ownerId;
        this.password = password;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(String ownerId) {
        this.ownerId = ownerId;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
