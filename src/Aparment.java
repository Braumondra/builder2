public class Aparment {
    private  int sqm;
    private  int rooms;
    private String city;
    private String area;
    private boolean kitchen;
    private Addresa address;
    private Owner owner;


    public Aparment(int sqm, int rooms, boolean kitchen, Addresa address, Owner owner) {
        this.sqm = sqm;
        this.rooms = rooms;
        this.owner = owner;
        this.address = address;
        this.kitchen = kitchen;
    }

    public int getSqm() {
        return sqm;
    }

    public int getRooms() {
        return rooms;
    }

    public String getCity() {
        return city;
    }

    public String getArea() {
        return area;
    }

    public boolean isKitchen() {
        return kitchen;
    }

    @Override
    public String toString() {
        return "Aparment{" +
                "sqm=" + sqm +
                ", rooms=" + rooms +
                ", city='" + city + '\'' +
                ", area='" + area + '\'' +
                ", kitchen=" + kitchen +
                '}';
    }

    public void Display() {
        System.out.println("=== Apartment ===");

        if (sqm > 0) System.out.println("Size: " + sqm + " m2");
        if (rooms > 0) System.out.println("Rooms: " + rooms);
        System.out.println("Kitchen: " + (kitchen ? "yes" : "no"));

        if (address != null) {
            System.out.println(address.toString());
        }

        if (owner != null) {
            System.out.println(owner.toString());
        }

        System.out.println();
    }
}
