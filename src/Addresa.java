public class Addresa  {
    private String city;
    private String street;
    private int houseNumber;
    private String area;

    public Addresa(String city, String street, int houseNumber, String area) {
        this.city = city;
        this.street = street;
        this.houseNumber = houseNumber;
        this.area = area;
    }

    public String getCity() {
        return city;
    }

    public String getStreet() {
        return street;
    }

    public int getHouseNumber() {
        return houseNumber;
    }
    public String getArea() {
        return area;
    }

    @Override
    public String toString() {
        return "Addresa{" +
                "city='" + city + '\'' +
                ", street='" + street + '\'' +
                ", houseNumber=" + houseNumber +
                ", area='" + area + '\'' +
                '}';
    }
}
