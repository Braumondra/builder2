public class Address {
    private final String city;
    private final String area;
    private final String street;
    private final int houseNumber;

    public Address(String city, String area, String street, int houseNumber) {
        this.city = city;
        this.area = area;
        this.street = street;
        this.houseNumber = houseNumber;
    }

    public String getCity() { return city; }
    public String getArea() { return area; }
    public String getStreet() { return street; }
    public int getHouseNumber() { return houseNumber; }

    @Override
    public String toString() {
        return street + " " + houseNumber + ", " + area + ", " + city;
    }
}