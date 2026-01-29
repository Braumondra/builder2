public class Aparment {
    private  int sqm;
    private  int rooms;
    private String city;
    private String area;
    private boolean kitchen;

    public Aparment(int sqm, int rooms, String city, String area, boolean kitchen) {
        this.sqm = sqm;
        this.rooms = rooms;
        this.city = city;
        this.area = area;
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
        if (sqm>0){
            System.out.println("Velikost "+sqm);
        }
        if (rooms>0){
            System.out.println("Rooms "+rooms);
        }
        if (city!=null || !city.isEmpty()){
            System.out.println("Město "+city);
        }
        if (area!=null  || !area.isEmpty()){
            System.out.println("Velikost "+area);
        }
        if (kitchen){
            System.out.println("Má kuchyň");
        }
        else{
            System.out.println("Nemá kuchyň");
        }



    }
}
