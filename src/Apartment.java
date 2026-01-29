public class Apartment {
    private final int sqm;
    private final int rooms;
    private final boolean kitchen;
    private final Address address;
    private final Owner owner;

    public Apartment(int sqm, int rooms, boolean kitchen, Address address, Owner owner) {
        this.sqm = sqm;
        this.rooms = rooms;
        this.kitchen = kitchen;
        this.address = address;
        this.owner = owner;
    }

    public int getSqm() { return sqm; }
    public int getRooms() { return rooms; }
    public boolean hasKitchen() { return kitchen; }
    public Address getAddress() { return address; }
    public Owner getOwner() { return owner; }

    public void display() {
        if (sqm > 0) System.out.println("Size: " + sqm + " m2");
        if (rooms > 0) System.out.println("Rooms: " + rooms);
        if (kitchen) System.out.println("Includes kitchen");
        if (address != null) System.out.println("Address: " + address);
        if (owner != null) System.out.println("Owner: " + owner);
    }

    @Override
    public String toString() {
        return "Apartment{" +
                "sqm=" + sqm +
                ", rooms=" + rooms +
                ", kitchen=" + kitchen +
                ", address=" + address +
                ", owner=" + owner +
                '}';
    }
}